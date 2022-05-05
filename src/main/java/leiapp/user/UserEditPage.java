package leiapp.user;

import leiapp.auth.UserRoles;
import leiapp.auth.WebSession;
import leiapp.ui.label.TitleLabel;
import leiapp.ui.page.BasePage;
import leiapp.ui.panel.FeedbackPanel;
import org.apache.wicket.Component;
import org.apache.wicket.MarkupContainer;
import org.apache.wicket.ajax.AjaxRequestTarget;
import org.apache.wicket.ajax.markup.html.AjaxLink;
import org.apache.wicket.authroles.authorization.strategies.role.annotations.AuthorizeAction;
import org.apache.wicket.authroles.authorization.strategies.role.annotations.AuthorizeInstantiation;
import org.apache.wicket.model.CompoundPropertyModel;
import org.apache.wicket.model.Model;

/**
 * A page containing a user list and a user edit form.
 */
@AuthorizeInstantiation("SIGNED_IN")
public class UserEditPage extends BasePage {
    /**
     * Model of the edited user object.
     */
    private final CompoundPropertyModel<User> model;

    /**
     * Creates a user edit page.
     */
    public UserEditPage() {
        // reload user object to prevent a StaleObjectStateException
        User sessionUser = WebSession.get().getUser();
        User user = new UserService().find(sessionUser.getId());

        model = new CompoundPropertyModel<>(user);
    }

    /**
     * Called when a user edit page is initialized.
     */
    @Override
    protected void onInitialize() {
        super.onInitialize();
        MarkupContainer feedbackPanel = new FeedbackPanel();

        add(new TitleLabel(getString("UserEditPage.header")));
        add(feedbackPanel);
        add(new UserEditPanel(model));
        add(new UserListViewPanel(model));
        add(new AddUserButton());
        feedbackPanel.setOutputMarkupId(true);
    }

    /**
     * Returns markup variations based on user roles.
     *
     * @return An identifier for a markup variation.
     */
    @Override
    public String getVariation() {
        User sessionUser = WebSession.get().getUser();

        if (sessionUser != null && sessionUser.getRole().equals(UserRoles.Role.ADMIN)) {
            return super.getVariation();
        } else {
            return "user";
        }
    }

    /**
     * A button which starts the creation of a new user.
     */
    @AuthorizeAction(action = "RENDER", roles = {UserRoles.ADMIN})
    private static final class AddUserButton extends AjaxLink<Void> {
        /**
         * Creates an add user button.
         */
        private AddUserButton() {
            super("addUserButton");
        }

        /**
         * Called on button click.
         *
         * @param target target that produces an Ajax response
         */
        @Override
        public void onClick(AjaxRequestTarget target) {
            MarkupContainer userEditPage = findParent(UserEditPage.class);
            MarkupContainer userListViewPanel = (UserListViewPanel) userEditPage.get("userListViewPanel");
            MarkupContainer feedbackPanel = (FeedbackPanel) userEditPage.get("feedbackPanel");
            Component userListView = new UserListViewPanel.UserListView(new Model<>(new User()));
            MarkupContainer userEditPanel = (UserEditPanel) userEditPage.get("userEditPanel");
            User user = new User();
            UserSettings userSettings = new UserSettings();
            Component userEditForm = new UserEditForm(new CompoundPropertyModel<>(user));

            userSettings.setUser(user);
            user.setSettings(userSettings);
            target.add(userListViewPanel.addOrReplace(userListView));
            target.add(userEditPanel.addOrReplace(userEditForm));
            target.focusComponent(userEditForm.get("realName"));
            WebSession.get().clearFeedbackMessages();
            target.add(feedbackPanel);
        }
    }
}
