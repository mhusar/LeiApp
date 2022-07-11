package leiapp.entity.moleculeplaceholder;

import leiapp.ui.panel.ModalMessagePanel;
import org.apache.wicket.ajax.AjaxRequestTarget;
import org.apache.wicket.authorization.Action;
import org.apache.wicket.authroles.authorization.strategies.role.annotations.AuthorizeAction;
import org.apache.wicket.extensions.markup.html.repeater.data.table.DataTable;
import org.apache.wicket.markup.html.WebMarkupContainer;
import org.apache.wicket.model.StringResourceModel;

/**
 * A panel containing a modal window dialog asking if a molecule placeholder shall be deleted.
 */
@AuthorizeAction(action = Action.RENDER, roles = {"SIGNED_IN"})
public class MoleculePlaceholderDeleteConfirmPanel extends ModalMessagePanel {
    /**
     * A data table.
     */
    private final DataTable<MoleculePlaceholder, String> dataTable;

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
    public MoleculePlaceholderDeleteConfirmPanel(DataTable<MoleculePlaceholder, String> dataTable,
                                                 WebMarkupContainer container) {
        super("moleculePlaceholderDeleteConfirmPanel", DialogType.YES_NO);
        this.dataTable = dataTable;
        this.container = container;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public String getTitleString() {
        return getString("MoleculePlaceholderDeleteConfirmPanel.title");
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public StringResourceModel getMessageModel() {
        MoleculePlaceholder moleculePlaceholder = (MoleculePlaceholder) getDefaultModelObject();
        String identifier = moleculePlaceholder.getIdentifier();

        return new StringResourceModel("MoleculePlaceholderDeleteConfirmPanel.message", this, getDefaultModel())
                .setParameters(identifier);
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
     * Removes a molecule placeholder.
     *
     * @param target target that produces an Ajax response
     */
    @Override
    @SuppressWarnings("unused")
    public void onConfirm(AjaxRequestTarget target) {
        MoleculePlaceholder moleculePlaceholder = (MoleculePlaceholder) getDefaultModelObject();
        new MoleculePlaceholderService().remove(moleculePlaceholder);

        if (dataTable != null) {
            target.add(dataTable);
        }

        if (container != null) {
            target.add(container);
        }
    }
}