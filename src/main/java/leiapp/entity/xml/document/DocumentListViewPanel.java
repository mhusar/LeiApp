package leiapp.entity.xml.document;

import leiapp.auth.UserRoles;
import leiapp.auth.WebSession;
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
 * A list view panel for XML documents.
 */
@AuthorizeAction(action = "RENDER", roles = {UserRoles.ADMIN})
public class DocumentListViewPanel extends Panel {
    /**
     * Creates a list view panel for documents.
     *
     * @param model model of active document
     */
    public DocumentListViewPanel(IModel<Document> model) {
        super("documentListViewPanel");
        add(new DocumentListView(model));
        setOutputMarkupId(true);
    }

    /**
     * A list view for documents.
     */
    public static class DocumentListView extends ListView<Document> {
        /**
         * Creates a document list view.
         *
         * @param model model of active document
         */
        public DocumentListView(IModel<Document> model) {
            super("documentListView", model);
        }

        /**
         * Returns an iterator for item models.
         *
         * @return An iterator.
         */
        @Override
        protected Iterator<IModel<Document>> getItemModels() {
            Iterator<Document> iterator = new DocumentService().getAll().iterator();
            return new ModelIteratorAdapter<>(iterator) {
                @Override
                protected IModel<Document> model(Document document) {
                    return Model.of(document);
                }
            };
        }

        /**
         * {@inheritDoc}
         */
        @Override
        protected boolean isEnabled(IModel<Document> model) {
            return Boolean.TRUE;
        }

        /**
         * {@inheritDoc}
         */
        @Override
        protected String newLabelString(IModel<Document> model) {
            return model.getObject().getName();
        }

        /**
         * {@inheritDoc}
         */
        @Override
        protected void onClick(AjaxRequestTarget target, IModel<Document> model) {
            DocumentEditPage documentEditPage = findParent(DocumentEditPage.class);
            DocumentEditPanel documentEditPanel = (DocumentEditPanel) documentEditPage.get("documentEditPanel");
            MarkupContainer feedbackPanel = (FeedbackPanel) documentEditPage.get("feedbackPanel");
            Component newDocumentEditForm = new DocumentEditForm(new CompoundPropertyModel<>(model));

            target.addChildren(this, AjaxLink.class);
            target.add(documentEditPanel.addOrReplace(newDocumentEditForm));
            target.focusComponent(newDocumentEditForm.get("name"));
            WebSession.get().clearFeedbackMessages();
            target.add(feedbackPanel);
        }
    }
}
