package leiapp.ui.xmleditor;

import leiapp.entity.xml.attribute.Attribute;
import leiapp.entity.xml.attribute.AttributeService;
import leiapp.entity.xml.document.Document;
import leiapp.entity.xml.document.DocumentService;
import leiapp.entity.xml.document.DocumentProfile;
import leiapp.entity.xml.tag.Tag;
import leiapp.entity.xml.tag.TagService;
import org.apache.wicket.ajax.AjaxRequestTarget;
import org.apache.wicket.ajax.markup.html.AjaxLink;
import org.apache.wicket.markup.html.basic.Label;
import org.apache.wicket.markup.repeater.Item;
import org.apache.wicket.markup.repeater.RefreshingView;
import org.apache.wicket.markup.repeater.util.ModelIteratorAdapter;
import org.apache.wicket.model.CompoundPropertyModel;
import org.apache.wicket.model.IModel;
import org.apache.wicket.model.Model;

import java.lang.reflect.InvocationTargetException;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/**
 * A refreshing view for tags.
 */
public class TagView extends RefreshingView<Tag> {
    /**
     * Profile of XML document.
     */
    private final DocumentProfile.Profile documentProfile;

    /**
     * The parent XML editor.
     */
    private final XmlEditor xmlEditor;

    /**
     * Creates a view for tags.
     */
    public TagView(XmlEditor xmlEditor, DocumentProfile.Profile documentProfile) {
        super("tagView");
        this.xmlEditor = xmlEditor;
        this.documentProfile = documentProfile;
    }

    /**
     * Returns an iterator for item models.
     *
     * @return An iterator.
     */
    @Override
    protected Iterator<IModel<Tag>> getItemModels() {
        List<Document> documents = new DocumentService().findByProfile(documentProfile);

        if (documents.isEmpty()) {
            return Collections.emptyIterator();
        }

        Iterator<Tag> iterator = new TagService(documents.get(0)).getAll().iterator();
        return new ModelIteratorAdapter<>(iterator) {
            @Override
            protected IModel<Tag> model(Tag tag) {
                return Model.of(tag);
            }
        };
    }

    /**
     * Populates a view item.
     *
     * @param item view item
     */
    @Override
    protected void populateItem(Item<Tag> item) {
        AjaxLink<Tag> link = new Link(item.getModel());

        link.add(new Label("label", item.getModelObject().getName()));
        item.add(link);
    }

    /**
     * A link embedded in a view item.
     */
    public class Link extends AjaxLink<Tag> {
        /**
         * Creates a link.
         *
         * @param model link model
         */
        public Link(IModel<Tag> model) {
            super("link", model);
        }

        /**
         * Called when a link is clicked.
         *
         * @param target request target
         */
        @Override
        public void onClick(AjaxRequestTarget target) {
            Tag tag = getModelObject();

            if (new AttributeService(tag).getAll().isEmpty()) {
                xmlEditor.insertTag(tag, target);
            } else {
                TagFormPanel tagFormPanel = (TagFormPanel) getPage().get("tagFormPanel");
                List<Attribute> attributes = new AttributeService(tag).getAll();
                TagFormPanel.FormData formData;

                try {
                    formData = new TagFormPanel.FormData(tag, attributes);

                    tagFormPanel.setXmlEditor(xmlEditor);
                    tagFormPanel.show(target, new CompoundPropertyModel<>(formData));
                } catch (NoSuchMethodException | InvocationTargetException | InstantiationException
                        | IllegalAccessException e) {
                    e.printStackTrace();
                }
            }
        }
    }
}
