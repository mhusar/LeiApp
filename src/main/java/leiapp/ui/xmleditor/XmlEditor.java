package leiapp.ui.xmleditor;

import leiapp.entity.xml.document.DocumentProfile;
import leiapp.entity.xml.tag.Tag;
import org.apache.wicket.ajax.AjaxRequestTarget;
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
        HEIGHT_75, HEIGHT_150, HEIGHT_225, HEIGHT_300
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
     * @param id    ID of the editor
     * @param model model of the property
     */
    public XmlEditor(String id, IModel<String> model) {
        this(id, model, Height.HEIGHT_75);
    }

    /**
     * Creates an XML editor.
     *
     * @param id           ID of the editor
     * @param model        model of the property
     * @param documentType type of XML document
     */
    public XmlEditor(String id, IModel<String> model, DocumentProfile.Profile documentType) {
        this(id, model, documentType, Height.HEIGHT_75);
    }

    /**
     * Creates an XML editor.
     *
     * @param id     ID of the editor
     * @param model  model of the property
     * @param height height of editor
     */
    public XmlEditor(String id, IModel<String> model, Height height) {
        this(id, model, null, height);
    }

    /**
     * Creates an XML editor.
     *
     * @param id              ID of the editor
     * @param model           model of the property
     * @param height          height of editor
     * @param documentProfile profile of XML document
     */
    public XmlEditor(String id, IModel<String> model, DocumentProfile.Profile documentProfile, Height height) {
        super(id, model);

        this.height = height;
        this.textArea = new TextArea<>("textarea", model);
        TagView tagView = new TagView(this, documentProfile);

        add(textArea.setOutputMarkupId(true));
        add(tagView);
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
            case HEIGHT_75:
                tag.put("class", "cm-height-75");
                break;
            case HEIGHT_150:
                tag.put("class", "cm-height-150");
                break;
            case HEIGHT_225:
                tag.put("class", "cm-height-225");
                break;
            case HEIGHT_300:
                tag.put("class", "cm-height-300");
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

    /**
     * Inserts a tag into the XML editor.
     *
     * @param tag    a tag object
     * @param target request target
     */
    public void insertTag(Tag tag, AjaxRequestTarget target) {
        String openText = String.format("<%s>", tag.getName());
        String closeText = String.format("</%s>", tag.getName());
        String javaScript = String.format("XmlEditor.insertTag('%s', '%s', '%s');", textArea.getMarkupId(), openText,
                closeText);

        target.appendJavaScript(javaScript);
    }
}
