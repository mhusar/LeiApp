package leiapp.entity.xml.document;

import org.apache.wicket.ajax.AjaxRequestTarget;
import org.apache.wicket.ajax.markup.html.AjaxLink;
import org.apache.wicket.markup.html.form.*;
import org.apache.wicket.model.IModel;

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
        TextArea<String> templateTextArea = new TextArea<>("template");

        add(openingTagTextField);
        add(closingTagTextField);
        add(templateTextArea.setRequired(true));
        add(new CancelButton());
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
