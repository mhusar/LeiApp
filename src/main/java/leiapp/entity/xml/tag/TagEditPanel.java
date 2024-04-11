package leiapp.entity.xml.tag;

import leiapp.entity.xml.attribute.AttributeEditPage;
import leiapp.entity.xml.document.Document;
import leiapp.entity.xml.document.DocumentEditPage;
import org.apache.wicket.markup.html.link.Link;
import org.apache.wicket.markup.html.panel.Panel;
import org.apache.wicket.model.IModel;

/**
 * A panel containing a tag edit form.
 */
class TagEditPanel extends Panel {
    /**
     *  Model of edited tag.
     */
    private final IModel<Tag> model;

    /**
     * Creates a tag edit panel.
     *
     * @param model model of edited tag
     */
    public TagEditPanel(IModel<Tag> model, IModel<Document> documentModel) {
        super("tagEditPanel");
        this.model = model;

        add(new TagEditForm(model, documentModel));
        add(new AttributesButton());
        add(new BackButton());
        setOutputMarkupId(true);
    }

    /**
     * A button which opens a tag edit page.
     */
    private class AttributesButton extends Link<Void> {
        /**
         * Creates a button.
         */
        public AttributesButton() {
            super("attributesButton");
        }

        /**
         * Called on button click.
         */
        @Override
        public void onClick() {
            setResponsePage(new AttributeEditPage(model));
        }
    }

    /**
     * A button which opens a document edit page.
     */
    private static class BackButton extends Link<Void> {
        /**
         * Creates a button.
         */
        public BackButton() {
            super("backButton");
        }

        /**
         * Called on button click.
         */
        @Override
        public void onClick() {
            setResponsePage(new DocumentEditPage());
        }
    }
}
