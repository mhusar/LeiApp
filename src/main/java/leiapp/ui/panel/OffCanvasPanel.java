package leiapp.ui.panel;

import org.apache.wicket.ajax.AjaxRequestTarget;
import org.apache.wicket.markup.html.WebMarkupContainer;
import org.apache.wicket.markup.html.basic.Label;
import org.apache.wicket.markup.html.panel.Panel;
import org.apache.wicket.model.CompoundPropertyModel;

/**
 * A panel for off-canvas content.
 *
 * @param <T> class type
 */
public abstract class OffCanvasPanel<T> extends Panel {
    /**
     * Body of off-canvas panel.
     */
    private final WebMarkupContainer body;

    /**
     * ID of panel.
     */
    private final String offCanvasPanelId;

    /**
     * Create an off-canvas panel.
     *
     * @param id ID of panel
     */
    protected OffCanvasPanel(String id) {
        super(id);
        setOutputMarkupId(true);

        WebMarkupContainer container = new WebMarkupContainer("offCanvasPanel");
        offCanvasPanelId = id + "-offcanvas";
        body = new WebMarkupContainer("body");
        WebMarkupContainer header = new WebMarkupContainer("header");
        Label titleLabel = new Label("title", getTitleString());

        header.add(titleLabel);
        container.setMarkupId(offCanvasPanelId);
        container.add(body);
        container.add(header);
        add(container);
    }

    /**
     * Returns the body of the panel.
     *
     * @return A markup container.
     */
    protected WebMarkupContainer getBody() {
        return body;
    }

    /**
     * Updates the content of the panel body.
     */
    protected abstract void updateContent();

    /**
     * Returns the title of the modal window.
     *
     * @return A title string.
     */
    protected abstract String getTitleString();

    /**
     * Hides a modal window.
     *
     * @param target target that produces an Ajax response
     */
    public void hide(AjaxRequestTarget target) {
        target.appendJavaScript("new bootstrap.Offcanvas('#" + offCanvasPanelId + "').hide();");
    }

    /**
     * Shows a modal window and replaces form content.
     *
     * @param target target that produces an Ajax response
     * @param model  model of the default object model
     */
    public void show(AjaxRequestTarget target, CompoundPropertyModel<T> model) {
        setDefaultModel(model);
        updateContent();
        target.add(this);
        target.appendJavaScript("new bootstrap.Offcanvas('#" + offCanvasPanelId + "').show();");
    }
}
