package leiapp.entity.author.authorname;

import leiapp.entity.author.Author;
import leiapp.entity.author.AuthorService;
import leiapp.ui.panel.ModalMessagePanel;
import leiapp.ui.table.GenericDataTable;
import org.apache.wicket.ajax.AjaxRequestTarget;
import org.apache.wicket.authorization.Action;
import org.apache.wicket.authroles.authorization.strategies.role.annotations.AuthorizeAction;
import org.apache.wicket.markup.html.WebMarkupContainer;
import org.apache.wicket.model.StringResourceModel;

/**
 * A panel containing a modal window dialog asking if an author name shall be deleted.
 */
@AuthorizeAction(action = Action.RENDER, roles = {"SIGNED_IN"})
public class AuthorNameDeleteConfirmPanel extends ModalMessagePanel {
    /**
     * A data table.
     */
    private final GenericDataTable<AuthorName> dataTable;

    /**
     * A container with data table controls.
     */
    private final WebMarkupContainer container;

    /**
     * Creates a panel.
     *
     * @param dataTable data table that is refreshed
     * @param container a container with data table controls.
     */
    public AuthorNameDeleteConfirmPanel(GenericDataTable<AuthorName> dataTable, WebMarkupContainer container) {
        super("authorNameDeleteConfirmPanel", DialogType.YES_NO);
        this.dataTable = dataTable;
        this.container = container;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public String getTitleString() {
        return getString("AuthorNameDeleteConfirmPanel.title");
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public StringResourceModel getMessageModel() {
        AuthorName authorName = (AuthorName) getDefaultModelObject();
        String authorNameString;

        if (authorName.getFirstName() != null && authorName.getLastName() != null) {
            authorNameString = String.format("<b>%s %s</b>", authorName.getFirstName(), authorName.getLastName());
        } else if (authorName.getFirstName() != null) {
            authorNameString = String.format("<b>%s</b>", authorName.getFirstName());
        } else {
            authorNameString = String.format("<b>%s</b>", authorName.getLastName());
        }

        return new StringResourceModel("AuthorNameDeleteConfirmPanel.message", this, getDefaultModel())
                .setParameters(authorNameString);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public String getConfirmationString() {
        return getString("Action.delete");
    }

    /**
     * Does nothing.
     */
    @Override
    public void onCancel() {
    }

    /**
     * Removes the author name of the parent author.
     *
     * @param target target that produces an Ajax response
     */
    @Override
    @SuppressWarnings("unused")
    public void onConfirm(AjaxRequestTarget target) {
        AuthorService authorService = new AuthorService();
        AuthorName authorName = (AuthorName) getDefaultModelObject();

        Author author = authorName.getAuthor();
        Author initializedAuthor = authorService.initialize(author.getId());
        initializedAuthor.getAuthorNames().remove(authorName);
        authorService.merge(initializedAuthor);

        if (dataTable != null) {
            target.add(dataTable);
        }

        if (container != null) {
            target.add(container);
        }
    }
}