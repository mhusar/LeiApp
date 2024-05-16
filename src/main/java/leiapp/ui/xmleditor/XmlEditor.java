package leiapp.ui.xmleditor;

import leiapp.entity.xml.attribute.Attribute;
import leiapp.entity.xml.document.DocumentProfile;
import leiapp.entity.xml.tag.Tag;
import org.apache.wicket.ajax.AjaxRequestTarget;
import org.apache.wicket.markup.ComponentTag;
import org.apache.wicket.markup.head.IHeaderResponse;
import org.apache.wicket.markup.head.OnDomReadyHeaderItem;
import org.apache.wicket.markup.html.form.FormComponentPanel;
import org.apache.wicket.markup.html.form.TextArea;
import org.apache.wicket.model.IModel;
import org.apache.wicket.model.Model;
import org.apache.wicket.model.PropertyModel;

import java.util.Map;
import java.util.StringJoiner;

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
     * Profile of XML document.
     */
    private final DocumentProfile.Profile documentProfile;

    /**
     * The maximum height of the editor.
     */
    private final Height height;

    /**
     * A textarea.
     */
    private final TextArea<String> textArea;

    /**
     * Text of textarea.
     */
    private String text;

    /**
     * Creates an XML editor.
     *
     * @param id    ID of the editor
     * @param label label string
     * @param model model of the property
     */
    public XmlEditor(String id, String label, IModel<String> model) {
        this(id, label, model, Height.HEIGHT_75);
    }

    /**
     * Creates an XML editor.
     *
     * @param id              ID of the editor
     * @param label           label string
     * @param model           model of the property
     * @param documentProfile profile of XML document
     */
    public XmlEditor(String id, String label, IModel<String> model, DocumentProfile.Profile documentProfile) {
        this(id, label, model, documentProfile, Height.HEIGHT_75);
    }

    /**
     * Creates an XML editor.
     *
     * @param id     ID of the editor
     * @param label  label string
     * @param model  model of the property
     * @param height height of editor
     */
    public XmlEditor(String id, String label, IModel<String> model, Height height) {
        this(id, label, model, null, height);
    }

    /**
     * Creates an XML editor.
     *
     * @param id              ID of the editor
     * @param label           label string
     * @param model           model of the property
     * @param height          height of editor
     * @param documentProfile profile of XML document
     */
    public XmlEditor(String id, String label, IModel<String> model, DocumentProfile.Profile documentProfile,
                     Height height) {
        super(id, model);
        setLabel(Model.of(label));

        this.documentProfile = documentProfile;
        this.height = height;
        this.textArea = new TextArea<>("textarea", new PropertyModel<>(this, "text"));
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
     * Called on configure.
     */
    @Override
    protected void onConfigure() {
        super.onConfigure();
        textArea.setModelObject((String) getDefaultModelObject());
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
     * Converts input of panel.
     */
    @Override
    public void convertInput() {
        setConvertedInput(textArea.getConvertedInput());
    }

    /**
     * Returns the document profile of the XML editor.
     *
     * @return A document profile.
     */
    public DocumentProfile.Profile getDocumentProfile() {
        return documentProfile;
    }

    /**
     * Inserts a tag into the XML editor.
     *
     * @param tag    a tag object
     * @param target request target
     */
    public void insertTag(Tag tag, AjaxRequestTarget target) {
        String openText, closeText;

        if (tag.getSelfClosing()) {
            openText = String.format("<%s/>", tag.getName());
            closeText = "";
        } else {
            openText = String.format("<%s>", tag.getName());
            closeText = String.format("</%s>", tag.getName());
        }

        String javaScript = String.format("XmlEditor.insertTag('%s', '%s', '%s');", textArea.getMarkupId(), openText,
                closeText);

        target.appendJavaScript(javaScript);
    }

    /**
     * Inserts a tag into the XML editor.
     *
     * @param tag                a tag object
     * @param attributeValuesMap a map of attributes and their values
     * @param target             request target
     */
    public void insertTag(Tag tag, Map<Attribute, String> attributeValuesMap, AjaxRequestTarget target) {
        String openText, closeText;
        StringJoiner stringJoiner;

        if (tag.getSelfClosing()) {
            stringJoiner = new StringJoiner(" ", String.format("<%s ", tag.getName()), "/>");
            closeText = "";
        } else {
            stringJoiner = new StringJoiner(" ", String.format("<%s ", tag.getName()), ">");
            closeText = String.format("</%s>", tag.getName());
        }

        for (Attribute attribute : attributeValuesMap.keySet()) {
            stringJoiner.add(String.format("%s=\"%s\"", attribute.getName(), attributeValuesMap.get(attribute)));
        }

        openText = stringJoiner.toString();
        String javaScript = String.format("XmlEditor.insertTag('%s', '%s', '%s');", textArea.getMarkupId(), openText,
                closeText);

        target.appendJavaScript(javaScript);
    }
}
