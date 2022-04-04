package leiapp.user;

import leiapp.ui.repeater.ListView;
import org.apache.wicket.markup.repeater.util.ModelIteratorAdapter;
import org.apache.wicket.model.IModel;
import org.apache.wicket.model.Model;

import java.util.Iterator;

/**
 * A list view listing all available users.
 */
public abstract class UserListView extends ListView<User> {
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
}
