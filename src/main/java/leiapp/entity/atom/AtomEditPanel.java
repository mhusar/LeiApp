package leiapp.entity.atom;

import leiapp.auth.WebSession;
import leiapp.entity.article.Article;
import leiapp.entity.article.ArticleService;
import leiapp.entity.bibliography.BibliographyDatumAutoCompleteTextField;
import leiapp.entity.bibliography.BibliographyDatumService;
import leiapp.entity.bibliography.composite.CompositeBibliography;
import leiapp.entity.bibliography.composite.BibliographySearchPanel;
import leiapp.entity.dating.Dating;
import leiapp.entity.diaphasia.Diaphasia;
import leiapp.entity.diaphasia.DiaphasiaService;
import leiapp.entity.inventory.Inventory;
import leiapp.entity.geography.LangGeo;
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
import org.apache.wicket.model.*;

import java.io.Serializable;
import java.util.ArrayList;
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

    private final DropDownChoice<Dating> datingDropChoice;
    private final DropDownChoice<Diaphasia> diaphasiaDropChoice;
    private final DropDownChoice<Inventory> inventoryDropChoice;
    private final DropDownChoice<GrammCat> grammCatDropChoice;
    private final DropDownChoice<LangGeo> langGeoDropChoice;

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
        TextField<String> textPassageTextField = new TextField<>("textPassage");
        TextArea<String> definitionTextarea = new TextArea<>("definition");

        TextArea<String> langGeoFootnoteTextarea = new TextArea<>("langGeoFootnote");
        TextArea<String> formFootnoteTextarea = new TextArea<>("formFootnote");
        TextArea<String> grammCatFootnoteTextarea = new TextArea<>("grammCatFootnote");
        TextArea<String> siglumFootnoteTextarea = new TextArea<>("siglumFootnote");
        TextArea<String> textPassageFootnoteTextarea = new TextArea<>("textPassageFootnote");
        TextArea<String> atomFootnoteTextarea = new TextArea<>("atomFootnote");
        inventoryDropChoice = new InventoryChoiceBuilder().build();

        getForm().add(feedbackPanel);
        getForm().add(formTextField.setLabel(new ResourceModel("AtomEditPanel.formOfAtom")));
        getForm().add(orderForm1TextField);
        getForm().add(orderForm2TextField);
        getForm().add(diaphasiaDropChoice.setOutputMarkupId(true));
        getForm().add(grammCatDropChoice.setRequired(true).setOutputMarkupId(true));
        getForm().add(langGeoDropChoice.setOutputMarkupId(true));
        getForm().add(datingDropChoice.setOutputMarkupId(true));
        getForm().add(bibliographyTextField.setEnabled(false));
        getForm().add(bibliographySearchLink);
        getForm().add(textPassageTextField);
        getForm().add(definitionTextarea.setLabel(new ResourceModel("AtomEditPanel.definitionOfAtom"))
                .setRequired(true));
        getForm().add(inventoryDropChoice.setOutputMarkupId(true));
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
    public void show(AjaxRequestTarget target, CompoundPropertyModel<Atom> model) {
        super.show(target, model);
        datingDropChoice.setModel(new PropertyModel<>(model, "dating"));
        diaphasiaDropChoice.setModel(new PropertyModel<>(model, "diaphasia"));
        inventoryDropChoice.setModel(new PropertyModel<>(model, "inventory"));
        grammCatDropChoice.setModel(new PropertyModel<>(model, "grammCat"));
        langGeoDropChoice.setModel(new PropertyModel<>(model, "langGeo"));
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

            AtomEditPanel.this.hide(target);
            bibliographySearchPanel.show(target, new CompoundPropertyModel<>(new CompositeBibliography()));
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
     * A builder class for dropdown choices of inventories.
     */
    private class InventoryChoiceBuilder implements Serializable {
        /**
         * Returns a list of choices.
         *
         * @return List of choices.
         */
        private List<Inventory> getChoices() {
            Atom atom = (Atom) AtomEditPanel.this.getForm().getDefaultModelObject();

            if (atom != null) {
                Article article = atom.getArticle();

                return new ArticleService().getInventories(article);
            } else {
                return new ArrayList<>();
            }
        }

        /**
         * Returns a renderer for choices.
         *
         * @return A renderer.
         */
        private IChoiceRenderer<Inventory> getRenderer() {
            return Inventory::getName;
        }

        /**
         * Builds a dropdown choice for inventory.
         *
         * @return A DropDownChoice component.
         */
        public DropDownChoice<Inventory> build() {
            Atom atom = (Atom) AtomEditPanel.this.getForm().getDefaultModelObject();

            return new DropDownChoice<>("inventory", new PropertyModel<>(atom, "inventory"),
                    new LoadableDetachableModel<>() {
                        @Override
                        protected List<Inventory> load() {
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