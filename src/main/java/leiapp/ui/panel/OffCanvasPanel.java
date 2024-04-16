package leiapp.ui.panel;

import org.apache.wicket.ajax.AjaxRequestTarget;
import org.apache.wicket.markup.ComponentTag;
import org.apache.wicket.markup.html.WebMarkupContainer;
import org.apache.wicket.markup.html.basic.Label;
import org.apache.wicket.markup.html.panel.Panel;
import org.apache.wicket.model.CompoundPropertyModel;
import org.apache.wicket.model.Model;

import java.util.StringJoiner;

/**
 * A panel for off-canvas content.
 *
 * @param <T> class type
 */
public abstract class OffCanvasPanel<T> extends Panel {
    /**
     * Dimension (width or height) of the panel.
     */
    public enum Dimension {
        AUTO, H_100, H_25, H_50, H_75, W_100, W_25, W_50, W_75
    }

    /**
     * Orientations of the panel.
     */
    public enum Orientation {
        BOTTOM, END, START, TOP
    }

    public enum Size {
        NONE, SM, MD, LG, XL, XXL
    }

    /**
     * A title label.
     */
    private final Label titleLabel;

    /**
     * Body of off-canvas panel.
     */
    private final WebMarkupContainer body;

    /**
     * Container of the off-canvas panel.
     */
    private final WebMarkupContainer container;

    /**
     * Header of the off-canvas panel.
     */
    private final WebMarkupContainer header;

    /**
     * ID of panel.
     */
    protected final String offCanvasPanelId;

    /**
     * Creates an off-canvas panel.
     *
     * @param id ID of panel
     */
    protected OffCanvasPanel(String id) {
        this(id, Dimension.AUTO, Orientation.END, Size.NONE);
    }

    /**
     * Creates an off-canvas panel.
     *
     * @param id          ID of panel
     * @param orientation orientation of the panel
     */
    protected OffCanvasPanel(String id, Dimension dimension, Orientation orientation, Size size) {
        super(id);
        setOutputMarkupId(true);

        container = new Container(orientation, dimension);
        offCanvasPanelId = id + "-offcanvas";
        body = new WebMarkupContainer("body") {
            @Override
            protected void onComponentTag(ComponentTag tag) {
                super.onComponentTag(tag);
                setTagSize(tag, size);
            }
        };
        header = new WebMarkupContainer("header") {
            @Override
            protected void onComponentTag(ComponentTag tag) {
                super.onComponentTag(tag);
                setTagSize(tag, size);
            }
        };
        titleLabel = new Label("title", "");

        header.add(titleLabel);
        container.setMarkupId(offCanvasPanelId);
        container.add(body);
        container.add(header);
        add(container);
    }

    /**
     * Called on initialize.
     */
    @Override
    protected void onInitialize() {
        super.onInitialize();
        titleLabel.setDefaultModel(Model.of(getTitleString()));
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
     * Returns the container of the panel.
     *
     * @return A markup container.
     */
    protected WebMarkupContainer getContainer() {
        return container;
    }

    /**
     * Returns the header of the panel.
     *
     * @return A markup container.
     */
    protected WebMarkupContainer getHeader() {
        return header;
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
        target.add(this); // this is needed!
        target.appendJavaScript("new bootstrap.Offcanvas('#" + offCanvasPanelId + "').hide();");
    }

    /**
     * Shows a modal window.
     *
     * @param target target that produces an Ajax response
     */
    public void show(AjaxRequestTarget target) {
        target.add(this); // this is needed!
        target.appendJavaScript("new bootstrap.Offcanvas('#" + offCanvasPanelId + "').show();");
    }

    /**
     * Shows a modal window and replaces content.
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

    /**
     * Sets the size of a tag.
     *
     * @param tag  a component tag.
     * @param size size parameter
     */
    void setTagSize(ComponentTag tag, Size size) {
        switch (size) {
            case NONE:
                break;
            case SM:
                tag.append("class", "offcanvas-w-sm", " ");
                break;
            case MD:
                tag.append("class", "offcanvas-w-md", " ");
                break;
            case LG:
                tag.append("class", "offcanvas-w-lg", " ");
                break;
            case XL:
                tag.append("class", "offcanvas-w-xl", " ");
                break;
            case XXL:
                tag.append("class", "offcanvas-w-xxl", " ");
                break;
        }
    }

    /**
     * Inner container of the panel.
     */
    private static class Container extends WebMarkupContainer {
        /**
         * Orientation of the panel.
         */
        private final Orientation orientation;

        /**
         * Dimension pf the panel.
         */
        private final Dimension dimension;

        /**
         * Creates a container.
         *
         * @param orientation orientation of the panel
         * @param dimension   dimension of the panel
         */
        public Container(Orientation orientation, Dimension dimension) {
            super("offCanvasPanel");
            this.orientation = orientation;
            this.dimension = dimension;
        }

        /**
         * Called on component tag.
         *
         * @param tag the tag
         */
        @Override
        protected void onComponentTag(ComponentTag tag) {
            super.onComponentTag(tag);
            StringJoiner joiner = new StringJoiner(" ");

            switch (orientation) {
                case BOTTOM:
                    joiner.add("offcanvas-bottom");
                    break;
                case END:
                    joiner.add("offcanvas-end");
                    break;
                case START:
                    joiner.add("offcanvas-start");
                    break;
                case TOP:
                    joiner.add("offcanvas-top");
                    break;
            }

            switch (dimension) {
                case AUTO:
                    break;
                case H_25:
                    joiner.add("h-25");
                    break;
                case H_50:
                    joiner.add("h-50");
                    break;
                case H_75:
                    joiner.add("h-75");
                    break;
                case H_100:
                    joiner.add("h-100");
                    break;
                case W_25:
                    joiner.add("w-25");
                    break;
                case W_50:
                    joiner.add("w-50");
                    break;
                case W_75:
                    joiner.add("w-75");
                    break;
                case W_100:
                    joiner.add("w-100");
                    break;
            }

            tag.append("class", joiner.toString(), " ");
        }
    }
}
