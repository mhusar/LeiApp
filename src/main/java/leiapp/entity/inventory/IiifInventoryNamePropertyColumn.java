package leiapp.entity.inventory;

import org.apache.wicket.extensions.markup.html.repeater.data.grid.ICellPopulator;
import org.apache.wicket.extensions.markup.html.repeater.data.table.PropertyColumn;
import org.apache.wicket.markup.html.basic.Label;
import org.apache.wicket.markup.html.panel.Panel;
import org.apache.wicket.markup.repeater.Item;
import org.apache.wicket.model.IModel;
import org.apache.wicket.model.ResourceModel;

/**
 * A column to display the name of a IIIF inventory.
 */
public class IiifInventoryNamePropertyColumn extends PropertyColumn<IiifInventory, String> {
    /**
     * Creates a column to display the name of a IIIF inventory.
     */
    public IiifInventoryNamePropertyColumn() {
        super(new ResourceModel("IiifInventory.name"), "name", "name");
    }

    /**
     * Populates the current table cell item.
     *
     * @param item        item representing the current table cell being rendered
     * @param componentId id of the component used to render the cell
     * @param rowModel    model of the row item
     */
    @Override
    public void populateItem(Item<ICellPopulator<IiifInventory>> item, String componentId,
                             IModel<IiifInventory> rowModel) {
        item.add(new IiifInventoryNamePanel(componentId, rowModel));
    }

    /**
     * A panel to display the name of a IIIF inventory.
     */
    private static class IiifInventoryNamePanel extends Panel {
        /**
         * Creates a panel.
         *
         * @param id       component ID of the cell
         * @param rowModel row model
         */
        public IiifInventoryNamePanel(String id, IModel<IiifInventory> rowModel) {
            super(id, rowModel);

            if (rowModel.getObject().getReconstructed()) {
                add(new Label("name", String.format("*%s", rowModel.getObject().getName())));
            } else {
                add(new Label("name", rowModel.getObject().getName()));
            }
        }
    }
}
