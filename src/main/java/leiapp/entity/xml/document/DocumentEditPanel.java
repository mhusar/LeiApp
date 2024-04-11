package leiapp.entity.xml.document;

import leiapp.entity.xml.tag.TagEditPage;
import org.apache.wicket.markup.html.link.Link;
import org.apache.wicket.markup.html.panel.Panel;
import org.apache.wicket.model.IModel;

/**
 * A panel containing a document edit form.
 */
class DocumentEditPanel extends Panel {
    /**
     *  Model of edited document.
     */
    private final IModel<Document> model;

    /**
     * Creates a document edit panel.
     *
     * @param model model of edited document
     */
    public DocumentEditPanel(IModel<Document> model) {
        super("documentEditPanel");
        this.model = model;

        add(new DocumentEditForm(model));
        add(new TagsButton());
        setOutputMarkupId(true);
    }

    /**
     * A button which opens a tag edit page.
     */
    private class TagsButton extends Link<Void> {
        /**
         * Creates a button.
         */
        public TagsButton() {
            super("tagsButton");
        }

        /**
         * Called on button click.
         */
        @Override
        public void onClick() {
            setResponsePage(new TagEditPage(model));
        }
    }
}
