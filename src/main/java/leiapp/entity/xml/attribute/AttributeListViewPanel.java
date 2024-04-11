package leiapp.entity.xml.attribute;

import leiapp.auth.UserRoles;
import leiapp.auth.WebSession;
import leiapp.entity.xml.tag.Tag;
import leiapp.ui.panel.FeedbackPanel;
import leiapp.ui.repeater.ListView;
import org.apache.wicket.Component;
import org.apache.wicket.MarkupContainer;
import org.apache.wicket.ajax.AjaxRequestTarget;
import org.apache.wicket.ajax.markup.html.AjaxLink;
import org.apache.wicket.authroles.authorization.strategies.role.annotations.AuthorizeAction;
import org.apache.wicket.markup.html.panel.Panel;
import org.apache.wicket.markup.repeater.util.ModelIteratorAdapter;
import org.apache.wicket.model.CompoundPropertyModel;
import org.apache.wicket.model.IModel;
import org.apache.wicket.model.Model;

import java.util.Iterator;

/**
 * A list view panel for XML attributes.
 */
@AuthorizeAction(action = "RENDER", roles = {UserRoles.ADMIN})
public class AttributeListViewPanel extends Panel {
    /**
     * Creates a list view panel for attributes.
     *
     * @param model model of active attribute
     */
    public AttributeListViewPanel(IModel<Attribute> model, IModel<Tag> tagModel) {
        super("attributeListViewPanel");

        add(new AttributeListView(model, tagModel));
        setOutputMarkupId(true);
    }

    /**
     * A list view for attributes.
     */
    public static class AttributeListView extends ListView<Attribute> {
        /**
         * Parent tag of attributes.
         */
        private final IModel<Tag> tagModel;

        /**
         * Creates an attribute list view.
         *
         * @param model model of active attribute
         */
        public AttributeListView(IModel<Attribute> model, IModel<Tag> tagModel) {
            super("attributeListView", model);
            this.tagModel = tagModel;
        }

        /**
         * Returns an iterator for item models.
         *
         * @return An iterator.
         */
        @Override
        protected Iterator<IModel<Attribute>> getItemModels() {
            Iterator<Attribute> iterator = new AttributeService(tagModel.getObject()).getAll().iterator();
            return new ModelIteratorAdapter<>(iterator) {
                @Override
                protected IModel<Attribute> model(Attribute attribute) {
                    return Model.of(attribute);
                }
            };
        }

        /**
         * {@inheritDoc}
         */
        @Override
        protected boolean isEnabled(IModel<Attribute> model) {
            return Boolean.TRUE;
        }

        /**
         * {@inheritDoc}
         */
        @Override
        protected String newLabelString(IModel<Attribute> model) {
            return model.getObject().getName();
        }

        /**
         * {@inheritDoc}
         */
        @Override
        protected void onClick(AjaxRequestTarget target, IModel<Attribute> model) {
            AttributeEditPage attributeEditPage = findParent(AttributeEditPage.class);
            AttributeEditPanel attributeEditPanel = (AttributeEditPanel) attributeEditPage.get("attributeEditPanel");
            MarkupContainer feedbackPanel = (FeedbackPanel) attributeEditPage.get("feedbackPanel");
            Component newAttributeEditForm = new AttributeEditForm(new CompoundPropertyModel<>(model), tagModel);

            target.addChildren(this, AjaxLink.class);
            target.add(attributeEditPanel.addOrReplace(newAttributeEditForm));
            target.focusComponent(newAttributeEditForm.get("name"));
            WebSession.get().clearFeedbackMessages();
            target.add(feedbackPanel);
        }
    }
}
