package leiapp.ui.table;

import org.apache.wicket.AttributeModifier;
import org.apache.wicket.extensions.markup.html.repeater.data.table.DataTable;
import org.apache.wicket.markup.html.WebMarkupContainer;

/**
 * A container for data table controls.
 */
public class ControlsContainer extends WebMarkupContainer {
    /**
     * A data table.
     */
    private final DataTable<?, ?> dataTable;

    /**
     * Creates a controls container.
     *
     * @param dataTable a data table
     */
    public ControlsContainer(DataTable<?, ?> dataTable) {
        super("container");
        this.dataTable = dataTable;
    }

    /**
     * Called when container is configured.
     */
    @Override
    protected void onConfigure() {
        super.onConfigure();

        if (dataTable.getPageCount() > 1) {
            add(AttributeModifier.remove("style"));
        } else {
            add(AttributeModifier.replace("style", "visibility: hidden"));
        }
    }
}
