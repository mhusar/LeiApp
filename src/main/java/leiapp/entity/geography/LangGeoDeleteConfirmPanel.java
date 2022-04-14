package leiapp.entity.geography;

import leiapp.ui.panel.ModalMessagePanel;
import leiapp.ui.table.GenericDataTable;
import org.apache.wicket.Page;
import org.apache.wicket.ajax.AjaxRequestTarget;
import org.apache.wicket.authorization.Action;
import org.apache.wicket.authroles.authorization.strategies.role.annotations.AuthorizeAction;
import org.apache.wicket.markup.html.WebMarkupContainer;
import org.apache.wicket.model.StringResourceModel;

/**
 * A panel containing a modal window dialog asking if a language geography object shall be deleted.
 */
@AuthorizeAction(action = Action.RENDER, roles = {"SIGNED_IN"})
public class LangGeoDeleteConfirmPanel extends ModalMessagePanel {
    /**
     * A data table.
     */
    private GenericDataTable<LanguageGeography> dataTable;

    /**
     * A container with data table controls.
     */
    private WebMarkupContainer container;

    /**
     * Creates a panel.
     *
     * @param responsePageClass class of page loaded on confirmation
     */
    public LangGeoDeleteConfirmPanel(Class<? extends Page> responsePageClass) {
        super("langGeoDeleteConfirmPanel", responsePageClass);
    }

    /**
     * Creates a panel.
     *
     * @param dataTable data table that is refreshed
     * @param container a container with data table controls.
     */
    public LangGeoDeleteConfirmPanel(GenericDataTable<LanguageGeography> dataTable, WebMarkupContainer container) {
        super("langGeoDeleteConfirmPanel", DialogType.YES_NO);
        this.dataTable = dataTable;
        this.container = container;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public String getTitleString() {
        return getString("LangGeoDeleteConfirmPanel.title");
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public StringResourceModel getMessageModel() {
        LanguageGeography langGeo = (LanguageGeography) getDefaultModelObject();

        return new StringResourceModel("LangGeoDeleteConfirmPanel.message", this, getDefaultModel())
                .setParameters(String.format("<b>%s</b>", langGeo.getLanguageName()));
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public String getConfirmationString() {
        return getString("LangGeoDeleteConfirmPanel.confirm");
    }

    /**
     * Does nothing.
     */
    @Override
    public void onCancel() {
    }

    /**
     * Removes the language geography object of the default model.
     *
     * @param target target that produces an Ajax response
     */
    @Override
    @SuppressWarnings("unused")
    public void onConfirm(AjaxRequestTarget target) {
        new LanguageGeographyService().remove((LanguageGeography) getDefaultModelObject());

        if (dataTable != null) {
            target.add(dataTable);
        }

        if (container != null) {
            target.add(container);
        }
    }
}