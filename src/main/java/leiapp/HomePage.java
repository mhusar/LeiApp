package leiapp;

import leiapp.data._import.ImportPage;
import leiapp.entity.author.AuthorIndexPage;
import leiapp.entity.author.EditableAuthorIndexPage;
import leiapp.entity.big.BigDataIndexPage;
import leiapp.entity.diaphasia.DiaphasiaIndexPage;
import leiapp.entity.geography.LangGeoIndexPage;
import leiapp.entity.grammcat.GrammCatIndexPage;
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
        BookmarkablePageLink<Void> authorIndexPageLink = new BookmarkablePageLink<>("authorIndexPageLink",
                AuthorIndexPage.class);
        BookmarkablePageLink<Void> bigIndexPageLink = new BookmarkablePageLink<>("bigIndexPageLink",
                BigDataIndexPage.class);
        BookmarkablePageLink<Void> editableAuthorIndexPageLink = new BookmarkablePageLink<>("editableAuthorIndexPageLink",
                EditableAuthorIndexPage.class);
        BookmarkablePageLink<Void> diaphasiaIndexPageLink = new BookmarkablePageLink<>("diaphasiaIndexPageLink",
                DiaphasiaIndexPage.class);
        BookmarkablePageLink<Void> grammCatIndexPageLink = new BookmarkablePageLink<>("grammCatIndexPageLink",
                GrammCatIndexPage.class);
        BookmarkablePageLink<Void> langGeoIndexPageLink = new BookmarkablePageLink<>("langGeoIndexPageLink",
                LangGeoIndexPage.class);
        BookmarkablePageLink<Void> userEditPageLink = new BookmarkablePageLink<>("userEditPageLink",
                UserEditPage.class);
        BookmarkablePageLink<Void> importPageLink = new AdminBookmarkablePageLink("importPageLink",
                ImportPage.class);

        add(authorIndexPageLink);
        add(bigIndexPageLink);
        add(editableAuthorIndexPageLink);
        add(diaphasiaIndexPageLink);
        add(grammCatIndexPageLink);
        add(langGeoIndexPageLink);
        add(userEditPageLink);
        add(importPageLink);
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
