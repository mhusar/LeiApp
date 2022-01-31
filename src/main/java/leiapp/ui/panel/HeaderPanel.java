package leiapp.ui.panel;

import leiapp.HomePage;
import leiapp.auth.AuthHelper;
import leiapp.user.UserEditPage;
import org.apache.wicket.AttributeModifier;
import org.apache.wicket.Page;
import org.apache.wicket.markup.html.WebMarkupContainer;
import org.apache.wicket.markup.html.link.BookmarkablePageLink;
import org.apache.wicket.markup.html.link.Link;
import org.apache.wicket.markup.html.panel.Panel;

/**
 * A panel that provides shortcuts to main parts of the app.
 */
public class HeaderPanel extends Panel {
    /**
     * Creates a header panel.
     *
     * @param activePageClass class of active page
     */
    public HeaderPanel(Class<? extends Page> activePageClass) {
        super("headerPanel");

        WebMarkupContainer homePageItem = new WebMarkupContainer("homePageItem");
        WebMarkupContainer userEditItem = new WebMarkupContainer("userEditItem");

        BookmarkablePageLink<Void> homePageLink = new BookmarkablePageLink<>("homePageLink", HomePage.class);
        BookmarkablePageLink<Void> userEditLink = new BookmarkablePageLink<>("userEditLink", UserEditPage.class);
        Link<Void> logoutLink = new Link<Void>("logoutLink") {
            public void onClick() {
                AuthHelper.logout();
            }
        };

        homePageItem.add(homePageLink);
        userEditItem.add(userEditLink);

        add(homePageItem);
        add(userEditItem);
        add(logoutLink);

        if (activePageClass.equals(UserEditPage.class)) {
            userEditItem.add(AttributeModifier.append("class", "active"));
        }
    }
}
