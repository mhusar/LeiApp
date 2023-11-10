package leiapp.entity.inventory;

import org.apache.wicket.extensions.markup.html.repeater.data.grid.ICellPopulator;
import org.apache.wicket.extensions.markup.html.repeater.data.table.PropertyColumn;
import org.apache.wicket.markup.html.basic.Label;
import org.apache.wicket.markup.html.link.ExternalLink;
import org.apache.wicket.markup.html.panel.Panel;
import org.apache.wicket.markup.repeater.Item;
import org.apache.wicket.model.IModel;
import org.apache.wicket.model.ResourceModel;

/**
 * A column to display the path and link to the manifest of a IIIF inventory.
 */
public class IiifInventoryPathPropertyColumn extends PropertyColumn<IiifInventory, String> {
    /**
     * Creates a column to display the path of a IIIF inventory.
     */
    public IiifInventoryPathPropertyColumn() {
        super(new ResourceModel("IiifInventory.path"), "path", "path");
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
        item.add(new IiifInventoryPathPanel(componentId, rowModel));
    }

    /**
     * A panel to display the path of a IIIF inventory.
     */
    private static class IiifInventoryPathPanel extends Panel {
        /**
         * Creates a panel.
         *
         * @param id       component ID of the cell
         * @param rowModel row model
         */
        public IiifInventoryPathPanel(String id, IModel<IiifInventory> rowModel) {
            super(id, rowModel);
            String path = rowModel.getObject().getPath();
            String href = String.format("https://dev.lei.uni-mannheim.de/cards/?path=%s",
                    path.replace("/", "%2F"));
            ExternalLink link = new ExternalLink("link", href);
            link.add(new Label("path", path));

            add(link);
        }
    }
}
