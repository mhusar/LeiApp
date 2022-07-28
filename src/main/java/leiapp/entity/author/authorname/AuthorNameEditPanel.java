package leiapp.entity.author.authorname;

import leiapp.auth.WebSession;
import leiapp.entity.author.AuthorService;
import leiapp.ui.panel.FeedbackPanel;
import leiapp.ui.panel.ModalFormPanel;
import leiapp.ui.table.GenericDataTable;
import org.apache.wicket.ajax.AjaxRequestTarget;
import org.apache.wicket.authorization.Action;
import org.apache.wicket.authroles.authorization.strategies.role.annotations.AuthorizeAction;
import org.apache.wicket.markup.html.WebMarkupContainer;
import org.apache.wicket.markup.html.form.Form;
import org.apache.wicket.markup.html.form.FormComponent;
import org.apache.wicket.markup.html.form.TextField;
import org.apache.wicket.markup.html.form.validation.AbstractFormValidator;
import org.apache.wicket.validation.ValidationError;

/**
 * A panel containing a modal window dialog to edit an author name.
 */
@AuthorizeAction(action = Action.RENDER, roles = {"SIGNED_IN"})
public class AuthorNameEditPanel extends ModalFormPanel<AuthorName> {
    /**
     * A data table.
     */
    private final GenericDataTable<AuthorName> dataTable;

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
    public AuthorNameEditPanel(GenericDataTable<AuthorName> dataTable, WebMarkupContainer container) {
        super("authorNameEditPanel");
        this.dataTable = dataTable;
        this.container = container;
        TextField<String> firstNameTextField = new TextField<>("firstName");
        TextField<String> lastNameTextField = new TextField<>("lastName");
        feedbackPanel = new FeedbackPanel();

        getForm().add(feedbackPanel);
        getForm().add(firstNameTextField);
        getForm().add(lastNameTextField);
        getForm().add(new FirstNameLastNameValidator(firstNameTextField, lastNameTextField));
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public String getTitleString() {
        AuthorName authorName = (AuthorName) getForm().getDefaultModelObject();
        String titleString;

        if (authorName == null) {
            titleString = getString("AuthorNameEditPanel.createTitle");
        } else {
            if (new AuthorNameService().isTransient(authorName)) {
                titleString = getString("AuthorNameEditPanel.createTitle");
            } else {
                titleString = getString("AuthorNameEditPanel.editTitle");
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
     * Persists or merges the author name of the parent author.
     *
     * @param target target that produces an Ajax response
     */
    @Override
    @SuppressWarnings("unused")
    public void onConfirm(AjaxRequestTarget target, Form<?> form) {
        AuthorNameService authorNameService = new AuthorNameService();
        AuthorName authorName = (AuthorName) getForm().getDefaultModelObject();

        if (authorNameService.isTransient(authorName)) {
            new AuthorService().merge(authorName.getAuthor());
        } else {
            authorNameService.merge(authorName);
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
     * Validates that an author name has either a first name or a last name.
     */
    private static class FirstNameLastNameValidator extends AbstractFormValidator {
        private final FormComponent<?>[] components;

        /**
         * Creates a validator for text fields
         *
         * @param firstNameTextField first name text field
         * @param lastNameTextField  last name text field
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

                error.addKey("AuthorNameEditPanel.firstNameOrLastNameRequired");
                formComponent0.error(error);
            }
        }
    }
}