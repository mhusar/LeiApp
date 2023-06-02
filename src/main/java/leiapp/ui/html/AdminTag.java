package leiapp.ui.html;

import org.apache.wicket.authorization.Action;
import org.apache.wicket.authroles.authorization.strategies.role.annotations.AuthorizeAction;
import org.apache.wicket.markup.html.WebMarkupContainer;

/**
 * A tag visible to admins only.
 */
@AuthorizeAction(action = Action.RENDER, roles = {"ADMIN"})
public class AdminTag extends WebMarkupContainer {
    /**
     * Creates a tag.
     *
     * @param id ID of tag
     */
    public AdminTag(String id) {
        super(id);
    }
}