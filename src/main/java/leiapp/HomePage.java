package leiapp;

import leiapp.data._import.ImportPage;
import leiapp.entity.article.ArticleIndexPage;
import leiapp.entity.author.AuthorIndexPage;
import leiapp.entity.author.EditableAuthorIndexPage;
import leiapp.entity.bibliography.composite.BibliographyIndexPage;
import leiapp.entity.bibliography.composite._public.PublicBibliographyIndexPage;
import leiapp.entity.diaphasia.DiaphasiaIndexPage;
import leiapp.entity.geography.LangGeoIndexPage;
import leiapp.entity.grammcat.GrammCatIndexPage;
import leiapp.entity.molecule.classifier.MoleculeClassifierIndexPage;
import leiapp.entity.sector.SectorMappingPage;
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
        BookmarkablePageLink<Void> articleIndexPageLink = new BookmarkablePageLink<>("articleIndexPageLink",
                ArticleIndexPage.class);
        BookmarkablePageLink<Void> moleculeClassifierIndexPageLink = new BookmarkablePageLink<>("moleculeClassifierIndexPageLink",
                MoleculeClassifierIndexPage.class);
        BookmarkablePageLink<Void> authorIndexPageLink = new AdminBookmarkablePageLink("authorIndexPageLink",
                AuthorIndexPage.class);
        BookmarkablePageLink<Void> bibliographyIndexPageLink = new BookmarkablePageLink<>("bibliographyIndexPageLink",
                BibliographyIndexPage.class);
        BookmarkablePageLink<Void> publicBibliographyIndexPageLink = new BookmarkablePageLink<>(
                "publicBibliographyIndexPageLink", PublicBibliographyIndexPage.class);
        BookmarkablePageLink<Void> editableAuthorIndexPageLink = new AdminBookmarkablePageLink("editableAuthorIndexPageLink",
                EditableAuthorIndexPage.class);
        BookmarkablePageLink<Void> diaphasiaIndexPageLink = new AdminBookmarkablePageLink("diaphasiaIndexPageLink",
                DiaphasiaIndexPage.class);
        BookmarkablePageLink<Void> grammCatIndexPageLink = new AdminBookmarkablePageLink("grammCatIndexPageLink",
                GrammCatIndexPage.class);
        BookmarkablePageLink<Void> sectorMappingPageLink = new AdminBookmarkablePageLink("sectorMappingPageLink",
                SectorMappingPage.class);
        BookmarkablePageLink<Void> langGeoIndexPageLink = new AdminBookmarkablePageLink("langGeoIndexPageLink",
                LangGeoIndexPage.class);
        BookmarkablePageLink<Void> userEditPageLink = new BookmarkablePageLink<>("userEditPageLink",
                UserEditPage.class);
        BookmarkablePageLink<Void> importPageLink = new AdminBookmarkablePageLink("importPageLink",
                ImportPage.class);

        add(articleIndexPageLink);
        add(moleculeClassifierIndexPageLink);
        add(authorIndexPageLink);
        add(bibliographyIndexPageLink);
        add(publicBibliographyIndexPageLink);
        add(editableAuthorIndexPageLink);
        add(diaphasiaIndexPageLink);
        add(grammCatIndexPageLink);
        add(sectorMappingPageLink);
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
