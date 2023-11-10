package leiapp.entity.inventory;

import org.apache.wicket.extensions.markup.html.repeater.data.grid.ICellPopulator;
import org.apache.wicket.extensions.markup.html.repeater.data.table.AbstractColumn;
import org.apache.wicket.markup.html.panel.Panel;
import org.apache.wicket.markup.repeater.Item;
import org.apache.wicket.model.IModel;

/**
 * A custom column with actions for inventories and a filter panel as filter.
 */
public class IiifInventoryActionPanelColumn extends AbstractColumn<IiifInventory, String> {
    /**
     * Creates a column.
     *
     * @param displayModel title of the column
     */
    public IiifInventoryActionPanelColumn(IModel<String> displayModel) {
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
    public void populateItem(Item<ICellPopulator<IiifInventory>> cellItem, String componentId,
                             IModel<IiifInventory> rowModel) {
        cellItem.add(new ActionPanel(componentId, rowModel));
    }

    /**
     * A panel with actions for inventory objects.
     */
    private static class ActionPanel extends Panel {
        /**
         * Creates an action panel.
         *
         * @param id    ID of the panel
         * @param model inventory model of a cell item
         */
        public ActionPanel(String id, final IModel<IiifInventory> model) {
            super(id, model);
        }
    }
}