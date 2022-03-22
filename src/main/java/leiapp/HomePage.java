package leiapp;

import leiapp.data._import.ImportPage;
import leiapp.entity.author.AuthorIndexPage;
import leiapp.ui.label.TitleLabel;
import leiapp.ui.link.AdminBookmarkablePageLink;
import leiapp.ui.page.BasePage;
import leiapp.user.UserEditPage;
import org.apache.wicket.authroles.authorization.strategies.role.annotations.AuthorizeInstantiation;
import org.apache.wicket.markup.html.link.BookmarkablePageLink;

/**
 * The home or index page of the application.
 */
@AuthorizeInstantiation("SIGNED_IN")
public class HomePage extends BasePage {
    /**
     * Initializes a home page.
     */
    public HomePage() {
        BookmarkablePageLink<Void> authorIndexLink = new BookmarkablePageLink<>("authorIndexLink",
                AuthorIndexPage.class);
        BookmarkablePageLink<Void> userEditLink = new BookmarkablePageLink<>("userEditLink", UserEditPage.class);
        BookmarkablePageLink<Void> importLink = new AdminBookmarkablePageLink("importLink", ImportPage.class);

        add(authorIndexLink);
        add(userEditLink);
        add(importLink);
    }

    /**
     * Called when a home page is initialized.
     */
    @Override
    protected void onInitialize() {
        super.onInitialize();
        add(new TitleLabel(getString("HomePage.overview")));
    }
}
