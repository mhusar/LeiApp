package leiapp.entity.xml.attribute;

import leiapp.entity.xml.tag.Tag;
import leiapp.entity.xml.tag.TagEditPage;
import org.apache.wicket.markup.html.link.Link;
import org.apache.wicket.markup.html.panel.Panel;
import org.apache.wicket.model.IModel;
import org.apache.wicket.model.Model;

/**
 * A panel containing an attribute edit form.
 */
class AttributeEditPanel extends Panel {
    /**
     * Model of the parent tag.
     */
    private final IModel<Tag> tagModel;

    /**
     * Creates an attribute edit panel.
     *
     * @param model model of edited attribute
     */
    public AttributeEditPanel(IModel<Attribute> model, IModel<Tag> tagModel) {
        super("attributeEditPanel");
        this.tagModel = tagModel;

        add(new AttributeEditForm(model, tagModel));
        add(new BackButton());
        setOutputMarkupId(true);
    }

    /**
     * A button which opens a document edit page.
     */
    private class BackButton extends Link<Void> {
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
            setResponsePage(new TagEditPage(Model.of(tagModel.getObject().getDocument())));
        }
    }
}
