package leiapp.ui.table.multisort;

import leiapp.auth.WebSession;
import leiapp.data.MultiSortableDataProvider;
import leiapp.ui.table.NavigationToolbar;
import org.apache.wicket.extensions.markup.html.repeater.data.table.DataTable;
import org.apache.wicket.extensions.markup.html.repeater.data.table.IColumn;
import org.apache.wicket.extensions.markup.html.repeater.data.table.NoRecordsToolbar;

import java.util.List;

public class MultiSortableDataTable<T> extends DataTable<T, String> {
    /**
     * A generic data provider.
     */
    private final MultiSortableDataProvider<T> dataProvider;

    /**
     * Creates a data table with toolbars.
     *
     * @param id           ID of a data table
     * @param columns      list of columns
     * @param dataProvider provides data for a table
     */
    public MultiSortableDataTable(String id, List<IColumn<T, String>> columns,
                                  MultiSortableDataProvider<T> dataProvider) {
        super(id, columns, dataProvider, WebSession.get().getUser().getSettings().getRowsPerPage() * 2);
        this.dataProvider = dataProvider;
    }

    /**
     * Called when the DataTable is initialized.
     */
    @Override
    protected void onInitialize() {
        super.onInitialize();
        setOutputMarkupId(true);
        addTopToolbar(new NavigationToolbar(this));
        addTopToolbar(new MultiSortHeadersToolbar<>(this, dataProvider));
        addBottomToolbar(new NoRecordsToolbar(this));
    }
}
