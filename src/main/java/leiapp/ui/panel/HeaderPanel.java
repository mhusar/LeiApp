package leiapp.ui.panel;

import leiapp.HomePage;
import leiapp.auth.AuthUtil;
import leiapp.entity.article.ArticlePlaceholderIndexPage;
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
     * The class of the active page.
     */
    private final Class<? extends Page> activePageClass;

    /**
     * Creates a header panel.
     *
     * @param activePageClass class of active page
     */
    public HeaderPanel(Class<? extends Page> activePageClass, boolean hasFullWidth) {
        super("headerPanel");
        this.activePageClass = activePageClass;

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
        WebMarkupContainer articlePlaceholderIndexPageItem = new WebMarkupContainer("articlePlaceholderIndexPageItem");
        WebMarkupContainer userEditItem = new WebMarkupContainer("userEditItem");

        BookmarkablePageLink<Void> homePageLink = new ActiveStateLink("homePageLink", HomePage.class);
        BookmarkablePageLink<Void> articlePlaceholderIndexPageLink = new ActiveStateLink(
                "articlePlaceholderIndexPageLink", ArticlePlaceholderIndexPage.class);
        BookmarkablePageLink<Void> userEditLink = new ActiveStateLink("userEditLink", UserEditPage.class);
        Link<Void> logoutLink = new Link<>("logoutLink") {
            public void onClick() {
                AuthUtil.logout();
            }
        };

        homePageItem.add(homePageLink);
        articlePlaceholderIndexPageItem.add(articlePlaceholderIndexPageLink);
        userEditItem.add(userEditLink);

        add(container);
        container.add(homePageItem);
        add(articlePlaceholderIndexPageItem);
        container.add(userEditItem);
        container.add(logoutLink);

        if (activePageClass.equals(UserEditPage.class)) {
            userEditItem.add(AttributeModifier.append("class", "active"));
        }
    }

    /**
     * A bookmarkable page link with active state.
     */
    private class ActiveStateLink extends BookmarkablePageLink<Void> {
        /**
         * Creates a link to a page.
         *
         * @param id        ID of link
         * @param pageClass page class
         * @param <C>       class of page
         */
        public <C extends Page> ActiveStateLink(String id, Class<C> pageClass) {
            super(id, pageClass);
        }

        /**
         * Called on component tag.
         *
         * @param tag component tag
         */
        @Override
        protected void onComponentTag(ComponentTag tag) {
            super.onComponentTag(tag);

            if (activePageClass.equals(getPageClass())) {
                tag.put("class", "nav-link active");
            }
        }
    }
}
