package leiapp.ui.table;

import leiapp.ui.table.column.CheckBoxPropertyColumn;
import leiapp.ui.table.column.SelectedStatePropertyColumn;
import leiapp.util.Pair;
import org.apache.wicket.extensions.markup.html.repeater.data.table.IColumn;
import org.apache.wicket.extensions.markup.html.repeater.data.table.PropertyColumn;
import org.apache.wicket.markup.html.form.DropDownChoice;
import org.apache.wicket.markup.html.form.IChoiceRenderer;
import org.apache.wicket.model.IModel;
import org.apache.wicket.model.Model;

import java.util.ArrayList;
import java.util.List;

/**
 * A builder class for dropdown choices based on a list of data table columns.
 */
public class FilterPropertyChoiceBuilder {
    /**
     * Creates a list of choices based a list of columns.
     *
     * @param columns list of columns
     * @param <T>     class of entity used in columns
     * @return A list of choices.
     */
    public static <T> List<Pair<String, String>> getChoices(List<? extends IColumn<T, String>> columns) {
        List<Pair<String, String>> choices = new ArrayList<>();

        for (IColumn<T, String> column : columns) {
            if (column instanceof PropertyColumn) {
                String sortProperty = column.getSortProperty();
                String displayObject = ((PropertyColumn<?, ?>) column).getDisplayModel().getObject();
                Pair<String, String> entry = new Pair<>(sortProperty, displayObject);

                choices.add(entry);
            }
        }

        return choices;
    }

    /**
     * Creates a default model based on a list of columns.
     *
     * @param columns list of columns
     * @param <T>     class of entity used in columns
     * @return The default model for a choice.
     */
    public static <T> IModel<Pair<String, String>> getModel(List<? extends IColumn<T, String>> columns) {
        String sortProperty = columns.get(0).getSortProperty();
        String displayObject = ((PropertyColumn<?, ?>) columns.get(0)).getDisplayModel().getObject();
        Pair<String, String> entry = new Pair<>(sortProperty, displayObject);

        return new Model<>(entry);
    }

    /**
     * Creates a dropdown choice from a list of data table columns.
     *
     * @param columns list of columns
     * @return A DropDownChoice component.
     */
    public static <T> DropDownChoice<Pair<String, String>> fromColumns(List<? extends IColumn<T, String>> columns) {
        List<IColumn<T, String>> filteredColumns = new ArrayList<>();

        for (IColumn<T, String> column : columns) {
            // ignore certain column types
            if (!(column instanceof CheckBoxPropertyColumn || column instanceof SelectedStatePropertyColumn)) {
                filteredColumns.add(column);
            }
        }

        return new DropDownChoice<>("filterPropertyChoice", getModel(filteredColumns), getChoices(filteredColumns),
                new ColumnRenderer());
    }

    /**
     * A IColumnRenderer for pairs of column titles (sort property/display value).
     */
    public static class ColumnRenderer implements IChoiceRenderer<Pair<String, String>> {
        /**
         * Returns a display value for a object.
         *
         * @param object a Pair object
         * @return A display value.
         */
        @Override
        public Object getDisplayValue(Pair<String, String> object) {
            return object.getValue();
        }

        /**
         * Returns an ID value for a object.
         *
         * @param object a Pair object
         * @param index  index in dropdown choice
         * @return An ID value.
         */
        @Override
        public String getIdValue(Pair<String, String> object, int index) {
            return object.getKey();
        }

        /**
         * Returns a pair object from a list of choices for an ID.
         *
         * @param id      ID of the object
         * @param choices a list of choices
         * @return A pair object.
         */
        @Override
        public Pair<String, String> getObject(String id,
                                              IModel<? extends List<? extends Pair<String, String>>> choices) {
            for (Pair<String, String> object : choices.getObject()) {
                if (id.equals(object.getKey())) {
                    return object;
                }
            }

            return null;
        }
    }
}
