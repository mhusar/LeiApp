package leiapp.ui.xmleditor;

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
     * A textarea.
     */
    private final TextArea<String> textArea;

    /**
     * Creates an XML editor.
     *
     * @param id ID of the editor
     * @param model model of the property
     */
    public XmlEditor(String id, IModel<String> model) {
        super(id, model);

        textArea = new TextArea<>("textarea", model);

        textArea.setOutputMarkupId(true);
        add(textArea);
    }

    /**
     * Renders header items to the web response.
     *
     * @param response the response object
     */
    public void renderHead(IHeaderResponse response) {
        String javaScript = String.format("initXmlEditor('%s');", textArea.getMarkupId());
        OnDomReadyHeaderItem codeMirrorHeaderItem = new OnDomReadyHeaderItem(javaScript);

        response.render(codeMirrorHeaderItem);
    }
}
