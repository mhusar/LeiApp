package leiapp.ui.table;

import leiapp.auth.WebSession;
import leiapp.data.SortableDataProvider;
import org.apache.wicket.extensions.markup.html.repeater.data.table.DataTable;
import org.apache.wicket.extensions.markup.html.repeater.data.table.HeadersToolbar;
import org.apache.wicket.extensions.markup.html.repeater.data.table.IColumn;
import org.apache.wicket.extensions.markup.html.repeater.data.table.NoRecordsToolbar;

import java.util.List;

/**
 * A custom data table with toolbars and data provider.
 *
 * @param <T> class type that is rendered
 */
public class GenericDataTable<T> extends DataTable<T, String> {
    /**
     * A generic data provider.
     */
    private final SortableDataProvider<T> dataProvider;

    /**
     * Creates a data table with toolbars.
     *
     * @param id           ID of a data table
     * @param columns      list of columns
     * @param dataProvider provides data for a table
     */
    public GenericDataTable(String id, List<IColumn<T, String>> columns, SortableDataProvider<T> dataProvider) {
        super(id, columns, dataProvider, WebSession.get().getUser().getSettings().getRowsPerPage());
        this.dataProvider = dataProvider;
    }

    /**
     * Called when the DataTable is initialized.
     */
    @Override
    protected void onInitialize() {
        super.onInitialize();
        setOutputMarkupId(true);
        addTopToolbar(new HeadersToolbar<>(this, dataProvider));
        addBottomToolbar(new NoRecordsToolbar(this));
    }
}
