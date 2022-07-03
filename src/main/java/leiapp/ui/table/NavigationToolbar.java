package leiapp.ui.table;

import org.apache.wicket.AttributeModifier;
import org.apache.wicket.Component;
import org.apache.wicket.extensions.markup.html.repeater.data.table.AbstractToolbar;
import org.apache.wicket.extensions.markup.html.repeater.data.table.DataTable;
import org.apache.wicket.extensions.markup.html.repeater.data.table.NavigatorLabel;
import org.apache.wicket.markup.html.WebMarkupContainer;
import org.apache.wicket.model.IModel;

/**
 * A navigation toolbar for data tables.
 */
public class NavigationToolbar extends AbstractToolbar {
    /**
     * Creates a navigation toolbar.
     *
     * @param dataTable data table this toolbar will be attached to
     */
    public NavigationToolbar(final DataTable<?, ?> dataTable) {
        super(dataTable);

        WebMarkupContainer span = new WebMarkupContainer("span");
        IModel<String> colspan = () -> String.valueOf(dataTable.getColumns().size()).intern();

        add(span);
        span.add(AttributeModifier.replace("colspan", colspan));
        span.add(newPagingNavigator(dataTable));
        span.add(newNavigatorLabel(dataTable));
    }

    /**
     * Factory method used to create the paging navigator that will be used by the datatable.
     *
     * @param dataTable data table
     * @return Paging navigator that will be used to navigate the data table.
     */
    protected PagingNavigator newPagingNavigator(final DataTable<?, ?> dataTable) {
        return new PagingNavigator("navigator", dataTable);
    }

    /**
     * Factory method used to create the navigator label.
     *
     * @param dataTable data table
     * @return Navigator label that will be used to navigate the data table.
     */
    protected Component newNavigatorLabel(final DataTable<?, ?> dataTable) {
        return new NavigatorLabel("navigatorLabel", dataTable);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    protected void onConfigure() {
        super.onConfigure();
        setVisible(getTable().getPageCount() > 1);
    }
}
