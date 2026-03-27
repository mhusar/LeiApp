package leiapp.ui.page;

import leiapp.WebApplication;
import org.apache.wicket.Component;
import org.apache.wicket.ajax.AjaxEventBehavior;
import org.apache.wicket.ajax.AjaxRequestTarget;
import org.apache.wicket.ajax.WicketAjaxJQueryResourceReference;
import org.apache.wicket.ajax.attributes.AjaxCallListener;
import org.apache.wicket.ajax.attributes.AjaxRequestAttributes;
import org.apache.wicket.ajax.attributes.IAjaxCallListener;
import org.apache.wicket.authroles.authentication.AuthenticatedWebApplication;
import org.apache.wicket.markup.head.*;
import org.apache.wicket.markup.html.WebPage;
import org.apache.wicket.model.IModel;
import org.apache.wicket.request.Request;
import org.apache.wicket.request.cycle.RequestCycle;
import org.apache.wicket.request.http.WebResponse;
import org.apache.wicket.request.resource.CssResourceReference;
import org.apache.wicket.request.resource.JavaScriptResourceReference;
import org.apache.wicket.request.resource.PackageResourceReference;
import org.apache.wicket.util.string.StringValue;

import javax.servlet.ServletContext;

/**
 * An empty base page without any panel.
 */
public class EmptyBasePage extends WebPage {
    /**
     * Control pressed state.
     */
    private boolean controlPressed = false;

    /**
     * Shift pressed state.
     */
    private boolean shiftPressed = false;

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
     * Called when the page is initialized.
     */
    @Override
    protected void onInitialize() {
        super.onInitialize();
        add(new OnKeydownBehavior());
        add(new OnKeyupBehavior());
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

        ServletContext servletContext = WebApplication.get().getServletContext();
        String contextPath = servletContext.getContextPath();
        String webjarsBasePath = contextPath.equals("/") ? "/webjars" : contextPath + "/webjars";

        HeaderItem bootstrapStyleItem = CssUrlReferenceHeaderItem
                .forUrl(webjarsBasePath + "/bootstrap/5.3.8/css/bootstrap.min.css");
        HeaderItem bootStrapIconItem = CssUrlReferenceHeaderItem
                .forUrl(webjarsBasePath + "/bootstrap-icons/1.13.1/font/bootstrap-icons.css");
        CssHeaderItem globalStyleItem = CssHeaderItem.forReference(globalStyle);
        HeaderItem bootstrapScriptItem = JavaScriptUrlReferenceHeaderItem
                .forUrl(webjarsBasePath + "/bootstrap/5.3.8/js/bootstrap.bundle.js");
        JavaScriptHeaderItem globalScriptItem = JavaScriptHeaderItem.forReference(globalScript);
        HeaderItem codeMirrorStyleItem = CssUrlReferenceHeaderItem
                .forUrl(webjarsBasePath + "/codemirror/5.65.20/lib/codemirror.css");
        JavaScriptHeaderItem codeMirrorScriptItem = JavaScriptHeaderItem
                .forUrl(webjarsBasePath + "/codemirror/5.65.20/lib/codemirror.js");
        JavaScriptHeaderItem codeMirrorXmlModelScriptItem = JavaScriptHeaderItem
                .forUrl(webjarsBasePath + "/codemirror/5.65.20/mode/xml/xml.js");
        HeaderItem tifyStyleItem = CssUrlReferenceHeaderItem
                .forUrl(webjarsBasePath + "/tify/0.28.1/dist/tify.css");
        JavaScriptHeaderItem tifyScriptItem = JavaScriptHeaderItem
                .forUrl(webjarsBasePath + "/tify/0.28.1/dist/tify.js");

        // to enforce the order of script items, add a jQuery header item
        JavaScriptHeaderItem jQueryHeaderItem = JavaScriptHeaderItem
                .forReference(WicketAjaxJQueryResourceReference.get());

        response.render(bootstrapStyleItem);
        response.render(bootStrapIconItem);
        response.render(codeMirrorStyleItem);
        response.render(codeMirrorScriptItem);
        response.render(codeMirrorXmlModelScriptItem);
        response.render(tifyStyleItem);
        response.render(tifyScriptItem);
        response.render(globalStyleItem);
        response.render(bootstrapScriptItem);
        response.render(jQueryHeaderItem);
        response.render(globalScriptItem);
    }

    /**
     * Returns the control pressed state.
     *
     * @return True or false.
     */
    public boolean isControlPressed() {
        return controlPressed;
    }

    /**
     * Returns the shift pressed state.
     *
     * @return True or false.
     */
    public boolean isShiftPressed() {
        return shiftPressed;
    }

    /**
     * A behavior for keydown events.
     */
    private class OnKeydownBehavior extends AjaxEventBehavior {
        /**
         * Creates a behavior.
         */
        public OnKeydownBehavior() {
            super("keydown");
        }

        /**
         * Called on event.
         *
         * @param target target that produces an Ajax response
         */
        @Override
        protected void onEvent(AjaxRequestTarget target) {
            Request request = RequestCycle.get().getRequest();
            StringValue keyCodeValue = request.getRequestParameters().getParameterValue("keyCode");

            if (keyCodeValue == null) {
                return;
            }

            if (keyCodeValue.toString().equals("16")) {
                shiftPressed = true;
            }

            if (keyCodeValue.toString().equals("17")) {
                controlPressed = true;
            }
        }

        /**
         * Updates request attributes.
         *
         * @param attributes request attributes
         */
        @Override
        protected void updateAjaxAttributes(AjaxRequestAttributes attributes) {
            super.updateAjaxAttributes(attributes);

            IAjaxCallListener listener = new AjaxCallListener() {
                @Override
                public CharSequence getPrecondition(Component component) {
                    return "let keyCode = Wicket.Event.keyCode(attrs.event); "
                            + "if (keyCode == 16 || keyCode == 17) { return true; } else { return false; }";
                }
            };

            attributes.getAjaxCallListeners().add(listener);
            attributes.getDynamicExtraParameters().add("let keyCode = Wicket.Event.keyCode(attrs.event); "
                    + "return {keyCode: keyCode};");
        }
    }

    /**
     * A behavior for keyup events.
     */
    private class OnKeyupBehavior extends AjaxEventBehavior {
        /**
         * Creates a behavior.
         */
        public OnKeyupBehavior() {
            super("keyup");
        }

        /**
         * Called on event.
         *
         * @param target target that produces an Ajax response
         */
        @Override
        protected void onEvent(AjaxRequestTarget target) {
            Request request = RequestCycle.get().getRequest();
            StringValue keyCodeValue = request.getRequestParameters().getParameterValue("keyCode");

            if (keyCodeValue == null) {
                return;
            }

            if (keyCodeValue.toString().equals("16")) {
                shiftPressed = false;
            }

            if (keyCodeValue.toString().equals("17")) {
                controlPressed = false;
            }
        }

        /**
         * Updates request attributes.
         *
         * @param attributes request attributes
         */
        @Override
        protected void updateAjaxAttributes(AjaxRequestAttributes attributes) {
            super.updateAjaxAttributes(attributes);

            IAjaxCallListener listener = new AjaxCallListener() {
                @Override
                public CharSequence getPrecondition(Component component) {
                    return "let keyCode = Wicket.Event.keyCode(attrs.event); "
                            + "if (keyCode == 16 || keyCode == 17) { return true; } else { return false; }";
                }
            };

            attributes.getAjaxCallListeners().add(listener);
            attributes.getDynamicExtraParameters().add("let keyCode = Wicket.Event.keyCode(attrs.event); "
                    + "return {keyCode: keyCode};");
        }
    }
}
