package leiapp.entity.atom;

import leiapp.auth.WebSession;
import leiapp.entity.bibliography.BibliographyAutoCompleteTextField;
import leiapp.entity.diaphasia.Diaphasia;
import leiapp.entity.diaphasia.DiaphasiaService;
import leiapp.entity.etymon.EtymonAutoCompleteTextField;
import leiapp.entity.grammcat.GrammCat;
import leiapp.entity.grammcat.GrammCatService;
import leiapp.ui.panel.FeedbackPanel;
import leiapp.ui.panel.ModalFormPanel;
import org.apache.wicket.ajax.AjaxRequestTarget;
import org.apache.wicket.ajax.markup.html.AjaxLink;
import org.apache.wicket.authorization.Action;
import org.apache.wicket.authroles.authorization.strategies.role.annotations.AuthorizeAction;
import org.apache.wicket.extensions.markup.html.repeater.data.table.DataTable;
import org.apache.wicket.markup.html.WebMarkupContainer;
import org.apache.wicket.markup.html.form.*;
import org.apache.wicket.model.CompoundPropertyModel;
import org.apache.wicket.model.PropertyModel;
import org.apache.wicket.model.ResourceModel;

import java.util.List;

/**
 * A panel containing a modal window dialog to edit an atom.
 */
@AuthorizeAction(action = Action.RENDER, roles = {"SIGNED_IN"})
public class AtomEditPanel extends ModalFormPanel<Atom> {
    /**
     * A data table.
     */
    private final DataTable<Atom, String> dataTable;

    /**
     * A container with data table controls.
     */
    private final WebMarkupContainer container;

    /**
     * A feedback panel.
     */
    private final FeedbackPanel feedbackPanel;

    /**
     * Creates a panel.
     *
     * @param dataTable data table that is refreshed
     * @param container a container with data table controls.
     */
    public AtomEditPanel(DataTable<Atom, String> dataTable, WebMarkupContainer container) {
        super("atomEditPanel");
        this.dataTable = dataTable;
        this.container = container;
        this.feedbackPanel = new FeedbackPanel();

        UrlTextField cardUrlTextField = new UrlTextField("card.url",
                new PropertyModel<>(getDefaultModel(), "url"));
        TextField<String> cardSourceTextField = new TextField<>("card.source");
        EtymonAutoCompleteTextField cardEtymonTextField = new EtymonAutoCompleteTextField("card.etymon");
        TextArea<String> cardContextTextarea = new TextArea<>("card.context");

        TextField<String> formTextField = new RequiredTextField<>("form");
        TextField<String> orderForm1TextField = new TextField<>("orderForm1");
        TextField<String> orderForm2TextField = new TextField<>("orderForm2");
        DropDownChoice<Diaphasia> diaphasiaDropChoice = DiaphasiaChoiceBuilder.build();
        DropDownChoice<GrammCat> grammCatDropChoice = GrammCatChoiceBuilder.build();
        BibliographyAutoCompleteTextField bibliographyTextField = new BibliographyAutoCompleteTextField("bibliography");
        AjaxLink<Void> bibliographySearchLink = new BibliographySearchLink();
        TextField<String> textPassageTextField = new TextField<>("textPassage");
        TextArea<String> definitionTextarea = new TextArea<>("definition");

        TextArea<String> langGeoFootnoteTextarea = new TextArea<>("langGeoFootnote");
        TextArea<String> formFootnoteTextarea = new TextArea<>("formFootnote");
        TextArea<String> grammCatFootnoteTextarea = new TextArea<>("grammCatFootnote");
        TextArea<String> siglumFootnoteTextarea = new TextArea<>("siglumFootnote");
        TextArea<String> textPassageFootnoteTextarea = new TextArea<>("textPassageFootnote");
        TextArea<String> atomFootnoteTextarea = new TextArea<>("atomFootnote");

        getForm().add(feedbackPanel);
        getForm().add(cardUrlTextField);
        getForm().add(cardSourceTextField);
        getForm().add(cardEtymonTextField.setRequired(true)
                .setLabel(new ResourceModel("AtomEditPanel.etymonOfCard")));
        getForm().add(cardContextTextarea);
        getForm().add(formTextField.setLabel(new ResourceModel("AtomEditPanel.formOfAtom")));
        getForm().add(orderForm1TextField);
        getForm().add(orderForm2TextField);
        getForm().add(diaphasiaDropChoice);
        getForm().add(grammCatDropChoice.setRequired(true));
        getForm().add(bibliographyTextField.setEnabled(false));
        getForm().add(bibliographySearchLink);
        getForm().add(textPassageTextField);
        getForm().add(definitionTextarea.setLabel(new ResourceModel("AtomEditPanel.definitionOfAtom"))
                .setRequired(true));
        getForm().add(langGeoFootnoteTextarea);
        getForm().add(formFootnoteTextarea);
        getForm().add(grammCatFootnoteTextarea);
        getForm().add(siglumFootnoteTextarea);
        getForm().add(textPassageFootnoteTextarea);
        getForm().add(atomFootnoteTextarea);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public String getTitleString() {
        Atom atom = (Atom) getForm().getDefaultModelObject();
        String titleString;

        if (atom == null) {
            titleString = getString("AtomEditPanel.createTitle");
        } else {
            if (new AtomService().isTransient(atom)) {
                titleString = getString("AtomEditPanel.createTitle");
            } else {
                titleString = getString("AtomEditPanel.editTitle");
            }
        }

        return titleString;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public String getConfirmationString() {
        return getString("Action.save");
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void onCancel(AjaxRequestTarget target) {
        WebSession.get().clearFeedbackMessages();
        target.add(feedbackPanel);
    }

    /**
     * Persists or merges an atom.
     *
     * @param target target that produces an Ajax response
     */
    @Override
    @SuppressWarnings("unused")
    public void onConfirm(AjaxRequestTarget target, Form<?> form) {
        AtomService atomService = new AtomService();
        Atom atom = (Atom) getForm().getDefaultModelObject();

        if (atomService.isTransient(atom)) {
            atomService.persist(atom);
        } else {
            atomService.merge(atom);
        }

        if (dataTable != null) {
            target.add(dataTable);
        }

        if (container != null) {
            target.add(container);
        }

        target.add(feedbackPanel);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    protected void onError(AjaxRequestTarget target, Form<?> form) {
        target.add(feedbackPanel);
    }

    /**
     * Creates a link which opens a BibliographySearchPanel.
     */
    private class BibliographySearchLink extends AjaxLink<Void> {
        /**
         * Creates a link.
         */
        public BibliographySearchLink() {
            super("bibliographySearchLink");
        }

        /**
         * Called on click.
         *
         * @param target target that produces an Ajax response
         */
        @Override
        public void onClick(AjaxRequestTarget target) {
            BibliographySearchPanel bibliographySearchPanel = (BibliographySearchPanel) AtomEditPanel.this.getParent()
                    .get("bibliographySearchPanel");
            BibliographySearchPanel.BibliographyFilter bibliographyFilter = new BibliographySearchPanel
                    .BibliographyFilter();

            AtomEditPanel.this.hide(target);
            bibliographySearchPanel.show(target, new CompoundPropertyModel<>(bibliographyFilter));
        }
    }

    /**
     * A builder class for dropdown choices of diaphasia.
     */
    private static class DiaphasiaChoiceBuilder {
        /**
         * Returns a list of choices.
         *
         * @return List of choices.
         */
        private static List<Diaphasia> getChoices() {
            return new DiaphasiaService().getAll();
        }

        /**
         * Returns a renderer for choices.
         *
         * @return A renderer.
         */
        private static IChoiceRenderer<Diaphasia> getRenderer() {
            return Diaphasia::getAbbreviation;
        }

        /**
         * Builds a dropdown choice for diaphasia.
         *
         * @return A DropDownChoice component.
         */
        public static DropDownChoice<Diaphasia> build() {
            return new DropDownChoice<>("diaphasia", getChoices(), getRenderer());
        }
    }

    /**
     * A builder class for dropdown choices of grammatical categories.
     */
    private static class GrammCatChoiceBuilder {
        /**
         * Returns a list of choices.
         *
         * @return List of choices.
         */
        private static List<GrammCat> getChoices() {
            return new GrammCatService().getAll();
        }

        /**
         * Returns a renderer for choices.
         *
         * @return A renderer.
         */
        private static IChoiceRenderer<GrammCat> getRenderer() {
            return GrammCat::getAbbreviation;
        }

        /**
         * Builds a dropdown choice for grammatical categories.
         *
         * @return A DropDownChoice component.
         */
        public static DropDownChoice<GrammCat> build() {
            return new DropDownChoice<>("grammCat", getChoices(), getRenderer());
        }
    }
}