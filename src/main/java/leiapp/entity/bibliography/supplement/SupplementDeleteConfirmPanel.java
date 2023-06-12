package leiapp.entity.bibliography.supplement;

import leiapp.ui.panel.ModalMessagePanel;
import leiapp.ui.table.GenericDataTable;
import org.apache.wicket.Page;
import org.apache.wicket.ajax.AjaxRequestTarget;
import org.apache.wicket.authorization.Action;
import org.apache.wicket.authroles.authorization.strategies.role.annotations.AuthorizeAction;
import org.apache.wicket.markup.html.WebMarkupContainer;
import org.apache.wicket.model.StringResourceModel;

/**
 * A panel containing a modal window dialog asking if a supplement shall be deleted.
 */
@AuthorizeAction(action = Action.RENDER, roles = {"SIGNED_IN"})
public class SupplementDeleteConfirmPanel extends ModalMessagePanel {
    /**
     * A data table.
     */
    private GenericDataTable<Supplement> dataTable;

    /**
     * A container with data table controls.
     */
    private WebMarkupContainer container;

    /**
     * Creates a panel.
     *
     * @param responsePageClass class of page loaded on confirmation
     */
    public SupplementDeleteConfirmPanel(Class<? extends Page> responsePageClass) {
        super("supplementDeleteConfirmPanel", responsePageClass);
    }

    /**
     * Creates a panel.
     *
     * @param dataTable data table that is refreshed
     * @param container a container with data table controls.
     */
    public SupplementDeleteConfirmPanel(GenericDataTable<Supplement> dataTable, WebMarkupContainer container) {
        super("supplementDeleteConfirmPanel", DialogType.YES_NO);
        this.dataTable = dataTable;
        this.container = container;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public String getTitleString() {
        return getString("SupplementDeleteConfirmPanel.title");
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public StringResourceModel getMessageModel() {
        Supplement supplement = (Supplement) getDefaultModelObject();

        return new StringResourceModel("SupplementDeleteConfirmPanel.message", this, getDefaultModel())
                .setParameters(String.format("<b>%s</b>: %s", supplement.getSiglum(), supplement.getDescription()));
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
     * Removes the supplement of the default model.
     *
     * @param target target that produces an Ajax response
     */
    @Override
    @SuppressWarnings("unused")
    public void onConfirm(AjaxRequestTarget target) {
        new SupplementService().remove((Supplement) getDefaultModelObject());

        if (dataTable != null) {
            target.add(dataTable);
        }

        if (container != null) {
            target.add(container);
        }
    }
}