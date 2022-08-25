package leiapp.entity.molecule;

import leiapp.data.MultiSortableDataProvider;
import leiapp.ui.table.RowSelectBehavior;
import leiapp.ui.table.multisort.MultiSortableDataTable;
import org.apache.wicket.extensions.markup.html.repeater.data.table.IColumn;
import org.apache.wicket.markup.repeater.Item;
import org.apache.wicket.model.IModel;

import java.util.ArrayList;
import java.util.List;

/**
 * A selectable data table for molecules.
 */
public class MoleculeDataTable extends MultiSortableDataTable<Molecule> {
    /**
     * The row items of the table.
     */
    List<Item<Molecule>> rowItems = new ArrayList<>();

    /**
     * Creates a data table with toolbars.
     *
     * @param columns      list of columns
     * @param dataProvider provides data for a table
     */
    public MoleculeDataTable(List<IColumn<Molecule, String>> columns,
                             MultiSortableDataProvider<Molecule> dataProvider) {
        super("moleculeDataTable", columns, dataProvider);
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
    public List<Item<Molecule>> getRowItems() {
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
    protected Item<Molecule> newRowItem(String id, int index, IModel<Molecule> model) {
        Item<Molecule> item = new Item<>(id, index, model);

        rowItems.add(item);
        return item;
    }
}
