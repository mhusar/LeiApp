package leiapp.entity.geography.wikidata;

import leiapp.entity.geography.LangGeo;
import leiapp.entity.geography.LangGeoService;
import leiapp.ui.panel.ModalMessagePanel;
import leiapp.ui.table.GenericDataTable;
import org.apache.wicket.ajax.AjaxRequestTarget;
import org.apache.wicket.authorization.Action;
import org.apache.wicket.authroles.authorization.strategies.role.annotations.AuthorizeAction;
import org.apache.wicket.markup.html.WebMarkupContainer;
import org.apache.wicket.model.StringResourceModel;

/**
 * A panel containing a modal window dialog asking if a Wikidata entity shall be deleted.
 */
@AuthorizeAction(action = Action.RENDER, roles = {"SIGNED_IN"})
public class WikidataEntityDeleteConfirmPanel extends ModalMessagePanel {
    /**
     * A data table.
     */
    private final GenericDataTable<WikidataEntity> dataTable;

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
    public WikidataEntityDeleteConfirmPanel(GenericDataTable<WikidataEntity> dataTable, WebMarkupContainer container) {
        super("wikidataEntityDeleteConfirmPanel", DialogType.YES_NO);
        this.dataTable = dataTable;
        this.container = container;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public String getTitleString() {
        return getString("WikidataEntityDeleteConfirmPanel.title");
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public StringResourceModel getMessageModel() {
        WikidataEntity wikidataEntity = (WikidataEntity) getDefaultModelObject();
        return new StringResourceModel("WikidataEntityDeleteConfirmPanel.message", this, getDefaultModel())
                .setParameters(wikidataEntity.getLabel());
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
        LangGeoService langGeoService = new LangGeoService();
        WikidataEntity wikidataEntity = (WikidataEntity) getDefaultModelObject();

        LangGeo langGeo = wikidataEntity.getLangGeo();
        LangGeo initializedLangGeo = langGeoService.initialize(langGeo.getId());
        initializedLangGeo.getWikidataEntities().remove(wikidataEntity);
        langGeoService.merge(initializedLangGeo);

        if (dataTable != null) {
            target.add(dataTable);
        }

        if (container != null) {
            target.add(container);
        }
    }
}