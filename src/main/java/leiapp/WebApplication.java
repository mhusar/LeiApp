package leiapp;

import leiapp.auth.SignInPage;
import leiapp.auth.WebSession;
import leiapp.data._import.ImportPage;
import leiapp.entity.article.ArticlePlaceholderEditPage;
import leiapp.entity.article.ArticlePlaceholderIndexPage;
import leiapp.entity.author.AuthorEditPage;
import leiapp.entity.author.AuthorIndexPage;
import leiapp.entity.author.AuthorNameEditPage;
import leiapp.entity.author.EditableAuthorIndexPage;
import leiapp.entity.big.BigDataIndexPage;
import leiapp.entity.diaphasia.DiaphasiaEditPage;
import leiapp.entity.diaphasia.DiaphasiaIndexPage;
import leiapp.entity.geography.LangGeoEditPage;
import leiapp.entity.geography.LangGeoIndexPage;
import leiapp.entity.grammcat.GrammCatEditPage;
import leiapp.entity.grammcat.GrammCatIndexPage;
import leiapp.entity.moleculeplaceholder.classifier.MoleculeClassifierIndexPage;
import leiapp.ui.panel.TabbedPanel;
import leiapp.user.UserEditPage;
import org.apache.wicket.Page;
import org.apache.wicket.RestartResponseAtInterceptPageException;
import org.apache.wicket.RuntimeConfigurationType;
import org.apache.wicket.authorization.UnauthorizedInstantiationException;
import org.apache.wicket.authroles.authentication.AbstractAuthenticatedWebSession;
import org.apache.wicket.authroles.authentication.AuthenticatedWebApplication;
import org.apache.wicket.authroles.authorization.strategies.role.annotations.AnnotationsRoleAuthorizationStrategy;
import org.apache.wicket.csp.CSPDirective;
import org.apache.wicket.extensions.markup.html.tabs.ITab;
import org.apache.wicket.markup.html.SecurePackageResourceGuard;
import org.apache.wicket.markup.html.WebPage;
import org.apache.wicket.markup.html.pages.AccessDeniedPage;
import org.apache.wicket.markup.html.panel.Panel;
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
        packageResourceGuard.addPattern("+*.xsd");
        getSecuritySettings().setAuthorizationStrategy(new AnnotationsRoleAuthorizationStrategy(this));

        if (AuthenticatedWebApplication.get().getConfigurationType().equals(RuntimeConfigurationType.DEPLOYMENT)) {
            // don’t show an exception page when an unexpected exception is thrown
            getExceptionSettings().setUnexpectedExceptionDisplay(ExceptionSettings.SHOW_NO_EXCEPTION_PAGE);
        } else {
            getDebugSettings().setComponentPathAttributeName("data-wicket-path");
        }

        getResourceSettings().setDefaultCacheDuration(Duration.ZERO);
        getSecuritySettings().setUnauthorizedComponentInstantiationListener(
                component -> {
                    if (component instanceof Page) {
                        if (WebSession.get().getUser() != null) {
                            throw new UnauthorizedInstantiationException(AccessDeniedPage.class);
                        } else {
                            if (component instanceof ArticlePlaceholderEditPage || component instanceof AuthorEditPage
                                    || component instanceof DiaphasiaEditPage
                                    || component instanceof GrammCatEditPage) {
                                component.setResponsePage(SignInPage.class);
                            } else {
                                throw new RestartResponseAtInterceptPageException(SignInPage.class);
                            }
                        }
                    } else if (component instanceof Panel) {
                        if (WebSession.get().getUser() != null) {
                            throw new UnauthorizedInstantiationException(AccessDeniedPage.class);
                        } else {
                            if (component instanceof ITab || component instanceof TabbedPanel) {
                                component.setResponsePage(SignInPage.class);
                            }
                        }
                    }
                });

        getCspSettings().blocking().unsafeInline().add(CSPDirective.IMG_SRC, "'self'", "data:")
                .add(CSPDirective.STYLE_SRC, "'self'");

        mountPage("/SignInPage", SignInPage.class);
        mountPage("/article/ArticlePlaceholderEditPage", ArticlePlaceholderEditPage.class);
        mountPage("/article/ArticlePlaceholderIndexPage", ArticlePlaceholderIndexPage.class);
        mountPage("/author/AuthorIndexPage", AuthorIndexPage.class);
        mountPage("/author/AuthorEditPage", AuthorEditPage.class);
        mountPage("/author/AuthorNameEditPage", AuthorNameEditPage.class);
        mountPage("/author/EditableAuthorIndexPage", EditableAuthorIndexPage.class);
        mountPage("/big/BigDataIndexPage", BigDataIndexPage.class);
        mountPage("/diaphasia/DiaphasiaEditPage", DiaphasiaEditPage.class);
        mountPage("/diaphasia/DiaphasiaIndexPage", DiaphasiaIndexPage.class);
        mountPage("/grammcat/GrammCatEditPage", GrammCatEditPage.class);
        mountPage("/grammcat/GrammCatIndexPage", GrammCatIndexPage.class);
        mountPage("/data/ImportPage", ImportPage.class);
        mountPage("/geography/LangGeoEditPage", LangGeoEditPage.class);
        mountPage("/geography/LangGeoIndexPage", LangGeoIndexPage.class);
        mountPage("/molecule/MoleculeClassifierIndexPage", MoleculeClassifierIndexPage.class);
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
