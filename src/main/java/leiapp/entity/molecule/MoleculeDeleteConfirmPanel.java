package leiapp.entity.molecule;

import leiapp.ui.panel.ModalMessagePanel;
import org.apache.wicket.ajax.AjaxRequestTarget;
import org.apache.wicket.authorization.Action;
import org.apache.wicket.authroles.authorization.strategies.role.annotations.AuthorizeAction;
import org.apache.wicket.extensions.markup.html.repeater.data.table.DataTable;
import org.apache.wicket.markup.html.WebMarkupContainer;
import org.apache.wicket.model.StringResourceModel;

/**
 * A panel containing a modal window dialog asking if a molecule shall be deleted.
 */
@AuthorizeAction(action = Action.RENDER, roles = {"SIGNED_IN"})
public class MoleculeDeleteConfirmPanel extends ModalMessagePanel {
    /**
     * A data table.
     */
    private final DataTable<Molecule, String> dataTable;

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
    public MoleculeDeleteConfirmPanel(DataTable<Molecule, String> dataTable,
                                      WebMarkupContainer container) {
        super("moleculeDeleteConfirmPanel", DialogType.YES_NO);
        this.dataTable = dataTable;
        this.container = container;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public String getTitleString() {
        return getString("MoleculeDeleteConfirmPanel.title");
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public StringResourceModel getMessageModel() {
        Molecule molecule = (Molecule) getDefaultModelObject();
        String parameterString = "–";

        if (molecule.getBaseAtom() != null) {
            parameterString = molecule.getBaseAtom().getSense().getShortDefinition();
        }

        return new StringResourceModel("MoleculeDeleteConfirmPanel.message", this, getDefaultModel())
                .setParameters(parameterString);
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
     * Removes a molecule.
     *
     * @param target target that produces an Ajax response
     */
    @Override
    @SuppressWarnings("unused")
    public void onConfirm(AjaxRequestTarget target) {
        Molecule molecule = (Molecule) getDefaultModelObject();
        new MoleculeService().remove(molecule);

        if (dataTable != null) {
            target.add(dataTable);
        }

        if (container != null) {
            target.add(container);
        }
    }
}