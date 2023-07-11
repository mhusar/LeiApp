package leiapp.ui.label;

import org.apache.wicket.markup.ComponentTag;
import org.apache.wicket.markup.html.basic.MultiLineLabel;
import org.apache.wicket.model.IModel;

import java.io.Serializable;

/**
 * A multi-line label class with a title attribute.
 */
public class MultiLineTitleAttributeLabel extends MultiLineLabel {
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
    public MultiLineTitleAttributeLabel(String id, String titleString) {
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
    public MultiLineTitleAttributeLabel(String id, IModel<?> model, String titleString) {
        super(id, model);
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
        tag.put("title", titleString);
    }
}
