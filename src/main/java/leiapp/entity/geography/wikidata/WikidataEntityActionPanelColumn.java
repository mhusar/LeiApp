package leiapp.entity.geography.wikidata;

import leiapp.ui.panel.ModalMessagePanel;
import org.apache.wicket.ajax.AjaxRequestTarget;
import org.apache.wicket.ajax.markup.html.AjaxLink;
import org.apache.wicket.extensions.markup.html.repeater.data.grid.ICellPopulator;
import org.apache.wicket.extensions.markup.html.repeater.data.table.AbstractColumn;
import org.apache.wicket.markup.html.panel.Panel;
import org.apache.wicket.markup.repeater.Item;
import org.apache.wicket.model.CompoundPropertyModel;
import org.apache.wicket.model.IModel;

/**
 * A custom column with actions for Wikidata entities and a filter panel as filter.
 */
public class WikidataEntityActionPanelColumn extends AbstractColumn<WikidataEntity, String> {
    /**
     * Creates a column.
     *
     * @param displayModel title of the column
     */
    public WikidataEntityActionPanelColumn(IModel<String> displayModel) {
        super(displayModel);
    }

    /**
     * Returns the CSS class of this type of column.
     *
     * @return A string representing a CSS class.
     */
    @Override
    public String getCssClass() {
        return "actionColumn";
    }

    /**
     * Populates cell items with components.
     *
     * @param cellItem    cell item that is populated
     * @param componentId ID of the child component
     * @param rowModel    model of the row
     */
    @Override
    public void populateItem(Item<ICellPopulator<WikidataEntity>> cellItem, String componentId,
                             IModel<WikidataEntity> rowModel) {
        cellItem.add(new ActionPanel(componentId, rowModel));
    }

    /**
     * A panel with actions for Wikidata entities.
     */
    private static class ActionPanel extends Panel {
        /**
         * Creates an action panel.
         *
         * @param id    ID of the panel
         * @param model Wikidata entity model of a cell item
         */
        public ActionPanel(String id, final IModel<WikidataEntity> model) {
            super(id, model);

            add(new AjaxLink<Void>("editLink") {
                @Override
                public void onClick(AjaxRequestTarget target) {
                    WikidataEntityEditPanel wikidataEntityEditPanel = (WikidataEntityEditPanel) getPage()
                            .get("wikidataEntityEditPanel");

                    wikidataEntityEditPanel.show(target, new CompoundPropertyModel<>(model.getObject()));
                }
            });
            add(new AjaxLink<Void>("deleteLink") {
                @Override
                public void onClick(AjaxRequestTarget target) {
                    ModalMessagePanel wikidataEntityDeleteConfirmPanel = (ModalMessagePanel) getPage()
                            .get("wikidataEntityDeleteConfirmPanel");

                    wikidataEntityDeleteConfirmPanel.show(target, model);
                }
            });
        }
    }
}