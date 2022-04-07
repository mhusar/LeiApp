package leiapp.ui.table;

import org.apache.wicket.markup.html.WebMarkupContainer;

/**
 * A container for data table controls.
 */
public class ControlsContainer extends WebMarkupContainer {
    /**
     * Creates a controls container.
     *
     * @param dataTable a data table
     */
    public ControlsContainer(GenericDataTable<?> dataTable) {
        super("container");

        if (dataTable.getPageCount() < 2) {
            setVisible(false);
        }
    }
}
