package leiapp.ui.page;

import org.apache.wicket.authroles.authentication.AuthenticatedWebApplication;
import org.apache.wicket.markup.head.*;
import org.apache.wicket.markup.html.WebPage;
import org.apache.wicket.model.IModel;
import org.apache.wicket.request.http.WebResponse;
import org.apache.wicket.request.resource.CssResourceReference;
import org.apache.wicket.request.resource.JavaScriptResourceReference;
import org.apache.wicket.request.resource.PackageResourceReference;

/**
 * An empty base page without any panel.
 */
public class EmptyBasePage extends WebPage {
    /**
     * Creates a base page.
     */
    protected EmptyBasePage() {
        super();
    }

    /**
     * Creates a base page with a default model.
     *
     * @param model a model
     */
    protected EmptyBasePage(IModel<?> model) {
        super(model);
    }

    /**
     * Configures the response of a page.
     *
     * @param response response object
     */
    @Override
    protected void configureResponse(WebResponse response) {
        String contentType = AuthenticatedWebApplication.get().getInitParameter("wicket.contentType");

        if (contentType != null) {
            response.setContentType(contentType);
        }
    }

    /**
     * Renders header items to the web response.
     *
     * @param response the response object
     */
    public void renderHead(IHeaderResponse response) {
        PackageResourceReference globalStyle = new CssResourceReference(EmptyBasePage.class,
                "styles/global.css");
        PackageResourceReference globalScript = new JavaScriptResourceReference(EmptyBasePage.class,
                "scripts/global.js");

        HeaderItem bootstrapStyleItem = CssUrlReferenceHeaderItem
                .forUrl("/webjars/bootstrap/5.1.3/css/bootstrap.min.css");
        HeaderItem bootStrapIconItem = CssUrlReferenceHeaderItem
                .forUrl("/webjars/bootstrap-icons/1.8.1/font/bootstrap-icons.css");
        CssHeaderItem globalStyleItem = CssHeaderItem.forReference(globalStyle);
        HeaderItem bootstrapScriptItem = JavaScriptUrlReferenceHeaderItem
                .forUrl("/webjars/bootstrap/5.1.3/js/bootstrap.bundle.js");
        JavaScriptHeaderItem globalScriptItem = JavaScriptHeaderItem.forReference(globalScript);

        response.render(bootstrapStyleItem);
        response.render(bootStrapIconItem);
        response.render(globalStyleItem);
        response.render(bootstrapScriptItem);
        response.render(globalScriptItem);
    }
}
