package leiapp.entity.grammcat;

import leiapp.ui.panel.ModalMessagePanel;
import leiapp.ui.table.GenericDataTable;
import org.apache.wicket.Page;
import org.apache.wicket.ajax.AjaxRequestTarget;
import org.apache.wicket.authorization.Action;
import org.apache.wicket.authroles.authorization.strategies.role.annotations.AuthorizeAction;
import org.apache.wicket.markup.html.WebMarkupContainer;
import org.apache.wicket.model.StringResourceModel;

/**
 * A panel containing a modal window dialog asking if a grammatical category shall be deleted.
 */
@AuthorizeAction(action = Action.RENDER, roles = {"SIGNED_IN"})
public class GrammCatDeleteConfirmPanel extends ModalMessagePanel {
    /**
     * A data table.
     */
    private GenericDataTable<GrammCat> dataTable;

    /**
     * A container with data table controls.
     */
    private WebMarkupContainer container;

    /**
     * Creates a panel.
     *
     * @param responsePageClass class of page loaded on confirmation
     */
    public GrammCatDeleteConfirmPanel(Class<? extends Page> responsePageClass) {
        super("grammCatDeleteConfirmPanel", responsePageClass);
    }

    /**
     * Creates a panel.
     *
     * @param dataTable data table that is refreshed
     * @param container a container with data table controls.
     */
    public GrammCatDeleteConfirmPanel(GenericDataTable<GrammCat> dataTable, WebMarkupContainer container) {
        super("grammCatDeleteConfirmPanel", DialogType.YES_NO);
        this.dataTable = dataTable;
        this.container = container;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public String getTitleString() {
        return getString("GrammCatDeleteConfirmPanel.title");
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public StringResourceModel getMessageModel() {
        GrammCat grammCat = (GrammCat) getDefaultModelObject();

        return new StringResourceModel("GrammCatDeleteConfirmPanel.message", this, getDefaultModel())
                .setParameters(String.format("<b>%s</b>", grammCat.getName()));
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public String getConfirmationString() {
        return getString("GrammCatDeleteConfirmPanel.confirm");
    }

    /**
     * Does nothing.
     */
    @Override
    public void onCancel() {
    }

    /**
     * Removes the grammatical category of the default model.
     *
     * @param target target that produces an Ajax response
     */
    @Override
    @SuppressWarnings("unused")
    public void onConfirm(AjaxRequestTarget target) {
        new GrammCatService().remove((GrammCat) getDefaultModelObject());

        if (dataTable != null) {
            target.add(dataTable);
        }

        if (container != null) {
            target.add(container);
        }
    }
}