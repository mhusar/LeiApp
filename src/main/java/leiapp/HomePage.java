package leiapp;

import leiapp.auth.WebSession;
import leiapp.ui.label.TitleLabel;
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
        BookmarkablePageLink<Void> userEditLink = new BookmarkablePageLink<>("userEditLink", UserEditPage.class);

        // check if the session is expired
        WebSession.get().checkSessionExpired();

        add(userEditLink);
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
