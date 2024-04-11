package leiapp;

import leiapp.data._import.ImportPage;
import leiapp.entity.article.ArticleIndexPage;
import leiapp.entity.author.AuthorIndexPage;
import leiapp.entity.author.EditableAuthorIndexPage;
import leiapp.entity.bibliography.supplement.SupplementIndexPage;
import leiapp.entity.bibliography.composite.BibliographyIndexPage;
import leiapp.entity.diaphasia.DiaphasiaIndexPage;
import leiapp.entity.geography.LangGeoIndexPage;
import leiapp.entity.grammcat.GrammCatIndexPage;
import leiapp.entity.inventory.IiifInventoryIndexPage;
import leiapp.entity.molecule.classifier.MoleculeClassifierIndexPage;
import leiapp.entity.sector.SectorMappingPage;
import leiapp.entity.xml.document.DocumentEditPage;
import leiapp.ui.html.AdminTag;
import leiapp.ui.label.TitleLabel;
import leiapp.ui.html.AdminLink;
import leiapp.ui.page.BasePage;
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

        // Administration
        AdminTag administrationHeader = new AdminTag("administrationHeader");
        AdminLink importPageLink = new AdminLink("importPageLink", ImportPage.class);

        // Base data
        BookmarkablePageLink<Void> moleculeClassifierIndexPageLink = new BookmarkablePageLink<>(
                "moleculeClassifierIndexPageLink", MoleculeClassifierIndexPage.class);

        AdminTag baseDataHeader = new AdminTag("baseDataHeader");
        AdminLink authorIndexPageLink = new AdminLink("authorIndexPageLink", AuthorIndexPage.class);
        AdminLink editableAuthorIndexPageLink = new AdminLink("editableAuthorIndexPageLink",
                EditableAuthorIndexPage.class);
        AdminLink diaphasiaIndexPageLink = new AdminLink("diaphasiaIndexPageLink", DiaphasiaIndexPage.class);
        AdminLink documentEditPage = new AdminLink("documentEditPageLink", DocumentEditPage.class);
        AdminLink grammCatIndexPageLink = new AdminLink("grammCatIndexPageLink", GrammCatIndexPage.class);
        AdminLink iiifInventoryIndexPageLink = new AdminLink("iiifInventoryIndexPageLink",
                IiifInventoryIndexPage.class);
        AdminLink langGeoIndexPageLink = new AdminLink("langGeoIndexPageLink", LangGeoIndexPage.class);
        AdminLink sectorMappingPageLink = new AdminLink("sectorMappingPageLink", SectorMappingPage.class);

        // Bibliography
        AdminTag bibliographyHeader = new AdminTag("bibliographyHeader");
        BookmarkablePageLink<Void> bibliographyIndexPageLink = new BookmarkablePageLink<>("bibliographyIndexPageLink",
                BibliographyIndexPage.class);
        BookmarkablePageLink<Void> publicBibliographyIndexPageLink1 = new BookmarkablePageLink<>(
                "publicBibliographyIndexPageLink1",
                leiapp.entity.bibliography.composite.public1.PublicBibliographyIndexPage.class);
        BookmarkablePageLink<Void> publicBibliographyIndexPageLink2 = new BookmarkablePageLink<>(
                "publicBibliographyIndexPageLink2",
                leiapp.entity.bibliography.composite.public2.PublicBibliographyIndexPage.class);
        AdminLink supplementIndexPageLink = new AdminLink("supplementIndexPageLink", SupplementIndexPage.class);

        add(administrationHeader);
        add(articleIndexPageLink);
        add(authorIndexPageLink);
        add(baseDataHeader);
        add(bibliographyHeader);
        add(bibliographyIndexPageLink);
        add(diaphasiaIndexPageLink);
        add(documentEditPage);
        add(editableAuthorIndexPageLink);
        add(grammCatIndexPageLink);
        add(iiifInventoryIndexPageLink);
        add(importPageLink);
        add(langGeoIndexPageLink);
        add(moleculeClassifierIndexPageLink);
        add(publicBibliographyIndexPageLink1);
        add(publicBibliographyIndexPageLink2);
        add(sectorMappingPageLink);
        add(supplementIndexPageLink);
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
