package leiapp.entity.xml.tag;

import leiapp.auth.UserRoles;
import leiapp.auth.WebSession;
import leiapp.entity.xml.document.Document;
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
 * A list view panel for XML tags.
 */
@AuthorizeAction(action = "RENDER", roles = {UserRoles.ADMIN})
public class TagListViewPanel extends Panel {
    /**
     * Creates a list view panel for tags.
     *
     * @param model model of active tag
     */
    public TagListViewPanel(IModel<Tag> model, IModel<Document> documentModel) {
        super("tagListViewPanel");

        add(new TagListView(model, documentModel));
        setOutputMarkupId(true);
    }

    /**
     * A list view for tags.
     */
    public static class TagListView extends ListView<Tag> {
        /**
         * Parent document of tags.
         */
        private final IModel<Document> documentModel;

        /**
         * Creates a tag list view.
         *
         * @param model model of active tag
         */
        public TagListView(IModel<Tag> model, IModel<Document> documentModel) {
            super("tagListView", model);
            this.documentModel = documentModel;
        }

        /**
         * Returns an iterator for item models.
         *
         * @return An iterator.
         */
        @Override
        protected Iterator<IModel<Tag>> getItemModels() {
            Iterator<Tag> iterator = new TagService(documentModel.getObject()).getAll().iterator();
            return new ModelIteratorAdapter<>(iterator) {
                @Override
                protected IModel<Tag> model(Tag tag) {
                    return Model.of(tag);
                }
            };
        }

        /**
         * {@inheritDoc}
         */
        @Override
        protected boolean isEnabled(IModel<Tag> model) {
            return Boolean.TRUE;
        }

        /**
         * {@inheritDoc}
         */
        @Override
        protected String newLabelString(IModel<Tag> model) {
            return model.getObject().getName();
        }

        /**
         * {@inheritDoc}
         */
        @Override
        protected void onClick(AjaxRequestTarget target, IModel<Tag> model) {
            TagEditPage tagEditPage = findParent(TagEditPage.class);
            TagEditPanel tagEditPanel = (TagEditPanel) tagEditPage.get("tagEditPanel");
            MarkupContainer feedbackPanel = (FeedbackPanel) tagEditPage.get("feedbackPanel");
            Component newTagEditForm = new TagEditForm(new CompoundPropertyModel<>(model), documentModel);

            target.addChildren(this, AjaxLink.class);
            target.add(tagEditPanel.addOrReplace(newTagEditForm));
            target.focusComponent(newTagEditForm.get("name"));
            WebSession.get().clearFeedbackMessages();
            target.add(feedbackPanel);
        }
    }
}
