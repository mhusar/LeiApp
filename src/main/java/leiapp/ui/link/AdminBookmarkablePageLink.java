package leiapp.ui.link;

import org.apache.wicket.Page;
import org.apache.wicket.authorization.Action;
import org.apache.wicket.authroles.authorization.strategies.role.annotations.AuthorizeAction;
import org.apache.wicket.markup.html.link.BookmarkablePageLink;

/**
 * A bookmarkable link visible to admins only.
 */
@AuthorizeAction(action = Action.RENDER, roles = {"ADMIN"})
public class AdminBookmarkablePageLink extends BookmarkablePageLink<Void> {
    /**
     * Creates a page link.
     *
     * @param id        ID of link
     * @param pageClass class of page
     */
    public AdminBookmarkablePageLink(String id, Class<? extends Page> pageClass) {
        super(id, pageClass);
    }
}