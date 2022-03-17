package leiapp.entity.author;

import leiapp.ui.panel.ModalMessagePanel;
import org.apache.wicket.Page;
import org.apache.wicket.ajax.AjaxRequestTarget;
import org.apache.wicket.ajax.markup.html.AjaxLink;
import org.apache.wicket.markup.html.form.Form;
import org.apache.wicket.markup.html.form.RequiredTextField;
import org.apache.wicket.model.IModel;

/**
 * A form for editing parts of speech.
 */
class AuthorEditForm extends Form<Author> {
    /**
     * Class of the next page.
     */
    private final Class<? extends Page> nextPageClass;

    /**
     * Creates a part of speech edit form.
     *
     * @param model         part of speech model that is edited
     * @param nextPageClass class of next page
     */
    public AuthorEditForm(IModel<Author> model, Class<? extends Page> nextPageClass) {
        super("authorEditForm", model);

        this.nextPageClass = nextPageClass;
        RequiredTextField<String> firstNameTextField = new RequiredTextField<>("firstName");
        RequiredTextField<String> lastNameTextField = new RequiredTextField<>("lastName");
        RequiredTextField<String> fullNameTextField = new RequiredTextField<>("fullName");

        add(firstNameTextField);
        add(lastNameTextField);
        add(fullNameTextField);
        add(new CancelButton());
        add(new DeleteButton(model).setVisible(!(isAuthorTransient(model))));
    }

    /**
     * Checks if a part of speech model is transient.
     *
     * @param model part of speech model that is checked
     * @return True if a part of speech model is transient; false otherwise.
     */
    private Boolean isAuthorTransient(IModel<Author> model) {
        return new AuthorService().isTransient(model.getObject());
    }

    /**
     * Called on form submit.
     */
    @Override
    protected void onSubmit() {
        AuthorService authorService = new AuthorService();
        Author author = getModelObject();

        if (authorService.isTransient(author)) {
            authorService.persist(author);
        } else {
            authorService.merge(author);
        }

        if (nextPageClass != null) {
            setResponsePage(nextPageClass);
            return;
        }

        setResponsePage(AuthorEditPage.class);
    }

    /**
     * A button which cancels the editing of a part of speech.
     */
    private final class CancelButton extends AjaxLink<Author> {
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

            setResponsePage(AuthorIndexPage.class);
        }
    }

    /**
     * A button which deletes a part of speech.
     */
    private static final class DeleteButton extends AjaxLink<Author> {
        /**
         * Creates a delete button.
         *
         * @param model model which is deleted by the button
         */
        private DeleteButton(IModel<Author> model) {
            super("deleteButton", model);
        }

        /**
         * Called on button click.
         *
         * @param target target that produces an Ajax response
         */
        @Override
        public void onClick(AjaxRequestTarget target) {
            ModalMessagePanel AuthorDeleteConfirmPanel = (ModalMessagePanel) getPage().get("authorDeleteConfirmPanel");

            AuthorDeleteConfirmPanel.show(target, getModel());
        }
    }
}
