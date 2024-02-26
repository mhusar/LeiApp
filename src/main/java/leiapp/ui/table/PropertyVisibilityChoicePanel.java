package leiapp.ui.table;

import leiapp.ui.table.column.CheckBoxPropertyColumn;
import leiapp.ui.table.column.HideAblePropertyColumn;
import leiapp.ui.table.column.SelectedStatePropertyColumn;
import org.apache.wicket.Component;
import org.apache.wicket.MarkupContainer;
import org.apache.wicket.ajax.AjaxRequestTarget;
import org.apache.wicket.ajax.markup.html.form.AjaxCheckBox;
import org.apache.wicket.extensions.markup.html.repeater.data.table.DataTable;
import org.apache.wicket.extensions.markup.html.repeater.data.table.IColumn;
import org.apache.wicket.extensions.markup.html.repeater.data.table.PropertyColumn;
import org.apache.wicket.markup.html.WebMarkupContainer;
import org.apache.wicket.markup.html.basic.Label;
import org.apache.wicket.markup.html.form.CheckBox;
import org.apache.wicket.markup.html.panel.Panel;
import org.apache.wicket.markup.repeater.RepeatingView;
import org.apache.wicket.model.Model;

import java.util.*;

/**
 * A panel with dropdown choices based on a list of data table columns.
 *
 * @param <T> data type
 */
public class PropertyVisibilityChoicePanel<T> extends Panel {

    /**
     * A container with data table controls.
     */
    private final WebMarkupContainer container;

    /**
     * A data table.
     */
    private final DataTable<T, String> dataTable;

    /**
     * Creates a PropertyVisibilityChoicePanel.
     *
     * @param dataTable               a data table
     * @param container               a container with data table controls.
     */
    public PropertyVisibilityChoicePanel(DataTable<T, String> dataTable, WebMarkupContainer container) {
        super("propertyVisibilityChoicePanel");
        this.dataTable = dataTable;
        this.container = container;
    }

    /**
     * Called when a FilterPropertyChoicePanel is initialized.
     */
    @Override
    protected void onInitialize() {
        super.onInitialize();
        add(new PropertyView());
    }

    /**
     * A repeating view of properties.
     */
    private class PropertyView extends RepeatingView {

        /**
         * Creates a property view.
         */
        public PropertyView() {
            super("propertyView");

            Iterator<? extends Component> childIterator = childIterator();

            while (childIterator.hasNext()) {
                add(childIterator.next());
            }
        }

        /**
         * Returns an iterator for the collection of child components to be rendered.
         *
         * @return An iterator.
         */
        protected Iterator<? extends Component> childIterator() {
            List<MarkupContainer> components = new ArrayList<>();

            for (IColumn<T, String> column : dataTable.getColumns()) {
                if (column instanceof PropertyColumn) {
                    String displayObject = ((PropertyColumn<?, ?>) column).getDisplayModel().getObject();
                    MarkupContainer item = new WebMarkupContainer(newChildId());
                    Label label = new Label("label", displayObject);
                    CheckBox checkBox;

                    // ignore certain column types
                    if (column instanceof CheckBoxPropertyColumn || column instanceof SelectedStatePropertyColumn) {
                        continue;
                    }

                    if (column instanceof HideAblePropertyColumn) {
                        boolean visibility = ((HideAblePropertyColumn<?, ?>) column).getVisibility();
                        checkBox = new AjaxCheckBox("checkbox", new Model<>(visibility)) {
                            @Override
                            protected void onUpdate(AjaxRequestTarget target) {
                                ((HideAblePropertyColumn<?, ?>) column)
                                        .setVisibility((Boolean) getDefaultModelObject());
                                target.add(container);
                                target.add(dataTable);
                            }
                        };
                    } else {
                        checkBox = (CheckBox) new CheckBox("checkbox", new Model<>(Boolean.TRUE)).setEnabled(false);
                    }

                    item.add(label);
                    item.add(checkBox);
                    components.add(item);
                }
            }

            return components.iterator();
        }
    }
}
