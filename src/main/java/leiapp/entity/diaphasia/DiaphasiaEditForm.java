package leiapp.entity.diaphasia;

import leiapp.ui.panel.ModalMessagePanel;
import org.apache.wicket.Page;
import org.apache.wicket.ajax.AjaxRequestTarget;
import org.apache.wicket.ajax.markup.html.AjaxLink;
import org.apache.wicket.markup.html.form.Form;
import org.apache.wicket.markup.html.form.RequiredTextField;
import org.apache.wicket.model.IModel;

/**
 * A form for editing diaphasia.
 */
class DiaphasiaEditForm extends Form<Diaphasia> {
    /**
     * Class of the next page.
     */
    private final Class<? extends Page> nextPageClass;

    /**
     * Creates a diaphasia edit form.
     *
     * @param model         diaphasia model that is edited
     * @param nextPageClass class of next page
     */
    public DiaphasiaEditForm(IModel<Diaphasia> model, Class<? extends Page> nextPageClass) {
        super("diaphasiaEditForm", model);
        this.nextPageClass = nextPageClass;

        add(new RequiredTextField<>("name"));
        add(new RequiredTextField<>("abbreviation"));
        add(new CancelButton());
        add(new DeleteButton(model).setVisible(!(isDiaphasiaTransient(model))));
    }

    /**
     * Checks if a diaphasia model is transient.
     *
     * @param model diaphasia model that is checked
     * @return True if a diaphasia model is transient; false otherwise.
     */
    private Boolean isDiaphasiaTransient(IModel<Diaphasia> model) {
        return new DiaphasiaService().isTransient(model.getObject());
    }

    /**
     * Called on form submit.
     */
    @Override
    protected void onSubmit() {
        DiaphasiaService diaphasiaService = new DiaphasiaService();
        Diaphasia diaphasia = getModelObject();

        if (diaphasiaService.isTransient(diaphasia)) {
            diaphasiaService.persist(diaphasia);
        } else {
            diaphasiaService.merge(diaphasia);
        }

        if (nextPageClass != null) {
            setResponsePage(nextPageClass);
            return;
        }

        setResponsePage(DiaphasiaEditPage.class);
    }

    /**
     * A button which cancels the editing of diaphasia.
     */
    private final class CancelButton extends AjaxLink<Diaphasia> {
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

            setResponsePage(DiaphasiaIndexPage.class);
        }
    }

    /**
     * A button which deletes diaphasia.
     */
    private static final class DeleteButton extends AjaxLink<Diaphasia> {
        /**
         * Creates a delete button.
         *
         * @param model model which is deleted by the button
         */
        private DeleteButton(IModel<Diaphasia> model) {
            super("deleteButton", model);
        }

        /**
         * Called on button click.
         *
         * @param target target that produces an Ajax response
         */
        @Override
        public void onClick(AjaxRequestTarget target) {
            ModalMessagePanel DiaphasiaDeleteConfirmPanel = (ModalMessagePanel) getPage()
                    .get("diaphasiaDeleteConfirmPanel");
            DiaphasiaDeleteConfirmPanel.show(target, getModel());
        }
    }
}
