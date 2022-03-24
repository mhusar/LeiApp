package leiapp.entity.author;

import leiapp.ui.panel.ModalMessagePanel;
import org.apache.wicket.Page;
import org.apache.wicket.ajax.AjaxRequestTarget;
import org.apache.wicket.ajax.markup.html.AjaxLink;
import org.apache.wicket.markup.html.form.*;
import org.apache.wicket.markup.html.form.validation.AbstractFormValidator;
import org.apache.wicket.model.IModel;
import org.apache.wicket.validation.ValidationError;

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

        TextField<String> firstNameTextField = new TextField<>("firstName");
        TextField<String> lastNameTextField = new TextField<>("lastName");

        add(firstNameTextField);
        add(lastNameTextField);
        add(new RequiredTextField<>("label"));
        add(new TextField<>("byname1"));
        add(new TextField<>("byname2"));
        add(new TextField<>("comment"));
        add(new TextField<>("dateOfBirth"));
        add(new TextField<>("dateOfDeath"));
        add(new TextField<>("information"));
        add(new CheckBox("isAuthor"));
        add(new CheckBox("isEditor"));
        add(new CheckBox("isDictionaryAuthor"));
        add(new CheckBox("isEditorOfRecords"));
        add(new CheckBox("isLeiAuthor"));
        add(new TextField<>("link"));
        add(new TextField<>("placeOfBirth"));
        add(new TextField<>("placeOfDeath"));
        add(new TextField<>("sources"));

        add(new CancelButton());
        add(new DeleteButton(model).setVisible(!(isAuthorTransient(model))));
        add(new FirstNameLastNameValidator(firstNameTextField, lastNameTextField));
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

    /**
     * Validates that an author has either a first name or a last name.
     */
    private static class FirstNameLastNameValidator extends AbstractFormValidator {
        private final FormComponent<?>[] components;

        /**
         * Creates a validator for text fields
         *
         * @param firstNameTextField first name text field
         * @param lastNameTextField last name text field
         */
        public FirstNameLastNameValidator(TextField<String> firstNameTextField, TextField<String> lastNameTextField) {
            components = new FormComponent<?>[]{firstNameTextField, lastNameTextField};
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
            final FormComponent<?> formComponent1 = components[1];

            if (formComponent0.getInput().equals("") && formComponent1.getInput().equals("")) {
                ValidationError error = new ValidationError();

                error.addKey("AuthorEditForm.firstNameOrLastNameRequired");
                formComponent0.error(error);
            }
        }
    }
}
