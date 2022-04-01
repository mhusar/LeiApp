package leiapp.entity.grammcat;

import leiapp.ui.panel.ModalMessagePanel;
import org.apache.wicket.Page;
import org.apache.wicket.ajax.AjaxRequestTarget;
import org.apache.wicket.ajax.markup.html.AjaxLink;
import org.apache.wicket.markup.html.form.Form;
import org.apache.wicket.markup.html.form.RequiredTextField;
import org.apache.wicket.model.IModel;

/**
 * A form for editing grammatical categories.
 */
class GrammCatEditForm extends Form<GrammCat> {
    /**
     * Class of the next page.
     */
    private final Class<? extends Page> nextPageClass;

    /**
     * Creates a grammatical category edit form.
     *
     * @param model         grammatical category model that is edited
     * @param nextPageClass class of next page
     */
    public GrammCatEditForm(IModel<GrammCat> model, Class<? extends Page> nextPageClass) {
        super("grammCatEditForm", model);
        this.nextPageClass = nextPageClass;

        add(new RequiredTextField<>("name"));
        add(new RequiredTextField<>("abbreviation"));
        add(new CancelButton());
        add(new DeleteButton(model).setVisible(!(isGrammCatTransient(model))));
    }

    /**
     * Checks if a grammatical category model is transient.
     *
     * @param model grammatical category model that is checked
     * @return True if a grammatical category model is transient; false otherwise.
     */
    private Boolean isGrammCatTransient(IModel<GrammCat> model) {
        return new GrammCatService().isTransient(model.getObject());
    }

    /**
     * Called on form submit.
     */
    @Override
    protected void onSubmit() {
        GrammCatService grammCatService = new GrammCatService();
        GrammCat grammCat = getModelObject();

        if (grammCatService.isTransient(grammCat)) {
            grammCatService.persist(grammCat);
        } else {
            grammCatService.merge(grammCat);
        }

        if (nextPageClass != null) {
            setResponsePage(nextPageClass);
            return;
        }

        setResponsePage(GrammCatEditPage.class);
    }

    /**
     * A button which cancels the editing of a grammatical category.
     */
    private final class CancelButton extends AjaxLink<GrammCat> {
        /**
         * Creates a cancel button.
         */
        public CancelButton() {
            super("cancelButton");
        }

        /**
         * Called on button click.
         *
         * @param target target that produces an Ajax response
         */
        @Override
        public void onClick(AjaxRequestTarget target) {
            if (nextPageClass != null) {
                setResponsePage(nextPageClass);
                return;
            }

            setResponsePage(GrammCatIndexPage.class);
        }
    }

    /**
     * A button which deletes a grammatical category.
     */
    private static final class DeleteButton extends AjaxLink<GrammCat> {
        /**
         * Creates a delete button.
         *
         * @param model model which is deleted by the button
         */
        private DeleteButton(IModel<GrammCat> model) {
            super("deleteButton", model);
        }

        /**
         * Called on button click.
         *
         * @param target target that produces an Ajax response
         */
        @Override
        public void onClick(AjaxRequestTarget target) {
            ModalMessagePanel GrammCatDeleteConfirmPanel = (ModalMessagePanel) getPage()
                    .get("grammCatDeleteConfirmPanel");
            GrammCatDeleteConfirmPanel.show(target, getModel());
        }
    }
}
