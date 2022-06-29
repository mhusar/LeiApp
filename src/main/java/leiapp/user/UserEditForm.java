package leiapp.user;

import leiapp.HomePage;
import leiapp.auth.AuthUtil;
import leiapp.auth.SignInPage;
import leiapp.auth.UserRoles;
import leiapp.auth.WebSession;
import org.apache.wicket.AttributeModifier;
import org.apache.wicket.ajax.AjaxRequestTarget;
import org.apache.wicket.ajax.markup.html.AjaxLink;
import org.apache.wicket.markup.html.form.*;
import org.apache.wicket.model.IModel;
import org.apache.wicket.model.PropertyModel;
import org.apache.wicket.validation.INullAcceptingValidator;
import org.apache.wicket.validation.IValidatable;
import org.apache.wicket.validation.IValidator;
import org.apache.wicket.validation.ValidationError;

import java.security.NoSuchAlgorithmException;
import java.security.spec.InvalidKeySpecException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * A form for editing users.
 */
class UserEditForm extends Form<User> {
    /**
     * Creates a user edit form.
     *
     * @param model edited user model
     */
    public UserEditForm(IModel<User> model) {
        super("userEditForm", model);
    }

    /**
     * Called when a user edit form is initialized.
     */
    @Override
    protected void onInitialize() {
        super.onInitialize();

        TextField<String> realNameTextField = new RequiredTextField<>("realName");
        TextField<String> usernameTextField = new RequiredTextField<>("username");
        ListChoice<UserRoles.Role> roleListChoice = new ListChoice<>("role",
                new PropertyModel<>(getModelObject(), "role"),
                new ArrayList<>(Arrays.asList(UserRoles.Role.values())),
                new EnumChoiceRenderer<>(), 3);

        add(realNameTextField.setOutputMarkupId(true));
        add(usernameTextField);
        add(new PasswordTextField("password").setResetPassword(false).setRequired(true));
        add(new CancelButton());

        if (WebSession.get().getUser().getRole().equals(UserRoles.Role.ADMIN)) {
            CheckBox enabledCheckBox = new CheckBox("enabled");
            boolean isUserTransient = new UserService().isTransient(getModelObject());

            add(roleListChoice);
            add(enabledCheckBox);
            add(new DeleteButton(getModel()).setVisible(!isUserTransient));

            if (isUserTransient) {
                enabledCheckBox.add(AttributeModifier.append("checked", "checked"));
            }

            roleListChoice.add(new RequiredRoleValidator());
        }

        add(new NumberTextField<>("settings.rowsPerPage"));
        realNameTextField.add(new UniqueRealNameValidator(getModel()));
        usernameTextField.add(new UniqueUsernameValidator(getModel()));
    }

    /**
     * Called on form submit.
     */
    @Override
    protected void onSubmit() {
        UserService userService = new UserService();
        User user = getModelObject();
        Integer userId = user.getId();
        boolean passwordChanged = true;

        if (userId != null) {
            User persistentUser = userService.find(userId);

            if (persistentUser != null) {
                passwordChanged = !user.getPassword().equals(persistentUser.getPassword());
            }
        }

        if (passwordChanged) {
            try {
                byte[] saltBytes = AuthUtil.createRandomSaltBytes();
                String hashedPassword = AuthUtil.hashPassword(user.getPassword(), saltBytes);

                user.setPassword(hashedPassword);
                user.setSalt(saltBytes);
            } catch (NoSuchAlgorithmException | InvalidKeySpecException ignored) {
            }
        }

        if (userService.isTransient(user)) {
            userService.persist(user);
        } else {
            User mergedUser = userService.merge(user);

            if (mergedUser.equals(WebSession.get().getUser())) {
                WebSession.get().getUser().getSettings().setRowsPerPage(mergedUser.getSettings().getRowsPerPage());
            }
        }

        if (WebSession.get().getUser().getRole().equals(UserRoles.Role.ADMIN)) {
            setResponsePage(UserEditPage.class);
        } else {
            setResponsePage(HomePage.class);
        }
    }

    /**
     * A button which cancels the editing of a user.
     */
    private static final class CancelButton extends AjaxLink<User> {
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
            if (WebSession.get().getUser().getRole().equals(UserRoles.Role.ADMIN)) {
                setResponsePage(UserEditPage.class);
            } else {
                setResponsePage(HomePage.class);
            }
        }
    }

    /**
     * A button which deletes a user.
     */
    private static final class DeleteButton extends AjaxLink<User> {
        /**
         * Creates a delete button.
         *
         * @param model model which is deleted by the button
         */
        private DeleteButton(IModel<User> model) {
            super("deleteButton", model);
        }

        /**
         * Called on button click.
         *
         * @param target target that produces an Ajax response
         */
        @Override
        public void onClick(AjaxRequestTarget target) {
            if (getModelObject().equals(WebSession.get().getUser())) {
                new UserService().remove(getModelObject());
                WebSession.get().invalidate();
                setResponsePage(SignInPage.class);
            } else {
                new UserService().remove(getModelObject());
                setResponsePage(UserEditPage.class);
            }
        }
    }

    /**
     * Checks if a user has a role.
     */
    private static class RequiredRoleValidator implements INullAcceptingValidator<UserRoles.Role> {
        /**
         * Validates value of a form component.
         *
         * @param validatable IValidatable instance that is validated
         */
        @Override
        public void validate(IValidatable<UserRoles.Role> validatable) {
            ValidationError error = new ValidationError();

            if (validatable.getValue() == null) {
                error.addKey("UserEditForm.role-is-required");
            }

            if (!(error.getKeys().isEmpty())) {
                validatable.error(error);
            }
        }
    }

    /**
     * Validates a user’s realName against other existent users.
     */
    private static class UniqueRealNameValidator implements IValidator<String> {
        /**
         * User model that is edited.
         */
        private final IModel<User> model;

        /**
         * Creates a realName validator.
         *
         * @param model user model that is edited
         */
        public UniqueRealNameValidator(IModel<User> model) {
            this.model = model;
        }

        /**
         * Validates value of a form component.
         *
         * @param validatable IValidatable instance that is validated
         */
        @Override
        public void validate(IValidatable<String> validatable) {
            ValidationError error = new ValidationError();
            UserService userService = new UserService();
            List<User> users = userService.findByRealName(validatable.getValue());

            for (User user : users) {
                if (userService.isTransient(model.getObject())) {
                    if (user != null) {
                        error.addKey("UserEditForm.realName-is-non-unique");
                    }
                } else if (user != null) {
                    if (!(user.equals(model.getObject()))) {
                        error.addKey("UserEditForm.realName-is-non-unique");
                    }
                }

                if (!(error.getKeys().isEmpty())) {
                    validatable.error(error);
                    break;
                }
            }
        }
    }

    /**
     * Validates a user’s username against other existent users.
     */
    private static class UniqueUsernameValidator implements IValidator<String> {
        /**
         * User model that is edited.
         */
        private final IModel<User> model;

        /**
         * Creates a username validator.
         *
         * @param model user model that is edited
         */
        public UniqueUsernameValidator(IModel<User> model) {
            this.model = model;
        }

        /**
         * Validates the value of a form component.
         *
         * @param validatable IValidatable instance that is validated
         */
        @Override
        public void validate(IValidatable<String> validatable) {
            ValidationError error = new ValidationError();
            UserService userService = new UserService();
            List<User> users = userService.findByUsername(validatable.getValue());

            for (User user : users) {
                if (userService.isTransient(model.getObject())) {
                    if (user != null) {
                        error.addKey("UserEditForm.username-is-non-unique");
                    }
                } else if (user != null) {
                    if (!(user.equals(model.getObject()))) {
                        error.addKey("UserEditForm.username-is-non-unique");
                    }
                }

                if (!(error.getKeys().isEmpty())) {
                    validatable.error(error);
                    break;
                }
            }
        }
    }
}
