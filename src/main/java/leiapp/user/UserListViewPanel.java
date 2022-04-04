package leiapp.user;

import leiapp.auth.UserRoles;
import leiapp.auth.WebSession;
import leiapp.ui.panel.FeedbackPanel;
import leiapp.ui.repeater.ListView;
import org.apache.wicket.Component;
import org.apache.wicket.MarkupContainer;
import org.apache.wicket.ajax.AjaxRequestTarget;
import org.apache.wicket.ajax.markup.html.AjaxLink;
import org.apache.wicket.authroles.authorization.strategies.role.annotations.AuthorizeAction;
import org.apache.wicket.markup.html.panel.Panel;
import org.apache.wicket.markup.repeater.util.ModelIteratorAdapter;
import org.apache.wicket.model.CompoundPropertyModel;
import org.apache.wicket.model.IModel;
import org.apache.wicket.model.Model;

import java.util.Iterator;

/**
 * A list view panel for users.
 */
@AuthorizeAction(action = "RENDER", roles = {UserRoles.ADMIN})
public class UserListViewPanel extends Panel {
    /**
     * Creates a list view panel for users.
     *
     * @param model model of active user
     */
    public UserListViewPanel(IModel<User> model) {
        super("userListViewPanel");
        add(new UserListView(model));
        setOutputMarkupId(true);
    }

    /**
     * A list view for users.
     */
    public static class UserListView extends ListView<User> {
        /**
         * Creates a user list view.
         *
         * @param model model of active user
         */
        public UserListView(IModel<User> model) {
            super("userListView", model);
        }

        /**
         * Returns an iterator for item models.
         *
         * @return An iterator.
         */
        @Override
        protected Iterator<IModel<User>> getItemModels() {
            Iterator<User> iterator = new UserService().getAll().iterator();
            return new ModelIteratorAdapter<>(iterator) {
                @Override
                protected IModel<User> model(User user) {
                    return Model.of(user);
                }
            };
        }

        /**
         * {@inheritDoc}
         */
        @Override
        protected boolean isEnabled(IModel<User> model) {
            return model.getObject().getEnabled();
        }

        /**
         * {@inheritDoc}
         */
        @Override
        protected String newLabelString(IModel<User> model) {
            return model.getObject().getRealName();
        }

        /**
         * {@inheritDoc}
         */
        @Override
        protected void onClick(AjaxRequestTarget target, IModel<User> model) {
            UserEditPage userEditPage = findParent(UserEditPage.class);
            UserEditPanel userEditPanel = (UserEditPanel) userEditPage.get("userEditPanel");
            MarkupContainer feedbackPanel = (FeedbackPanel) userEditPage.get("feedbackPanel");
            Component newUserEditForm = new UserEditForm(new CompoundPropertyModel<>(model));

            target.addChildren(this, AjaxLink.class);
            target.add(userEditPanel.addOrReplace(newUserEditForm));
            target.focusComponent(newUserEditForm.get("realName"));
            WebSession.get().clearFeedbackMessages();
            target.add(feedbackPanel);
        }
    }
}
