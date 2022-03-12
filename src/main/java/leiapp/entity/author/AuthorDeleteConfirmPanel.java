package leiapp.entity.author;

import leiapp.ui.panel.ModalMessagePanel;
import leiapp.ui.table.GenericDataTable;
import org.apache.wicket.Page;
import org.apache.wicket.ajax.AjaxRequestTarget;
import org.apache.wicket.authorization.Action;
import org.apache.wicket.authroles.authorization.strategies.role.annotations.AuthorizeAction;
import org.apache.wicket.model.StringResourceModel;

/**
 * A panel containing a modal window dialog asking if a part of speech shall be deleted.
 */
@AuthorizeAction(action = Action.RENDER, roles = {"SIGNED_IN"})
public class AuthorDeleteConfirmPanel extends ModalMessagePanel {
    /**
     * Creates a panel.
     *
     * @param id           ID of the panel
     * @param responsePage page loaded on confirmation
     */
    public AuthorDeleteConfirmPanel(String id, Page responsePage) {
        super(id, DialogType.YES_NO, responsePage);
    }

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
     */
    public AuthorDeleteConfirmPanel(GenericDataTable<Author> dataTable) {
        super("authorDeleteConfirmPanel", DialogType.YES_NO, dataTable);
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
        Author Author = (Author) getDefaultModelObject();

        return new StringResourceModel("AuthorDeleteConfirmPanel.message",
                this, getDefaultModel()).setParameters("<b>" + Author.getFullName() + "</b>");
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
    public void onConfirm(AjaxRequestTarget target) {
        new AuthorService().remove((Author) getDefaultModelObject());
    }
}