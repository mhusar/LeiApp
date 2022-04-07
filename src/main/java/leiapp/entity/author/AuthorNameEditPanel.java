package leiapp.entity.author;

import leiapp.ui.panel.ModalFormPanel;
import leiapp.ui.table.GenericDataTable;
import org.apache.wicket.ajax.AjaxRequestTarget;
import org.apache.wicket.authorization.Action;
import org.apache.wicket.authroles.authorization.strategies.role.annotations.AuthorizeAction;
import org.apache.wicket.markup.html.WebMarkupContainer;
import org.apache.wicket.markup.html.form.Form;
import org.apache.wicket.markup.html.form.TextField;

/**
 * A panel containing a modal window dialog to edit an author name.
 */
@AuthorizeAction(action = Action.RENDER, roles = {"SIGNED_IN"})
public class AuthorNameEditPanel extends ModalFormPanel<AuthorName> {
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
    public AuthorNameEditPanel(GenericDataTable<AuthorName> dataTable, WebMarkupContainer container) {
        super("authorNameEditPanel");
        this.dataTable = dataTable;
        this.container = container;
        TextField<String> firstNameTextField = new TextField<>("firstName");
        TextField<String> lastNameTextField = new TextField<>("lastName");

        getForm().add(firstNameTextField);
        getForm().add(lastNameTextField);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public String getTitleString() {
        return getString("AuthorNameEditPanel.title");
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public String getConfirmationString() {
        return getString("AuthorNameEditPanel.confirm");
    }

    /**
     * Does nothing.
     */
    @Override
    public void onCancel() {
    }

    /**
     * Persists or merges the author name of the parent author.
     *
     * @param target target that produces an Ajax response
     */
    @Override
    @SuppressWarnings("unused")
    public void onConfirm(AjaxRequestTarget target, Form<?> form) {
        AuthorNameService authorNameService = new AuthorNameService();
        AuthorName authorName = (AuthorName) getForm().getDefaultModelObject();

        if (authorNameService.isTransient(authorName)) {
            new AuthorService().merge(authorName.getAuthor());
        } else {
            authorNameService.merge(authorName);
        }

        if (dataTable != null) {
            target.add(dataTable);
        }

        if (container != null) {
            target.add(container);
        }
    }
}