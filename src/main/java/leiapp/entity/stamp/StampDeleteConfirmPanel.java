package leiapp.entity.stamp;

import leiapp.entity.bibliography.supplement.Supplement;
import leiapp.entity.bibliography.supplement.SupplementService;
import leiapp.ui.panel.ModalMessagePanel;
import leiapp.ui.table.GenericDataTable;
import org.apache.wicket.ajax.AjaxRequestTarget;
import org.apache.wicket.authorization.Action;
import org.apache.wicket.authroles.authorization.strategies.role.annotations.AuthorizeAction;
import org.apache.wicket.markup.html.WebMarkupContainer;
import org.apache.wicket.model.ChainingModel;
import org.apache.wicket.model.IModel;
import org.apache.wicket.model.StringResourceModel;

/**
 * A panel containing a modal window dialog asking if a stamp shall be deleted.
 */
@AuthorizeAction(action = Action.RENDER, roles = {"SIGNED_IN"})
public class StampDeleteConfirmPanel extends ModalMessagePanel {
    /**
     * A data table.
     */
    private final GenericDataTable<Stamp> dataTable;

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
    public StampDeleteConfirmPanel(GenericDataTable<Stamp> dataTable, WebMarkupContainer container) {
        super("stampDeleteConfirmPanel", DialogType.YES_NO);
        this.dataTable = dataTable;
        this.container = container;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public String getTitleString() {
        return getString("StampDeleteConfirmPanel.title");
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public StringResourceModel getMessageModel() {
        Stamp stamp = (Stamp) getDefaultModelObject();
        return new StringResourceModel("StampDeleteConfirmPanel.message", this, getDefaultModel())
                .setParameters(stamp.getIdentifier());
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
     * Removes the Wikidata entity of the parent language geography object.
     *
     * @param target target that produces an Ajax response
     */
    @Override
    @SuppressWarnings("unused")
    public void onConfirm(AjaxRequestTarget target) {
        SupplementService supplementService = new SupplementService();
        IModel<?> defaultModel = getDefaultModel();

        if (defaultModel instanceof ChainingModel) {
            ChainingModel<?> chainingModel = (ChainingModel<?>) defaultModel;
            IModel<?> chainedModel = chainingModel.getChainedModel();
            Stamp stamp = (Stamp) chainingModel.getObject();
            Supplement supplement = (Supplement) chainedModel.getObject();

            Supplement initializedSupplement = supplementService.initialize(supplement.getId());
            initializedSupplement.getStamps().remove(stamp);
            supplementService.merge(initializedSupplement);

            if (dataTable != null) {
                target.add(dataTable);
            }

            if (container != null) {
                target.add(container);
            }
        } else {
            throw new IllegalStateException();
        }
    }
}