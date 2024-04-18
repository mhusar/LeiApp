package leiapp.entity.atom;

import leiapp.auth.WebSession;
import leiapp.entity.bibliography.BibliographyDatumAutoCompleteTextField;
import leiapp.entity.bibliography.BibliographyDatumService;
import leiapp.entity.bibliography.composite.BibliographySearchPanel;
import leiapp.entity.bibliography.composite.CompositeBibliography;
import leiapp.entity.card.IiifCard;
import leiapp.entity.dating.Dating;
import leiapp.entity.dating.DatingEditPanel;
import leiapp.entity.diaphasia.Diaphasia;
import leiapp.entity.diaphasia.DiaphasiaService;
import leiapp.entity.geography.LangGeo;
import leiapp.entity.grammcat.GrammCat;
import leiapp.entity.grammcat.GrammCatService;
import leiapp.entity.sense.Sense;
import leiapp.entity.sense.SenseShortDefinitionAutoCompleteTextArea;
import leiapp.entity.xml.document.DocumentProfile;
import leiapp.ui.iiif.IiifViewer;
import leiapp.ui.panel.FeedbackPanel;
import leiapp.ui.panel.OffCanvasFormPanel;
import leiapp.ui.xmleditor.XmlEditor;
import org.apache.wicket.Component;
import org.apache.wicket.ajax.AjaxRequestTarget;
import org.apache.wicket.ajax.markup.html.AjaxLink;
import org.apache.wicket.ajax.markup.html.form.AjaxButton;
import org.apache.wicket.authorization.Action;
import org.apache.wicket.authroles.authorization.strategies.role.annotations.AuthorizeAction;
import org.apache.wicket.extensions.markup.html.repeater.data.table.DataTable;
import org.apache.wicket.markup.html.WebMarkupContainer;
import org.apache.wicket.markup.html.basic.Label;
import org.apache.wicket.markup.html.form.*;
import org.apache.wicket.markup.html.form.validation.AbstractFormValidator;
import org.apache.wicket.markup.repeater.data.GridView;
import org.apache.wicket.model.*;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/**
 * A panel containing a dialog to edit an atom.
 */
@AuthorizeAction(action = Action.RENDER, roles = {"SIGNED_IN"})
public class AtomEditPanel extends OffCanvasFormPanel<Atom> {
    /**
     * A data table.
     */
    private DataTable<Atom, String> dataTable = null;

    /**
     * A grid view.
     */
    private GridView<IiifCard> gridView = null;

    /**
     * A column displaying a card.
     */
    private WebMarkupContainer cardColumn;

    /**
     * A container with data table controls.
     */
    private final WebMarkupContainer container;

    /**
     * A feedback panel.
     */
    private FeedbackPanel feedbackPanel;

    /**
     * A dating drop-down choice.
     */
    private DropDownChoice<Dating> datingDropChoice;

    /**
     * A diaphasia drop-down choice.
     */
    private DropDownChoice<Diaphasia> diaphasiaDropChoice;

    /**
     * A grammatical category drop-down choice.
     */
    private DropDownChoice<GrammCat> grammCatDropChoice;

    /**
     * A language geography drop-down choice.
     */
    private DropDownChoice<LangGeo> langGeoDropChoice;

    /**
     * Creates a panel.
     *
     * @param dataTable data table that is refreshed
     * @param container a container with data table controls.
     */
    public AtomEditPanel(DataTable<Atom, String> dataTable, WebMarkupContainer container) {
        super("atomEditPanel", Dimension.H_100, Orientation.TOP, Size.XL, DialogType.CONFIRM_CANCEL);
        this.dataTable = dataTable;
        this.container = container;
    }

    /**
     * Creates a panel.
     *
     * @param gridView  grid view that is refreshed
     * @param container a container with grid view controls.
     */
    public AtomEditPanel(GridView<IiifCard> gridView, WebMarkupContainer container) {
        super("atomEditPanel", Dimension.H_100, Orientation.TOP, Size.XL, DialogType.CONFIRM_CANCEL);
        this.gridView = gridView;
        this.container = container;
    }

    /**
     * Called on initialize.
     */
    @Override
    protected void onInitialize() {
        super.onInitialize();
        this.feedbackPanel = new FeedbackPanel();

        TextField<String> formTextField = new RequiredTextField<>("form");
        TextField<String> orderForm1TextField = new TextField<>("orderForm1");
        TextField<String> orderForm2TextField = new TextField<>("orderForm2");
        datingDropChoice = new DatingChoiceBuilder().build();
        diaphasiaDropChoice = new DiaphasiaChoiceBuilder().build();
        grammCatDropChoice = new GrammCatChoiceBuilder().build();
        langGeoDropChoice = new LangGeoChoiceBuilder().build();
        BibliographyDatumAutoCompleteTextField bibliographyTextField =
                new BibliographyDatumAutoCompleteTextField("bibliographyDatum");
        AjaxLink<Void> bibliographySearchLink = new BibliographySearchLink();
        TextField<String> dating2TextField = new TextField<>("alternativeDating.datingString");
        AjaxLink<Void> dating2EditLink = new DatingEditLink();
        DatingEditPanel dating2EditPanel = new DatingEditPanel(this);
        TextField<String> textPassageTextField = new TextField<>("textPassage");
        Form<?> form = getForm();
        TextArea<Sense> definitionTextArea = new SenseShortDefinitionAutoCompleteTextArea(form);
        TextArea<String> notesTextArea = new TextArea<>("notes");
        XmlEditor langGeoXmlEditor = new XmlEditor("langGeoFootnote",
                new PropertyModel<>(form.getDefaultModel(), "langGeoFootnote"), DocumentProfile.Profile.FOOTNOTE);
        XmlEditor formFootnoteXmlEditor = new XmlEditor("formFootnote",
                new PropertyModel<>(form.getDefaultModel(), "formFootnote"), DocumentProfile.Profile.FOOTNOTE);
        XmlEditor grammCatFootnoteXmlEditor = new XmlEditor("grammCatFootnote", 
                new PropertyModel<>(form.getDefaultModel(), "grammCatFootnote"), DocumentProfile.Profile.FOOTNOTE);
        XmlEditor siglumFootnoteXmlEditor = new XmlEditor("siglumFootnote", 
                new PropertyModel<>(form.getDefaultModel(), "siglumFootnote"), DocumentProfile.Profile.FOOTNOTE);
        XmlEditor textPassageFootnoteXmlEditor = new XmlEditor("textPassageFootnote", 
                new PropertyModel<>(form.getDefaultModel(), "textPassageFootnote"), DocumentProfile.Profile.FOOTNOTE);
        XmlEditor atomFootnoteXmlEditor = new XmlEditor("atomFootnote", 
                new PropertyModel<>(form.getDefaultModel(), "atomFootnote"), DocumentProfile.Profile.FOOTNOTE);
        cardColumn = new WebMarkupContainer("cardColumn");

        form.add(feedbackPanel);
        form.add(formTextField.setLabel(new ResourceModel("AtomEditPanel.formOfAtom")));
        form.add(orderForm1TextField);
        form.add(orderForm2TextField);
        form.add(diaphasiaDropChoice.setOutputMarkupId(true));
        form.add(grammCatDropChoice.setRequired(true).setOutputMarkupId(true));
        form.add(langGeoDropChoice.setOutputMarkupId(true));
        form.add(datingDropChoice.setOutputMarkupId(true));
        form.add(bibliographyTextField.setEnabled(false));
        form.add(bibliographySearchLink);
        form.add(dating2TextField.setEnabled(false).setOutputMarkupId(true));
        form.add(dating2EditLink);
        form.add(textPassageTextField);
        form.add(definitionTextArea.setLabel(new ResourceModel("AtomEditPanel.definitionOfAtom"))
                .setRequired(true));
        cardColumn.add(new Label("card"));
        form.add(cardColumn.setOutputMarkupId(true));
        form.add(notesTextArea);
        //form.add(langGeoFootnoteTextarea);
        form.add(langGeoXmlEditor);
        form.add(formFootnoteXmlEditor);
        form.add(grammCatFootnoteXmlEditor);
        form.add(siglumFootnoteXmlEditor);
        form.add(textPassageFootnoteXmlEditor);
        form.add(atomFootnoteXmlEditor);
        add(dating2EditPanel);

        // check if bibliographyDatum is null
        form.add(new BibliographyValidator(bibliographyTextField));
        getFooter().add(new CloneButton(form));
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void show(AjaxRequestTarget target, CompoundPropertyModel<Atom> model) {
        super.show(target, model);
        Component viewer = getForm().get("cardColumn:card");

        datingDropChoice.setModel(new PropertyModel<>(model, "dating"));
        diaphasiaDropChoice.setModel(new PropertyModel<>(model, "diaphasia"));
        grammCatDropChoice.setModel(new PropertyModel<>(model, "grammCat"));
        langGeoDropChoice.setModel(new PropertyModel<>(model, "langGeo"));

        if (model != null && model.getObject().getCard() instanceof IiifCard) {
            viewer.replaceWith(new IiifViewer("card", new PropertyModel<>(model, "card")));
            cardColumn.setVisible(true);
        } else if (!(viewer instanceof Label)) {
            viewer.replaceWith(new Label("card"));
            cardColumn.setVisible(false);
        } else {
            cardColumn.setVisible(false);
        }

        target.add(cardColumn);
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
        Component viewer = getForm().get("viewer");

        if (viewer instanceof IiifViewer) {
            ((IiifViewer) viewer).destroy(target);
        }

        WebSession.get().clearFeedbackMessages();
        target.add(feedbackPanel);
    }

    /**
     * Persists or merges an atom.
     *
     * @param target target that produces an Ajax response
     */
    @Override
    public void onConfirm(AjaxRequestTarget target, Form<?> form) {
        AtomService atomService = new AtomService();
        Atom atom = (Atom) getForm().getDefaultModelObject();
        Component viewer = getForm().get("viewer");

        if (atomService.isTransient(atom)) {
            atomService.persist(atom);
        } else {
            atomService.merge(atom);
        }

        if (dataTable != null) {
            target.add(dataTable);
        }

        if (gridView != null) {
            target.add(gridView.getParent());
        }

        if (container != null) {
            target.add(container);
        }

        if (viewer instanceof IiifViewer) {
            ((IiifViewer) viewer).destroy(target);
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
     * Validates if the bibliography datum of an atom is null.
     *
     * To use just setRequired(true) does not work. Maybe because the field is disabled.
     */
    private static class BibliographyValidator extends AbstractFormValidator {
        /**
         * Form components.
         */
        private final FormComponent<?>[] components;

        /**
         * Creates a bibliography validator
         *
         * @param textField bibliography text field
         */
        public BibliographyValidator(BibliographyDatumAutoCompleteTextField textField) {
            components = new FormComponent<?>[]{textField};
        }

        /**
         * Returns an array of dependent form components.
         *
         * @return Form components.
         */
        @Override
        public FormComponent<?>[] getDependentFormComponents() {
            return components;
        }

        /**
         * Validates the form.
         *
         * @param form a form
         */
        @Override
        public void validate(Form<?> form) {
            final FormComponent<?> formComponent0 = components[0];

            if (formComponent0.getValue().equals("")) {
                form.error(form.getString("AtomEditPanel.bibliography-datum-is-null"));
            }
        }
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
            BibliographySearchPanel bibliographySearchPanel = (BibliographySearchPanel) AtomEditPanel.this
                    .getParent().get("bibliographySearchPanel");

            bibliographySearchPanel.show(target, new CompoundPropertyModel<>(new CompositeBibliography()));
        }
    }

    /**
     * Clones and saves an Atom when clicked.
     */
    private class CloneButton extends AjaxButton {
        /**
         * Creates a button.
         */
        public CloneButton(Form<?> form) {
            super("cloneButton", form);
        }

        /**
         * Called on error
         *
         * @param target request target
         */
        @Override
        protected void onError(AjaxRequestTarget target) {
            AtomEditPanel.this.onError(target, getForm());
        }

        /**
         * Called when the button is clicked.
         *
         * @param target target that produces an Ajax response
         */
        @Override
        public void onSubmit(AjaxRequestTarget target) {
            Atom atom = (Atom) AtomEditPanel.this.getForm().getDefaultModelObject();

            AtomEditPanel.this.onConfirm(target, getForm());
            getForm().setDefaultModel(null);
            getForm().clearInput();
            getForm().setDefaultModel(new CompoundPropertyModel<>(atom.clone()));
        }
    }

    /**
     * A builder class for dropdown choices of dating objects.
     */
    private class DatingChoiceBuilder implements Serializable {
        /**
         * Returns a list of choices.
         *
         * @return List of choices.
         */
        private List<Dating> getChoices() {
            Atom atom = (Atom) AtomEditPanel.this.getForm().getDefaultModelObject();

            if (atom != null && atom.getBibliographyDatum() != null) {
                return new BibliographyDatumService().getDatings(atom.getBibliographyDatum());
            } else {
                return new ArrayList<>();
            }
        }

        /**
         * Returns a renderer for choices.
         *
         * @return A renderer.
         */
        private IChoiceRenderer<Dating> getRenderer() {
            return Dating::getDatingString;
        }

        /**
         * Builds a dropdown choice for grammatical categories.
         *
         * @return A DropDownChoice component.
         */
        public DropDownChoice<Dating> build() {
            Atom atom = (Atom) AtomEditPanel.this.getForm().getDefaultModelObject();

            return new DropDownChoice<>("dating", new PropertyModel<>(atom, "dating"),
                    new LoadableDetachableModel<>() {
                        @Override
                        protected List<Dating> load() {
                            return getChoices();
                        }
                    }, getRenderer());
        }
    }

    /**
     * Creates a link which opens a DatingEditPanel.
     */
    private class DatingEditLink extends AjaxLink<Void> {
        /**
         * Creates a link.
         */
        public DatingEditLink() {
            super("alternativeDatingEditLink");
        }

        /**
         * Called on click.
         *
         * @param target target that produces an Ajax response
         */
        @Override
        public void onClick(AjaxRequestTarget target) {
            Atom atom = (Atom) AtomEditPanel.this.getForm().getDefaultModelObject();
            DatingEditPanel datingEditPanel = (DatingEditPanel) AtomEditPanel.this.get("datingEditPanel1");

            datingEditPanel.setAtomModel(Model.of(atom));
            datingEditPanel.show(target, new CompoundPropertyModel<>(atom.getAlternativeDating()));
        }
    }

    /**
     * A builder class for dropdown choices of diaphasia.
     */
    private class DiaphasiaChoiceBuilder implements Serializable {
        /**
         * Returns a list of choices.
         *
         * @return List of choices.
         */
        private List<Diaphasia> getChoices() {
            return new DiaphasiaService().getAll();
        }

        /**
         * Returns a renderer for choices.
         *
         * @return A renderer.
         */
        private IChoiceRenderer<Diaphasia> getRenderer() {
            return Diaphasia::getAbbreviation;
        }

        /**
         * Builds a dropdown choice for diaphasia.
         *
         * @return A DropDownChoice component.
         */
        public DropDownChoice<Diaphasia> build() {
            Atom atom = (Atom) AtomEditPanel.this.getForm().getDefaultModelObject();

            return new DropDownChoice<>("diaphasia", new PropertyModel<>(atom, "diaphasia"),
                    new LoadableDetachableModel<>() {
                        @Override
                        protected List<Diaphasia> load() {
                            return getChoices();
                        }
                    }, getRenderer());
        }
    }

    /**
     * A builder class for dropdown choices of grammatical categories.
     */
    private class GrammCatChoiceBuilder implements Serializable {
        /**
         * Returns a list of choices.
         *
         * @return List of choices.
         */
        private List<GrammCat> getChoices() {
            return new GrammCatService().getAll();
        }

        /**
         * Returns a renderer for choices.
         *
         * @return A renderer.
         */
        private IChoiceRenderer<GrammCat> getRenderer() {
            return GrammCat::getAbbreviation;
        }

        /**
         * Builds a dropdown choice for grammatical categories.
         *
         * @return A DropDownChoice component.
         */
        public DropDownChoice<GrammCat> build() {
            Atom atom = (Atom) AtomEditPanel.this.getForm().getDefaultModelObject();

            return new DropDownChoice<>("grammCat", new PropertyModel<>(atom, "grammCat"),
                    new LoadableDetachableModel<>() {
                        @Override
                        protected List<GrammCat> load() {
                            return getChoices();
                        }
                    }, getRenderer());
        }
    }

    /**
     * A builder class for dropdown choices of language geography objects.
     */
    private class LangGeoChoiceBuilder implements Serializable {
        /**
         * Returns a list of choices.
         *
         * @return List of choices.
         */
        private List<LangGeo> getChoices() {
            Atom atom = (Atom) AtomEditPanel.this.getForm().getDefaultModelObject();

            if (atom != null && atom.getBibliographyDatum() != null) {
                return new BibliographyDatumService().getLangGeos(atom.getBibliographyDatum());
            } else {
                return new ArrayList<>();
            }
        }

        /**
         * Returns a renderer for choices.
         *
         * @return A renderer.
         */
        private IChoiceRenderer<LangGeo> getRenderer() {
            return LangGeo::getLangGeoString;
        }

        /**
         * Builds a dropdown choice for grammatical categories.
         *
         * @return A DropDownChoice component.
         */
        public DropDownChoice<LangGeo> build() {
            Atom atom = (Atom) AtomEditPanel.this.getForm().getDefaultModelObject();

            return new DropDownChoice<>("langGeo", new PropertyModel<>(atom, "langGeo"),
                    new LoadableDetachableModel<>() {
                        @Override
                        protected List<LangGeo> load() {
                            return getChoices();
                        }
                    }, getRenderer());
        }
    }
}