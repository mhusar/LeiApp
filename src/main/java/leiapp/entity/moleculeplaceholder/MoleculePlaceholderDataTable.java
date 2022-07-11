package leiapp.entity.moleculeplaceholder;

import leiapp.data.MultiSortableDataProvider;
import leiapp.ui.table.multisort.MultiSortableDataTable;
import org.apache.wicket.Component;
import org.apache.wicket.behavior.Behavior;
import org.apache.wicket.extensions.markup.html.repeater.data.table.IColumn;
import org.apache.wicket.markup.ComponentTag;
import org.apache.wicket.markup.head.IHeaderResponse;
import org.apache.wicket.markup.head.JavaScriptHeaderItem;
import org.apache.wicket.markup.repeater.Item;
import org.apache.wicket.model.IModel;
import org.apache.wicket.request.resource.JavaScriptResourceReference;
import org.apache.wicket.request.resource.PackageResourceReference;

import java.util.ArrayList;
import java.util.List;

/**
 * A selectable data table for molecules.
 */
public class MoleculePlaceholderDataTable extends MultiSortableDataTable<MoleculePlaceholder> {
    /**
     * The row items of the table.
     */
    List<Item<MoleculePlaceholder>> rowItems = new ArrayList<>();

    /**
     * Creates a data table with toolbars.
     *
     * @param columns      list of columns
     * @param dataProvider provides data for a table
     */
    public MoleculePlaceholderDataTable(List<IColumn<MoleculePlaceholder, String>> columns,
                                        MultiSortableDataProvider<MoleculePlaceholder> dataProvider) {
        super("moleculePlaceholderDataTable", columns, dataProvider);
        add(new RowSelectBehavior());
    }

    /**
     * Called on configure.
     */
    @Override
    protected void onConfigure() {
        super.onConfigure();
        rowItems = new ArrayList<>();
    }

    /**
     * Returns the row items of the table.
     *
     * @return A list of row items.
     */
    public List<Item<MoleculePlaceholder>> getRowItems() {
        return rowItems;
    }

    /**
     * Creates a new row item.
     *
     * @param id    ID of the row item
     * @param index index of the row item
     * @param model row item model
     * @return A row item.
     */
    @Override
    protected Item<MoleculePlaceholder> newRowItem(String id, int index, IModel<MoleculePlaceholder> model) {
        Item<MoleculePlaceholder> item = new Item<>(id, index, model) {
            @Override
            protected void onComponentTag(ComponentTag tag) {
                super.onComponentTag(tag);
                tag.put("data-id", model.getObject().getId());
            }
        };

        rowItems.add(item);
        return item;
    }

    /**
     * A behavior enabling ctrl/shift row selection.
     */
    private static class RowSelectBehavior extends Behavior {
        /**
         * Renders to the web response what the component wants to contribute.
         *
         * @param component component object
         * @param response  response object
         */
        @Override
        public void renderHead(Component component, IHeaderResponse response) {
            PackageResourceReference javaScriptReference = new JavaScriptResourceReference(
                    MoleculePlaceholderDataTable.class, "scripts/row-select.js");
            response.render(JavaScriptHeaderItem.forReference(javaScriptReference));
        }
    }
}
