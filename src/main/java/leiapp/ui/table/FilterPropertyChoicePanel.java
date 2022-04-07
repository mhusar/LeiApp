package leiapp.ui.table;

import leiapp.data.GenericDataProvider;
import leiapp.util.Pair;
import org.apache.wicket.markup.html.WebMarkupContainer;
import org.apache.wicket.markup.html.form.DropDownChoice;
import org.apache.wicket.markup.html.form.TextField;
import org.apache.wicket.markup.html.panel.Panel;
import org.apache.wicket.model.Model;

/**
 * A panel with dropdown choices based on a list of data table columns.
 *
 * @param <T> data type
 */
public class FilterPropertyChoicePanel<T> extends Panel {
    /**
     * A data table.
     */
    private final GenericDataTable<T> dataTable;

    /**
     * A container with data table controls.
     */
    WebMarkupContainer container;

    /**
     * Creates a FilterPropertyChoicePanel.
     *
     * @param dataTable a data table
     * @param container a container with data table controls.
     */
    public FilterPropertyChoicePanel(GenericDataTable<T> dataTable, WebMarkupContainer container) {
        super("filterPropertyChoicePanel");
        this.dataTable = dataTable;
        this.container = container;
    }

    /**
     * Called when a FilterPropertyChoicePanel is initialized.
     */
    @Override
    protected void onInitialize() {
        super.onInitialize();
        TextField<String> filterTextField = new TextField<>("filterTextField", Model.of(""));
        DropDownChoice<Pair<String, String>> filterPropertyChoice = FilterPropertyChoiceBuilder
                .fromColumns(dataTable.getColumns());

        filterTextField.add(new FilterUpdatingBehavior<>(filterTextField, filterPropertyChoice, dataTable,
                (GenericDataProvider<T>) dataTable.getDataProvider(), container));
        filterPropertyChoice.add(new FilterUpdatingBehavior<>(filterTextField, filterPropertyChoice, dataTable,
                (GenericDataProvider<T>) dataTable.getDataProvider(), container));

        add(filterTextField);
        add(filterPropertyChoice);

        if (dataTable.getDataProvider().size() == 0) {
            filterTextField.setEnabled(false);
            filterPropertyChoice.setEnabled(false);
        }
    }
}
