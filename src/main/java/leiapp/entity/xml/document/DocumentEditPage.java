package leiapp.entity.xml.document;

import leiapp.ui.label.TitleLabel;
import leiapp.ui.page.BasePage;
import leiapp.ui.panel.FeedbackPanel;
import org.apache.wicket.MarkupContainer;
import org.apache.wicket.authroles.authorization.strategies.role.annotations.AuthorizeInstantiation;
import org.apache.wicket.model.CompoundPropertyModel;

/**
 * A page containing a document list and a document edit form.
 */
@AuthorizeInstantiation("SIGNED_IN")
public class DocumentEditPage extends BasePage {
    /**
     * Model of the edited document object.
     */
    private final CompoundPropertyModel<Document> model;

    /**
     * Creates a document edit page.
     */
    public DocumentEditPage() {
        DocumentService documentService = new DocumentService();

        // create default documents
        documentService.createDefaultDocuments();

        Document firstDocument = documentService.getAll().get(0);
        model = new CompoundPropertyModel<>(firstDocument);
    }

    /**
     * Called when a document edit page is initialized.
     */
    @Override
    protected void onInitialize() {
        super.onInitialize();
        MarkupContainer feedbackPanel = new FeedbackPanel();

        add(new TitleLabel(getString("DocumentEditPage.header")));
        add(feedbackPanel);
        add(new DocumentEditPanel(model));
        add(new DocumentListViewPanel(model));
    }
}
