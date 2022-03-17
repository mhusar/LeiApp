package leiapp.ui.table;

import leiapp.data.GenericDataProvider;
import org.apache.wicket.AttributeModifier;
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
     * Default rows per page.
     */
    private static final long DEFAULT_ROWS_PER_PAGE = 12;

    /**
     * Creates a data table with toolbars.
     *
     * @param id           ID of a data table
     * @param columns      list of columns
     * @param dataProvider provides data for a table
     */
    public GenericDataTable(String id, List<IColumn<T, String>> columns, GenericDataProvider<T> dataProvider) {
        super(id, columns, dataProvider, DEFAULT_ROWS_PER_PAGE);
        createTable(dataProvider);
    }

    /**
     * Builds a new data table with toolbars.
     *
     * @param dataProvider provides data for a table
     */
    private void createTable(GenericDataProvider<T> dataProvider) {
        setOutputMarkupId(true);
        add(AttributeModifier.append("class", "table table-hover table-striped"));
        addTopToolbar(new NavigationToolbar<>(this));
        addTopToolbar(new HeadersToolbar<>(this, dataProvider));
        addBottomToolbar(new NoRecordsToolbar(this));
    }
}
