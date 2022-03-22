package leiapp.ui.table;

import leiapp.data.GenericDataProvider;
import leiapp.util.Pair;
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
     * Creates a FilterPropertyChoicePanel.
     *
     * @param dataTable a data table
     */
    public FilterPropertyChoicePanel(GenericDataTable<T> dataTable) {
        super("filterPropertyChoicePanel");
        this.dataTable = dataTable;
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
                (GenericDataProvider<T>) dataTable.getDataProvider()));
        filterPropertyChoice.add(new FilterUpdatingBehavior<>(filterTextField, filterPropertyChoice, dataTable,
                (GenericDataProvider<T>) dataTable.getDataProvider()));

        add(filterTextField);
        add(filterPropertyChoice);
    }
}
