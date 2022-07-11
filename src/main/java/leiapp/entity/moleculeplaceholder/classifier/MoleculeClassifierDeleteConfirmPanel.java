package leiapp.entity.moleculeplaceholder.classifier;

import leiapp.ui.panel.ModalMessagePanel;
import leiapp.ui.table.GenericDataTable;
import org.apache.wicket.ajax.AjaxRequestTarget;
import org.apache.wicket.authorization.Action;
import org.apache.wicket.authroles.authorization.strategies.role.annotations.AuthorizeAction;
import org.apache.wicket.markup.html.WebMarkupContainer;
import org.apache.wicket.model.StringResourceModel;

/**
 * A panel containing a modal window dialog asking if a molecule classifier shall be deleted.
 */
@AuthorizeAction(action = Action.RENDER, roles = {"SIGNED_IN"})
public class MoleculeClassifierDeleteConfirmPanel extends ModalMessagePanel {
    /**
     * A data table.
     */
    private final GenericDataTable<MoleculeClassifier> dataTable;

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
    public MoleculeClassifierDeleteConfirmPanel(GenericDataTable<MoleculeClassifier> dataTable,
                                                WebMarkupContainer container) {
        super("moleculeClassifierDeleteConfirmPanel", DialogType.YES_NO);
        this.dataTable = dataTable;
        this.container = container;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public String getTitleString() {
        return getString("MoleculeClassifierDeleteConfirmPanel.title");
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public StringResourceModel getMessageModel() {
        MoleculeClassifier moleculeClassifier = (MoleculeClassifier) getDefaultModelObject();
        String moleculeClassifierString = String
                .format("<b>%d.</b> %s", moleculeClassifier.getIdentifier(), moleculeClassifier.getShortDescription());

        return new StringResourceModel("MoleculeClassifierDeleteConfirmPanel.message", this, getDefaultModel())
                .setParameters(moleculeClassifierString);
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
     * Removes the molecule classifier.
     *
     * @param target target that produces an Ajax response
     */
    @Override
    @SuppressWarnings("unused")
    public void onConfirm(AjaxRequestTarget target) {
        MoleculeClassifier moleculeClassifier = (MoleculeClassifier) getDefaultModelObject();

        new MoleculeClassifierService().remove(moleculeClassifier);

        if (dataTable != null) {
            target.add(dataTable);
        }

        if (container != null) {
            target.add(container);
        }
    }
}