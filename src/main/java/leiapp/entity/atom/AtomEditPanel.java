package leiapp.entity.atom;

import leiapp.auth.WebSession;
import leiapp.entity.big.BigData;
import leiapp.entity.big.BigDataAutoCompleteTextField;
import leiapp.entity.grammcat.GrammCat;
import leiapp.entity.grammcat.GrammCatService;
import leiapp.ui.panel.FeedbackPanel;
import leiapp.ui.panel.ModalFormPanel;
import org.apache.wicket.ajax.AjaxRequestTarget;
import org.apache.wicket.authorization.Action;
import org.apache.wicket.authroles.authorization.strategies.role.annotations.AuthorizeAction;
import org.apache.wicket.extensions.ajax.markup.html.autocomplete.AutoCompleteTextField;
import org.apache.wicket.extensions.markup.html.repeater.data.table.DataTable;
import org.apache.wicket.markup.html.WebMarkupContainer;
import org.apache.wicket.markup.html.form.*;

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

        TextField<String> cardFolderTextField = new TextField<>("card.folder");
        NumberTextField<Integer> cardFolderIndexTextField = new NumberTextField<>("card.folderIndex", Integer.class);
        TextField<String> cardFormTextField = new RequiredTextField<>("card.form");
        TextField<String> cardGrammCatTextField = new RequiredTextField<>("card.grammCat");
        TextArea<String> cardDefinitionTextarea = new TextArea<>("card.definition");
        TextField<String> cardSiglumTextField = new RequiredTextField<>("card.siglum");
        TextField<String> cardTextPassageTextField = new TextField<>("card.textPassage");
        TextArea<String> cardContextTextarea = new TextArea<>("card.context");

        TextField<String> etymonTextField = new RequiredTextField<>("etymon");
        TextField<String> formTextField = new RequiredTextField<>("form");
        DropDownChoice<GrammCat> grammCatDropChoice = GrammCatChoiceBuilder.build();
        TextArea<String> definitionTextarea = new TextArea<>("definition");
        AutoCompleteTextField<BigData> bigDataTextField = new BigDataAutoCompleteTextField("bigData");
        TextField<String> datingTextField = new RequiredTextField<>("dating");

        getForm().add(feedbackPanel);
        getForm().add(cardFolderTextField);
        getForm().add(cardFolderIndexTextField);
        getForm().add(cardFormTextField);
        getForm().add(cardGrammCatTextField);
        getForm().add(cardDefinitionTextarea.setRequired(true));
        getForm().add(cardSiglumTextField);
        getForm().add(cardTextPassageTextField);
        getForm().add(cardContextTextarea);
        getForm().add(etymonTextField);
        getForm().add(formTextField);
        getForm().add(grammCatDropChoice);
        getForm().add(definitionTextarea.setRequired(true));
        getForm().add(bigDataTextField);
        getForm().add(datingTextField);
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