package leiapp.entity.author;

import leiapp.ui.panel.ModalMessagePanel;
import leiapp.ui.table.GenericDataTable;
import org.apache.wicket.Page;
import org.apache.wicket.ajax.AjaxRequestTarget;
import org.apache.wicket.authorization.Action;
import org.apache.wicket.authroles.authorization.strategies.role.annotations.AuthorizeAction;
import org.apache.wicket.markup.html.WebMarkupContainer;
import org.apache.wicket.model.StringResourceModel;

/**
 * A panel containing a modal window dialog asking if a part of speech shall be deleted.
 */
@AuthorizeAction(action = Action.RENDER, roles = {"SIGNED_IN"})
public class AuthorDeleteConfirmPanel extends ModalMessagePanel {
    /**
     * A data table.
     */
    private GenericDataTable<Author> dataTable;

    /**
     * A container with data table controls.
     */
    private WebMarkupContainer container;

    /**
     * Creates a panel.
     *
     * @param responsePageClass class of page loaded on confirmation
     */
    public AuthorDeleteConfirmPanel(Class<? extends Page> responsePageClass) {
        super("authorDeleteConfirmPanel", responsePageClass);
    }

    /**
     * Creates a panel.
     *
     * @param dataTable data table that is refreshed
     * @param container a container with data table controls.
     */
    public AuthorDeleteConfirmPanel(GenericDataTable<Author> dataTable, WebMarkupContainer container) {
        super("authorDeleteConfirmPanel", DialogType.YES_NO);
        this.dataTable = dataTable;
        this.container = container;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public String getTitleString() {
        return getString("AuthorDeleteConfirmPanel.title");
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public StringResourceModel getMessageModel() {
        Author author = (Author) getDefaultModelObject();

        return new StringResourceModel("AuthorDeleteConfirmPanel.message", this, getDefaultModel())
                .setParameters(String.format("<b>%s %s</b>", author.getFirstName(), author.getLastName()));
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public String getConfirmationString() {
        return getString("AuthorDeleteConfirmPanel.confirm");
    }

    /**
     * Does nothing.
     */
    @Override
    public void onCancel() {
    }

    /**
     * Removes the part of speech of the default model.
     *
     * @param target target that produces an Ajax response
     */
    @Override
    @SuppressWarnings("unused")
    public void onConfirm(AjaxRequestTarget target) {
        new AuthorService().remove((Author) getDefaultModelObject());
        if (dataTable != null) {
            target.add(dataTable);
        }

        if (container != null) {
            target.add(container);
        }
    }
}