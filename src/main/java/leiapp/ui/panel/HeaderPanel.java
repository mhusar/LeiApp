package leiapp.ui.panel;

import leiapp.HomePage;
import leiapp.auth.AuthUtil;
import leiapp.user.UserEditPage;
import org.apache.wicket.AttributeModifier;
import org.apache.wicket.Page;
import org.apache.wicket.markup.ComponentTag;
import org.apache.wicket.markup.html.TransparentWebMarkupContainer;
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
    public HeaderPanel(Class<? extends Page> activePageClass, boolean hasFullWidth) {
        super("headerPanel");

        WebMarkupContainer container = new TransparentWebMarkupContainer("container") {
            @Override
            protected void onComponentTag(ComponentTag tag) {
                super.onComponentTag(tag);

                if (hasFullWidth) {
                    tag.put("class", "container-fluid");
                } else {
                    tag.put("class", "container");
                }
            }
        };
        WebMarkupContainer homePageItem = new WebMarkupContainer("homePageItem");
        WebMarkupContainer userEditItem = new WebMarkupContainer("userEditItem");

        BookmarkablePageLink<Void> homePageLink = new BookmarkablePageLink<>("homePageLink", HomePage.class);
        BookmarkablePageLink<Void> userEditLink = new BookmarkablePageLink<>("userEditLink", UserEditPage.class);
        Link<Void> logoutLink = new Link<>("logoutLink") {
            public void onClick() {
                AuthUtil.logout();
            }
        };

        homePageItem.add(homePageLink);
        userEditItem.add(userEditLink);

        add(container);
        container.add(homePageItem);
        container.add(userEditItem);
        container.add(logoutLink);

        if (activePageClass.equals(UserEditPage.class)) {
            userEditItem.add(AttributeModifier.append("class", "active"));
        }
    }
}
