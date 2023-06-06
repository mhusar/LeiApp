package leiapp.entity.bibliography;

import leiapp.ui.panel.ModalMessagePanel;
import org.apache.wicket.Page;
import org.apache.wicket.ajax.AjaxRequestTarget;
import org.apache.wicket.ajax.markup.html.AjaxLink;
import org.apache.wicket.markup.html.form.Form;
import org.apache.wicket.markup.html.form.RequiredTextField;
import org.apache.wicket.markup.html.form.TextArea;
import org.apache.wicket.model.IModel;

/**
 * A form for editing bibliography supplement entities.
 */
class SupplementEditForm extends Form<Supplement> {
    /**
     * Class of the next page.
     */
    private final Class<? extends Page> nextPageClass;

    /**
     * Creates a supplement edit form.
     *
     * @param model         supplement model that is edited
     * @param nextPageClass class of next page
     */
    public SupplementEditForm(IModel<Supplement> model, Class<? extends Page> nextPageClass) {
        super("supplementEditForm", model);
        this.nextPageClass = nextPageClass;

        add(new RequiredTextField<>("siglum"));
        add(new TextArea<>("description").setRequired(true));
        add(new CancelButton());
        add(new DeleteButton(model).setVisible(!(isSupplementTransient(model))));
    }

    /**
     * Checks if a supplement model is transient.
     *
     * @param model supplement model that is checked
     * @return True if a supplement model is transient; false otherwise.
     */
    private Boolean isSupplementTransient(IModel<Supplement> model) {
        return new SupplementService().isTransient(model.getObject());
    }

    /**
     * Called on form submit.
     */
    @Override
    protected void onSubmit() {
        SupplementService supplementService = new SupplementService();
        Supplement supplement = getModelObject();

        // set type always to CARD
        if (supplement.getType() == null) {
            supplement.setType(BibliographyType.Type.CARD);
        }

        if (supplementService.isTransient(supplement)) {
            supplementService.persist(supplement);
        } else {
            supplementService.merge(supplement);
        }

        if (nextPageClass != null) {
            setResponsePage(nextPageClass);
            return;
        }

        setResponsePage(SupplementEditPage.class);
    }

    /**
     * A button which cancels the editing of supplement entities.
     */
    private final class CancelButton extends AjaxLink<Supplement> {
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

            setResponsePage(SupplementIndexPage.class);
        }
    }

    /**
     * A button which deletes supplement entities.
     */
    private static final class DeleteButton extends AjaxLink<Supplement> {
        /**
         * Creates a delete button.
         *
         * @param model model which is deleted by the button
         */
        private DeleteButton(IModel<Supplement> model) {
            super("deleteButton", model);
        }

        /**
         * Called on button click.
         *
         * @param target target that produces an Ajax response
         */
        @Override
        public void onClick(AjaxRequestTarget target) {
            ModalMessagePanel SupplementDeleteConfirmPanel = (ModalMessagePanel) getPage()
                    .get("supplementDeleteConfirmPanel");
            SupplementDeleteConfirmPanel.show(target, getModel());
        }
    }
}
