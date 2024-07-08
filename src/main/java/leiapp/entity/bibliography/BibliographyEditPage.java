package leiapp.entity.bibliography;

import leiapp.ui.label.TitleLabel;
import leiapp.ui.page.BasePage;
import org.apache.wicket.ajax.AjaxRequestTarget;
import org.apache.wicket.ajax.markup.html.AjaxLink;
import org.apache.wicket.ajax.markup.html.form.AjaxButton;
import org.apache.wicket.markup.html.form.*;
import org.apache.wicket.model.CompoundPropertyModel;
import org.apache.wicket.model.IModel;
import org.apache.wicket.model.LoadableDetachableModel;
import org.apache.wicket.model.PropertyModel;

import java.io.Serializable;
import java.util.Arrays;
import java.util.List;

/**
 * A page with forms editing bibliography objects and their children.
 */
public class BibliographyEditPage extends BasePage {
    /**
     * A bibliography model.
     */
    private final IModel<Bibliography> model;

    /**
     * Creates a bibliography edit page.
     *
     * @param model a bibliography model.
     */
    public BibliographyEditPage(IModel<Bibliography> model) {
        super(model);
        this.model = model;
    }

    /**
     * Called when a bibliography edit page is initialized.
     */
    @Override
    protected void onInitialize() {
        super.onInitialize();

        Form<Bibliography> form = new Form<>("form");
        TextField<String> siglumTextField = new TextField<>("siglum");
        TextArea<String> descriptionTextArea = new TextArea<>("description");
        DropDownChoice<BibliographyOrigin.Origin> bibliographyOriginDropDownChoice = new BibliographyOriginChoiceBuilder()
                .build();
        DropDownChoice<CardCategory.Category> cardCategoryDropDownChoice = new CardCategoryChoiceBuilder().build();

        form.setDefaultModel(new CompoundPropertyModel<>(model));
        form.add(siglumTextField);
        form.add(descriptionTextArea);
        form.add(bibliographyOriginDropDownChoice);
        form.add(cardCategoryDropDownChoice);
        form.add(new CancelButton());
        form.add(new ConfirmButton(form));
        add(new TitleLabel(getString("BibliographyEditPage.header")));
        add(form);
        add(new DatingMappingIndexPanel());
        add(new BibliographyDatumListViewPanel(model));
    }

    /**
     * A builder class for dropdown choices of card categories.
     */
    private class CardCategoryChoiceBuilder implements Serializable {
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
            Bibliography bibliography = (Bibliography) BibliographyEditPage.this.getDefaultModelObject();

            return new DropDownChoice<>("cardCategory", new PropertyModel<>(bibliography, "category"),
                    new LoadableDetachableModel<>() {
                        @Override
                        protected List<CardCategory.Category> load() {
                            return getChoices();
                        }
                    }, getRenderer());
        }
    }

    /**
     * A builder class for dropdown choices of bibliography origins.
     */
    private class BibliographyOriginChoiceBuilder implements Serializable {
        /**
         * Returns a list of choices.
         *
         * @return List of choices.
         */
        private List<BibliographyOrigin.Origin> getChoices() {
            return Arrays.asList(BibliographyOrigin.Origin.values());
        }

        /**
         * Returns a renderer for choices.
         *
         * @return A renderer.
         */
        private IChoiceRenderer<BibliographyOrigin.Origin> getRenderer() {
            return BibliographyOrigin.Origin::name;
        }

        /**
         * Builds a dropdown choice for bibliography origins.
         *
         * @return A DropDownChoice component.
         */
        public DropDownChoice<BibliographyOrigin.Origin> build() {
            Bibliography bibliography = (Bibliography) BibliographyEditPage.this.getDefaultModelObject();

            return new DropDownChoice<>("bibliographyOrigin", new PropertyModel<>(bibliography, "origin"),
                    new LoadableDetachableModel<>() {
                        @Override
                        protected List<BibliographyOrigin.Origin> load() {
                            return getChoices();
                        }
                    }, getRenderer());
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
            Bibliography bibliography = (Bibliography) getForm().getDefaultModelObject();
            Bibliography mergedBibliography = new BibliographyService().merge(bibliography);

            getForm().setDefaultModel(new CompoundPropertyModel<>(mergedBibliography));
            target.add(BibliographyEditPage.this);
        }
    }
}
