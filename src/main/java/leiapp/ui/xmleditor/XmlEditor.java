package leiapp.ui.xmleditor;

import org.apache.wicket.markup.ComponentTag;
import org.apache.wicket.markup.head.IHeaderResponse;
import org.apache.wicket.markup.head.OnDomReadyHeaderItem;
import org.apache.wicket.markup.html.form.FormComponentPanel;
import org.apache.wicket.markup.html.form.TextArea;
import org.apache.wicket.model.IModel;

/**
 * A textarea enhanced with CodeMirror.
 */
public class XmlEditor extends FormComponentPanel<String> {
    /**
     * Possible default heights.
     */
    public enum Height {
        HEIGHT_2, HEIGHT_4, HEIGHT_6, HEIGHT_8, HEIGHT_10
    }

    /**
     * A textarea.
     */
    private final TextArea<String> textArea;

    /**
     * The maximum height of the editor.
     */
    private final Height height;

    /**
     * Creates an XML editor.
     *
     * @param id ID of the editor
     * @param model model of the property
     */
    public XmlEditor(String id, IModel<String> model) {
        super(id, model);

        height = Height.HEIGHT_2;
        textArea = new TextArea<>("textarea", model);

        textArea.setOutputMarkupId(true);
        add(textArea);
    }

    /**
     * Creates an XML editor.
     *
     * @param id ID of the editor
     * @param model model of the property
     */
    public XmlEditor(String id, IModel<String> model, Height height) {
        super(id, model);

        this.height = height;
        textArea = new TextArea<>("textarea", model);

        textArea.setOutputMarkupId(true);
        add(textArea);
    }

    /**
     * Called on component tag.
     *
     * @param tag a component tag
     */
    @Override
    protected void onComponentTag(ComponentTag tag) {
        super.onComponentTag(tag);

        switch (height) {
            case HEIGHT_2:
                tag.put("class", "cm-height-2");
                break;
            case HEIGHT_4:
                tag.put("class", "cm-height-4");
                break;
            case HEIGHT_6:
                tag.put("class", "cm-height-6");
                break;
            case HEIGHT_8:
                tag.put("class", "cm-height-8");
                break;
            case HEIGHT_10:
                tag.put("class", "cm-height-10");
                break;
        }
    }

    /**
     * Renders header items to the web response.
     *
     * @param response the response object
     */
    @Override
    public void renderHead(IHeaderResponse response) {
        String javaScript = String.format("initXmlEditor('%s');", textArea.getMarkupId());
        OnDomReadyHeaderItem codeMirrorHeaderItem = new OnDomReadyHeaderItem(javaScript);

        response.render(codeMirrorHeaderItem);
    }
}
