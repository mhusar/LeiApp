package leiapp.ui.table;

import leiapp.data.GenericDataProvider;
import org.apache.wicket.ajax.AjaxChannel;
import org.apache.wicket.ajax.AjaxRequestTarget;
import org.apache.wicket.ajax.attributes.AjaxRequestAttributes;
import org.apache.wicket.ajax.attributes.ThrottlingSettings;
import org.apache.wicket.ajax.form.AjaxFormComponentUpdatingBehavior;
import org.apache.wicket.extensions.markup.html.repeater.data.table.IColumn;
import org.apache.wicket.extensions.markup.html.repeater.data.table.PropertyColumn;
import org.apache.wicket.markup.ComponentTag;
import org.apache.wicket.markup.html.WebMarkupContainer;
import org.apache.wicket.markup.html.form.TextField;
import org.apache.wicket.markup.html.list.ListItem;
import org.apache.wicket.markup.html.list.ListView;
import org.apache.wicket.markup.html.panel.Panel;
import org.apache.wicket.model.IModel;
import org.apache.wicket.model.Model;

import java.time.Duration;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;

/**
 * A panel for filtering multiple columns of a table.
 *
 * @param <T> data type
 */
public class FilterPanel<T> extends Panel {
    /**
     * Create a filter panel.
     *
     * @param dataTable    a data table
     * @param dataProvider a data provider
     * @param container    a container for data table controls
     */
    public FilterPanel(GenericDataTable<T> dataTable, GenericDataProvider<T> dataProvider,
                       WebMarkupContainer container) {
        super("filterPanel");

        IModel<List<IColumn<T, String>>> model = () -> new LinkedList<>(dataTable.getColumns());
        ListView<IColumn<T, String>> filters = new ListView<>("filters", model) {
            @Override
            protected void populateItem(ListItem<IColumn<T, String>> item) {
                item.setRenderBodyOnly(true);

                WebMarkupContainer cell = new WebMarkupContainer("cell") {
                    @Override
                    protected void onComponentTag(ComponentTag tag) {
                        super.onComponentTag(tag);

                        if (item.getModelObject() instanceof PropertyColumn) {
                            PropertyColumn<?, ?> propertyColumn = (PropertyColumn<?, ?>) item.getModelObject();
                            String cssClass = propertyColumn.getCssClass();

                            if (cssClass != null) {
                                tag.put("class", cssClass);
                            }
                        }
                    }
                };
                TextField<String> filterTextField = new TextField<>("filter", Model.of("")) {
                    @Override
                    protected void onComponentTag(ComponentTag tag) {
                        super.onComponentTag(tag);

                        if (item.getModelObject() instanceof PropertyColumn) {
                            PropertyColumn<?, ?> propertyColumn = (PropertyColumn<?, ?>) item.getModelObject();
                            IModel<String> displayModel = propertyColumn.getDisplayModel();
                            tag.put("placeholder", displayModel.getObject());
                        }
                    }
                };

                if (item.getModelObject() instanceof PropertyColumn) {
                    PropertyColumn<?, ?> propertyColumn = (PropertyColumn<?, ?>) item.getModelObject();
                    filterTextField.add(new FilterUpdatingBehavior<>(filterTextField,
                            propertyColumn.getPropertyExpression(), dataTable, dataProvider, container));
                } else {
                    filterTextField.setEnabled(false);
                    filterTextField.setVisible(false);
                }

                cell.add(filterTextField);
                item.add(cell);
            }
        };

        filters.setReuseItems(true);
        add(filters);
    }

    /**
     * A filter updating behavior for multiple properties of an object.
     *
     * @param <T> data type
     */
    private static class FilterUpdatingBehavior<T> extends AjaxFormComponentUpdatingBehavior {
        /**
         * The text field used as value filter component.
         */
        final TextField<String> filterTextField;

        /**
         * The filter property.
         */
        final String filterProperty;

        /**
         * Data table displaying filtered data.
         */
        final GenericDataTable<T> dataTable;

        /**
         * Data provider which delivers data for the table.
         */
        final GenericDataProvider<T> dataProvider;

        /**
         * A container with data table controls.
         */
        final WebMarkupContainer container;

        /**
         * Creates a behavior.
         *
         * @param filterTextField text field used a value filter component
         * @param filterProperty  the filter property
         * @param dataTable       data table displaying filtered data
         * @param dataProvider    data provider which delivers data for the table.
         * @param container       a container with data table controls
         */
        public FilterUpdatingBehavior(TextField<String> filterTextField,
                                      String filterProperty,
                                      GenericDataTable<T> dataTable, GenericDataProvider<T> dataProvider,
                                      WebMarkupContainer container) {
            super("input");
            this.filterTextField = filterTextField;
            this.filterProperty = filterProperty;
            this.dataTable = dataTable;
            this.dataProvider = dataProvider;
            this.container = container;
        }

        /**
         * Called when the text field content changes.
         *
         * @param target target that produces an Ajax response
         */
        @Override
        protected void onUpdate(AjaxRequestTarget target) {
            Map<String, String> filter = dataProvider.getFilter();

            if (filterTextField.getModelObject() != null && !filterTextField.getModelObject().isEmpty()) {
                filter.put(filterProperty, filterTextField.getModelObject());
            } else {
                filter.remove(filterProperty);
            }

            dataProvider.setFilter(filter);
            target.add(dataTable);
            target.add(container);
        }

        /**
         * Modifies Ajax request attributes.
         *
         * @param attributes Ajax request attributes
         */
        @Override
        protected void updateAjaxAttributes(AjaxRequestAttributes attributes) {
            super.updateAjaxAttributes(attributes);
            attributes.setChannel(new AjaxChannel(getComponent().getId(), AjaxChannel.Type.DROP));
            attributes.setThrottlingSettings(new ThrottlingSettings(Duration.ofMillis(200)));
        }
    }
}
