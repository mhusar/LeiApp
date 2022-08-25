package leiapp.entity.atom;

import leiapp.data.MultiSortableDataProvider;
import leiapp.ui.table.RowSelectBehavior;
import leiapp.ui.table.multisort.MultiSortableDataTable;
import org.apache.wicket.extensions.markup.html.repeater.data.table.IColumn;
import org.apache.wicket.markup.repeater.Item;
import org.apache.wicket.model.IModel;

import java.util.ArrayList;
import java.util.List;

/**
 * A selectable data table for atoms.
 */
public class AtomDataTable extends MultiSortableDataTable<Atom> {
    /**
     * The row items of the table.
     */
    List<Item<Atom>> rowItems = new ArrayList<>();

    /**
     * Creates a data table with toolbars.
     *
     * @param columns      list of columns
     * @param dataProvider provides data for a table
     */
    public AtomDataTable(List<IColumn<Atom, String>> columns, MultiSortableDataProvider<Atom> dataProvider) {
        super("atomDataTable", columns, dataProvider);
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
    public List<Item<Atom>> getRowItems() {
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
    protected Item<Atom> newRowItem(String id, int index, IModel<Atom> model) {
        Item<Atom> item = new Item<>(id, index, model);

        rowItems.add(item);
        return item;
    }
}
