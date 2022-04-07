package leiapp.entity.diaphasia;

import leiapp.ui.panel.ModalMessagePanel;
import leiapp.ui.table.GenericDataTable;
import org.apache.wicket.Page;
import org.apache.wicket.ajax.AjaxRequestTarget;
import org.apache.wicket.authorization.Action;
import org.apache.wicket.authroles.authorization.strategies.role.annotations.AuthorizeAction;
import org.apache.wicket.markup.html.WebMarkupContainer;
import org.apache.wicket.model.StringResourceModel;

/**
 * A panel containing a modal window dialog asking if a diaphasia shall be deleted.
 */
@AuthorizeAction(action = Action.RENDER, roles = {"SIGNED_IN"})
public class DiaphasiaDeleteConfirmPanel extends ModalMessagePanel {
    /**
     * A data table.
     */
    private GenericDataTable<Diaphasia> dataTable;

    /**
     * A container with data table controls.
     */
    private WebMarkupContainer container;

    /**
     * Creates a panel.
     *
     * @param responsePageClass class of page loaded on confirmation
     */
    public DiaphasiaDeleteConfirmPanel(Class<? extends Page> responsePageClass) {
        super("diaphasiaDeleteConfirmPanel", responsePageClass);
    }

    /**
     * Creates a panel.
     *
     * @param dataTable data table that is refreshed
     * @param container a container with data table controls.
     */
    public DiaphasiaDeleteConfirmPanel(GenericDataTable<Diaphasia> dataTable, WebMarkupContainer container) {
        super("diaphasiaDeleteConfirmPanel", DialogType.YES_NO);
        this.dataTable = dataTable;
        this.container = container;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public String getTitleString() {
        return getString("DiaphasiaDeleteConfirmPanel.title");
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public StringResourceModel getMessageModel() {
        Diaphasia diaphasia = (Diaphasia) getDefaultModelObject();

        return new StringResourceModel("DiaphasiaDeleteConfirmPanel.message", this, getDefaultModel())
                .setParameters(String.format("<b>%s</b>", diaphasia.getName()));
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public String getConfirmationString() {
        return getString("DiaphasiaDeleteConfirmPanel.confirm");
    }

    /**
     * Does nothing.
     */
    @Override
    public void onCancel() {
    }

    /**
     * Removes the diaphasia of the default model.
     *
     * @param target target that produces an Ajax response
     */
    @Override
    @SuppressWarnings("unused")
    public void onConfirm(AjaxRequestTarget target) {
        new DiaphasiaService().remove((Diaphasia) getDefaultModelObject());

        if (dataTable != null) {
            target.add(dataTable);
        }

        if (container != null) {
            target.add(container);
        }
    }
}