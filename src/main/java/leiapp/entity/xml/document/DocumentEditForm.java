package leiapp.entity.xml.document;

import leiapp.ui.xmleditor.XmlEditor;
import leiapp.ui.xmleditor.XmlEditorValidator;
import leiapp.ui.xmleditor.XmlTemplateValidator;
import org.apache.wicket.ajax.AjaxRequestTarget;
import org.apache.wicket.ajax.markup.html.AjaxLink;
import org.apache.wicket.markup.html.form.*;
import org.apache.wicket.model.IModel;
import org.apache.wicket.model.PropertyModel;

/**
 * A form for editing documents.
 */
class DocumentEditForm extends Form<Document> {
    /**
     * Creates a document edit form.
     *
     * @param model edited document model
     */
    public DocumentEditForm(IModel<Document> model) {
        super("documentEditForm", model);
    }

    /**
     * Called when a document edit form is initialized.
     */
    @Override
    protected void onInitialize() {
        super.onInitialize();

        TextField<String> openingTagTextField = new RequiredTextField<>("openingTag");
        TextField<String> closingTagTextField = new RequiredTextField<>("closingTag");
        XmlEditor templateXmlEditor = new XmlEditor("template", getString("Document.template"),
                new PropertyModel<>(getDefaultModel(), "template"), XmlEditor.Height.HEIGHT_300);

        add(openingTagTextField);
        add(closingTagTextField);
        add(templateXmlEditor.setRequired(true));
        add(new CancelButton());

        // validate XML editor
        add(new XmlEditorValidator(templateXmlEditor));
        add(new XmlTemplateValidator(templateXmlEditor));
    }

    /**
     * Called on form submit.
     */
    @Override
    protected void onSubmit() {
        DocumentService documentService = new DocumentService();
        Document document = getModelObject();

        if (documentService.isTransient(document)) {
            documentService.persist(document);
        } else {
            documentService.merge(document);
        }
    }

    /**
     * A button which cancels the editing of a document.
     */
    private static final class CancelButton extends AjaxLink<Document> {
        /**
         * Creates a cancel button.
         */
        public CancelButton() {
            super("cancelButton");
        }

        /**
         * Called on button click.
         *
         * @param target target that produces an Ajax response
         */
        @Override
        public void onClick(AjaxRequestTarget target) {
            setResponsePage(DocumentEditPage.class);
        }
    }
}
