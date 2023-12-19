package leiapp.ui.label;

import org.apache.wicket.markup.ComponentTag;
import org.apache.wicket.markup.html.basic.Label;
import org.apache.wicket.model.IModel;

import java.io.Serializable;
import java.util.Objects;

/**
 * A label class with a title attribute.
 */
public class TitleAttributeLabel extends Label {
    /**
     * A title string.
     */
    private final String titleString;

    /**
     * Creates a title label.
     *
     * @param id          an ID
     * @param titleString a title string
     */
    public TitleAttributeLabel(String id, String titleString) {
        super(id);
        this.titleString = titleString;
    }

    /**
     * Creates a title label.
     *
     * @param id          an ID
     * @param model       a model
     * @param titleString a title string
     */
    public TitleAttributeLabel(String id, IModel<?> model, String titleString) {
        super(id, model);
        this.titleString = titleString;
    }

    /**
     * Creates a title label.
     *
     * @param id          an ID
     * @param label       a label string
     * @param titleString a title string
     */
    public TitleAttributeLabel(String id, Serializable label, String titleString) {
        super(id, label);
        this.titleString = titleString;
    }

    /**
     * Called on component tag.
     *
     * @param tag component tag
     */
    @Override
    protected void onComponentTag(ComponentTag tag) {
        super.onComponentTag(tag);
        // make sure that the title attribute has an actual value
        tag.put("title", Objects.requireNonNullElse(titleString, ""));
    }
}
