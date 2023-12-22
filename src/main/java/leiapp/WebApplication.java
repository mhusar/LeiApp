package leiapp;

import leiapp.auth.SignInPage;
import leiapp.auth.WebSession;
import leiapp.data._import.ImportPage;
import leiapp.entity.article.ArticleEditPage;
import leiapp.entity.article.ArticleIndexPage;
import leiapp.entity.author.AuthorEditPage;
import leiapp.entity.author.AuthorIndexPage;
import leiapp.entity.author.authorname.AuthorNameEditPage;
import leiapp.entity.author.EditableAuthorIndexPage;
import leiapp.entity.bibliography.supplement.SupplementIndexPage;
import leiapp.entity.bibliography.composite.BibliographyIndexPage;
import leiapp.entity.diaphasia.DiaphasiaEditPage;
import leiapp.entity.diaphasia.DiaphasiaIndexPage;
import leiapp.entity.geography.LangGeoEditPage;
import leiapp.entity.geography.LangGeoIndexPage;
import leiapp.entity.grammcat.GrammCatEditPage;
import leiapp.entity.grammcat.GrammCatIndexPage;
import leiapp.entity.inventory.IiifInventoryIndexPage;
import leiapp.entity.molecule.classifier.MoleculeClassifierIndexPage;
import leiapp.entity.sector.SectorMappingPage;
import leiapp.user.UserEditPage;
import org.apache.wicket.Page;
import org.apache.wicket.RestartResponseAtInterceptPageException;
import org.apache.wicket.RestartResponseException;
import org.apache.wicket.RuntimeConfigurationType;
import org.apache.wicket.authorization.UnauthorizedInstantiationException;
import org.apache.wicket.authroles.authentication.AbstractAuthenticatedWebSession;
import org.apache.wicket.authroles.authentication.AuthenticatedWebApplication;
import org.apache.wicket.authroles.authorization.strategies.role.annotations.AnnotationsRoleAuthorizationStrategy;
import org.apache.wicket.csp.CSPDirective;
import org.apache.wicket.markup.html.SecurePackageResourceGuard;
import org.apache.wicket.markup.html.WebPage;
import org.apache.wicket.markup.html.pages.AccessDeniedPage;
import org.apache.wicket.settings.ExceptionSettings;

import java.time.Duration;

/**
 * A web application that does role-based authentication.
 */
public class WebApplication extends AuthenticatedWebApplication {

    /**
     * Provides a custom initialization for this app.
     */
    @Override
    protected void init() {
        super.init();
        SecurePackageResourceGuard packageResourceGuard = (SecurePackageResourceGuard) getResourceSettings()
                .getPackageResourceGuard();

        packageResourceGuard.addPattern("+*.css.map");
        packageResourceGuard.addPattern("+*.dtd");
        packageResourceGuard.addPattern("+*.pdf");
        packageResourceGuard.addPattern("+*.xsd");
        getSecuritySettings().setAuthorizationStrategy(new AnnotationsRoleAuthorizationStrategy(this));

        if (AuthenticatedWebApplication.get().getConfigurationType().equals(RuntimeConfigurationType.DEPLOYMENT)) {
            // don’t show an exception page when an unexpected exception is thrown
            getExceptionSettings().setUnexpectedExceptionDisplay(ExceptionSettings.SHOW_NO_EXCEPTION_PAGE);
        } else {
            getDebugSettings().setComponentPathAttributeName("data-wicket-path");
            getMarkupSettings().setStripWicketTags(true);
        }

        getResourceSettings().setDefaultCacheDuration(Duration.ZERO);
        getSecuritySettings().setUnauthorizedComponentInstantiationListener(component -> {
            if (WebSession.get().getUser() != null) {
                throw new UnauthorizedInstantiationException(AccessDeniedPage.class);
            } else {
                if (component instanceof Page) {
                    if (component instanceof ArticleEditPage || component instanceof AuthorEditPage
                            || component instanceof DiaphasiaEditPage
                            || component instanceof GrammCatEditPage) {
                        throw new RestartResponseException(SignInPage.class);
                    } else {
                        throw new RestartResponseAtInterceptPageException(SignInPage.class);
                    }
                } else {
                    throw new RestartResponseException(SignInPage.class);
                }
            }
        });

        getCspSettings().blocking().unsafeInline()
                .add(CSPDirective.CONNECT_SRC, "https://dev.lei.uni-mannheim.de")
                .add(CSPDirective.IMG_SRC, "'self'", "data:", "https://dev.lei.uni-mannheim.de")
                .add(CSPDirective.STYLE_SRC, "'self'")
                .add(CSPDirective.FONT_SRC, "'self'");

        mountPage("/SignInPage", SignInPage.class);
        mountPage("/article/ArticleEditPage", ArticleEditPage.class);
        mountPage("/article/ArticleIndexPage", ArticleIndexPage.class);
        mountPage("/author/AuthorIndexPage", AuthorIndexPage.class);
        mountPage("/author/AuthorEditPage", AuthorEditPage.class);
        mountPage("/author/AuthorNameEditPage", AuthorNameEditPage.class);
        mountPage("/author/EditableAuthorIndexPage", EditableAuthorIndexPage.class);
        mountPage("/bibliography/BibliographyIndexPage", BibliographyIndexPage.class);
        mountPage("/bibliography/SupplementIndexPage", SupplementIndexPage.class);
        mountPage("/bibliography", leiapp.entity.bibliography.composite.public1.PublicBibliographyIndexPage.class);
        mountPage("/bibliography2", leiapp.entity.bibliography.composite.public2.PublicBibliographyIndexPage.class);
        mountPage("/data/ImportPage", ImportPage.class);
        mountPage("/diaphasia/DiaphasiaEditPage", DiaphasiaEditPage.class);
        mountPage("/diaphasia/DiaphasiaIndexPage", DiaphasiaIndexPage.class);
        mountPage("/grammcat/GrammCatEditPage", GrammCatEditPage.class);
        mountPage("/grammcat/GrammCatIndexPage", GrammCatIndexPage.class);
        mountPage("/geography/LangGeoEditPage", LangGeoEditPage.class);
        mountPage("/geography/LangGeoIndexPage", LangGeoIndexPage.class);
        mountPage("/inventory/IiifInventoryIndexPage", IiifInventoryIndexPage.class);
        mountPage("/molecule/MoleculeClassifierIndexPage", MoleculeClassifierIndexPage.class);
        mountPage("/sector/SectorMappingPage", SectorMappingPage.class);
        mountPage("/user/UserEditPage", UserEditPage.class);
    }

    /**
     * Creates a home page class for this application.
     *
     * @return A home page class.
     */
    @Override
    public Class<? extends Page> getHomePage() {
        return HomePage.class;
    }

    /**
     * Creates a sign-in page class for this application.
     *
     * @return A sign-in page class.
     */
    @Override
    protected Class<? extends WebPage> getSignInPageClass() {
        return SignInPage.class;
    }

    /**
     * Creates a web session class for this application.
     *
     * @return A web session class.
     */
    @Override
    protected Class<? extends AbstractAuthenticatedWebSession> getWebSessionClass() {
        return WebSession.class;
    }
}
