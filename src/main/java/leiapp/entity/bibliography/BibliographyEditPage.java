package leiapp.entity.bibliography;

import leiapp.entity.bibliography.supplement.SupplementAutoCompleteTextField;
import leiapp.entity.dating.DatingEditPanel;
import leiapp.ui.label.TitleLabel;
import leiapp.ui.page.BasePage;
import org.apache.wicket.ajax.AjaxRequestTarget;
import org.apache.wicket.ajax.markup.html.AjaxLink;
import org.apache.wicket.ajax.markup.html.form.AjaxButton;
import org.apache.wicket.authroles.authorization.strategies.role.annotations.AuthorizeInstantiation;
import org.apache.wicket.markup.html.form.*;
import org.apache.wicket.model.*;

import javax.persistence.Persistence;
import java.io.Serializable;
import java.util.Arrays;
import java.util.List;

/**
 * A page with forms editing bibliography objects and their children.
 */
@AuthorizeInstantiation({"ADMIN"})
public class BibliographyEditPage extends BasePage {
    /**
     * A list view panel for bibliography data.
     */
    private BibliographyDatumListViewPanel bibliographyDatumListViewPanel;

    /**
     * A bibliography form.
     */
    private Form<Bibliography> form;

    /**
     * A bibliography model.
     */
    private IModel<Bibliography> model;

    /**
     * Creates a bibliography edit page.
     *
     * @param model a bibliography model.
     */
    public BibliographyEditPage(IModel<Bibliography> model) {
        super();
        Bibliography bibliography = model.getObject();

        if (bibliography.getId() == null
                || Persistence.getPersistenceUtil().isLoaded(bibliography, "bibliographyData")) {
            this.model = model;
        } else {
            Bibliography refreshedBibliography = new BibliographyService().refreshBibliographyData(bibliography);
            this.model = Model.of(refreshedBibliography);
        }
    }

    /**
     * Called when a bibliography edit page is initialized.
     */
    @Override
    protected void onInitialize() {
        super.onInitialize();

        form = new Form<>("form");
        form.setDefaultModel(new CompoundPropertyModel<>(model));

        DatingMappingIndexPanel datingMappingIndexPanel = new DatingMappingIndexPanel();
        DatingMappingEditPanel datingMappingEditPanel = new DatingMappingEditPanel(datingMappingIndexPanel);
        SupplementAutoCompleteTextField supplementTextField = new SupplementAutoCompleteTextField("supplement");
        TextField<String> siglumTextField = new TextField<>("siglum");
        TextArea<String> descriptionTextArea = new TextArea<>("description");
        DropDownChoice<BibliographyOrigin.Origin> bibliographyOriginChoice = new BibliographyOriginChoiceBuilder(form)
                .build();
        DropDownChoice<CardCategory.Category> cardCategoryChoice = new CardCategoryChoiceBuilder(form).build();
        bibliographyDatumListViewPanel = new BibliographyDatumListViewPanel(model);

        add(new TitleLabel(getString("BibliographyEditPage.header")));
        form.add(supplementTextField);
        form.add(siglumTextField);
        form.add(descriptionTextArea);
        form.add(bibliographyOriginChoice);
        form.add(cardCategoryChoice);
        form.add(new AddDataButton());
        form.add(new CancelButton());
        form.add(new ConfirmButton(form));
        form.add(bibliographyDatumListViewPanel);
        add(form);
        add(new DatingEditPanel(datingMappingEditPanel));
        add(new DatingMappingDeleteConfirmPanel(datingMappingIndexPanel));
        add(datingMappingEditPanel);
        add(datingMappingIndexPanel);
    }

    /**
     * Updates the bibliography model.
     *
     * @param model a bibliography model.
     */
    protected void updateModel(IModel<Bibliography> model) {
        this.model = model;
        form.setDefaultModel(new CompoundPropertyModel<>(model));
        bibliographyDatumListViewPanel.setDefaultModel(model);
    }

    /**
     * A builder class for dropdown choices of card categories.
     */
    private static class CardCategoryChoiceBuilder implements Serializable {
        /**
         * The parent form.
         */
        private final Form<?> form;

        /**
         * Creates a choice builder.
         *
         * @param form the parent form
         */
        public CardCategoryChoiceBuilder(Form<?> form) {
            this.form = form;
        }

        /**
         * Returns a list of choices.
         *
         * @return List of choices.
         */
        private List<CardCategory.Category> getChoices() {
            return Arrays.asList(CardCategory.Category.values());
        }

        /**
         * Returns a renderer for choices.
         *
         * @return A renderer.
         */
        private IChoiceRenderer<CardCategory.Category> getRenderer() {
            return CardCategory.Category::name;
        }

        /**
         * Builds a dropdown choice for card categories.
         *
         * @return A DropDownChoice component.
         */
        public DropDownChoice<CardCategory.Category> build() {
            return new DropDownChoice<>("category", new PropertyModel<>(form.getDefaultModel(), "category"),
                    new LoadableDetachableModel<>() {
                        @Override
                        protected List<CardCategory.Category> load() {
                            return getChoices();
                        }
                    }, getRenderer());
        }
    }

    /**
     * A button which adds bibliography data.
     */
    private class AddDataButton extends AjaxLink<Void> {
        /**
         * Creates a button.
         */
        public AddDataButton() {
            super("addDataButton");
        }

        /**
         * Called on click.
         *
         * @param target target that produces an Ajax response
         */
        @Override
        public void onClick(AjaxRequestTarget target) {
            Bibliography bibliography = (Bibliography) bibliographyDatumListViewPanel.getDefaultModelObject();
            BibliographyDatum bibliographyDatum = new BibliographyDatum();

            bibliographyDatum.setBibliography(bibliography);
            bibliographyDatum.setPageNumberNeeded(false);
            bibliographyDatum.setSiglumDated(false);

            bibliography.getBibliographyData().add(bibliographyDatum);
            target.add(bibliographyDatumListViewPanel);
        }
    }

    /**
     * A button which cancels editing.
     */
    private class CancelButton extends AjaxLink<Void> {
        /**
         * Creates a button.
         */
        public CancelButton() {
            super("cancelButton");
        }

        /**
         * Called on click.
         *
         * @param target target that produces an Ajax response
         */
        @Override
        public void onClick(AjaxRequestTarget target) {
            target.add(BibliographyEditPage.this);
        }
    }

    /**
     * A button which confirms editing.
     */
    private class ConfirmButton extends AjaxButton {
        /**
         * Creates a button.
         *
         * @param form a form
         */
        public ConfirmButton(Form<?> form) {
            super("confirmButton", form);
        }

        /**
         * Called on click.
         *
         * @param target target that produces an Ajax response
         */
        @Override
        public void onSubmit(AjaxRequestTarget target) {
            Bibliography bibliography = model.getObject();
            BibliographyService bibliographyService = new BibliographyService();

            if (bibliographyService.isTransient(bibliography)) {
                bibliographyService.persist(bibliography);
            } else {
                Bibliography mergedBibliography = bibliographyService.merge(bibliography);
                BibliographyEditPage.this.updateModel(Model.of(mergedBibliography));
            }

            target.add(BibliographyEditPage.this);
        }
    }
}
