package leiapp.ui.table;

import leiapp.data.GenericDataProvider;
import leiapp.ui.table.column.EnumFilterPropertyColumn;
import org.apache.wicket.ajax.AjaxChannel;
import org.apache.wicket.ajax.AjaxRequestTarget;
import org.apache.wicket.ajax.attributes.AjaxRequestAttributes;
import org.apache.wicket.ajax.attributes.ThrottlingSettings;
import org.apache.wicket.ajax.form.AjaxFormComponentUpdatingBehavior;
import org.apache.wicket.ajax.markup.html.AjaxLink;
import org.apache.wicket.extensions.markup.html.repeater.data.table.AbstractColumn;
import org.apache.wicket.extensions.markup.html.repeater.data.table.IColumn;
import org.apache.wicket.extensions.markup.html.repeater.data.table.PropertyColumn;
import org.apache.wicket.markup.ComponentTag;
import org.apache.wicket.markup.html.WebMarkupContainer;
import org.apache.wicket.markup.html.form.DropDownChoice;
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

                WebMarkupContainer cell = createCell(item);
                TextField<String> filterTextField = createFilterTextField(item);
                DropDownChoice<?> filterDropDownChoice = createFilterDropDownChoice(item);
                AjaxLink<Void> clearButton = createClearButton();

                if (item.getModelObject() instanceof EnumFilterPropertyColumn) {
                    EnumFilterPropertyColumn<?, ?> propertyColumn = (EnumFilterPropertyColumn<?, ?>)
                            item.getModelObject();
                    FilterUpdatingBehavior<T> behavior = new FilterUpdatingBehavior<>(filterDropDownChoice,
                            propertyColumn.getPropertyExpression(), dataTable, dataProvider, container);

                    filterDropDownChoice.add(behavior);
                    filterTextField.setEnabled(false).setVisible(false);
                    clearButton.setEnabled(false).setVisible(false);
                } else if (item.getModelObject() instanceof PropertyColumn) {
                    PropertyColumn<?, ?> propertyColumn = (PropertyColumn<?, ?>) item.getModelObject();
                    FilterUpdatingBehavior<T> behavior = new FilterUpdatingBehavior<>(filterTextField,
                            propertyColumn.getPropertyExpression(), dataTable, dataProvider, container);

                    filterTextField.add(behavior);
                    filterDropDownChoice.setEnabled(false).setVisible(false);
                    clearButton.setEnabled(false).setVisible(false);
                } else if (item.getModelObject() instanceof ClearButtonColumn) {
                    filterTextField.setEnabled(false).setVisible(false);
                    filterDropDownChoice.setEnabled(false).setVisible(false);
                } else {
                    filterTextField.setEnabled(false).setVisible(false);
                    filterDropDownChoice.setEnabled(false).setVisible(false);
                    clearButton.setEnabled(false).setVisible(false);
                }

                cell.add(filterTextField.setOutputMarkupId(true));
                cell.add(filterDropDownChoice);
                cell.add(clearButton);
                item.add(cell);
            }
        };

        filters.setReuseItems(true);
        add(filters);
    }

    /**
     * Creates a table cell of the filter panel.
     *
     * @param item a list item
     * @return A table cell.
     */
    private WebMarkupContainer createCell(ListItem<IColumn<T, String>> item) {
        return new WebMarkupContainer("cell") {
            @Override
            protected void onComponentTag(ComponentTag tag) {
                super.onComponentTag(tag);

                if (item.getModelObject() instanceof AbstractColumn) {
                    AbstractColumn<?, ?> propertyColumn = (AbstractColumn<?, ?>) item.getModelObject();
                    String cssClass = propertyColumn.getCssClass();

                    if (cssClass != null) {
                        tag.put("class", cssClass);
                    }
                }
            }
        };
    }

    /**
     * Creates a text field for filtering.
     *
     * @param item a list item
     * @return A text field.
     */
    private TextField<String> createFilterTextField(ListItem<IColumn<T, String>> item) {
        return new TextField<>("textFilter", Model.of("")) {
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
    }

    /**
     * Creates a drop-down choice for filtering.
     *
     * @param item a list item
     * @return A drop-down choice.
     */
    private DropDownChoice<?> createFilterDropDownChoice(ListItem<IColumn<T, String>> item) {
        DropDownChoice<?> filterDropDownChoice;

        if (item.getModelObject() instanceof EnumFilterPropertyColumn) {
            EnumFilterPropertyColumn<?, ?> propertyColumn = (EnumFilterPropertyColumn<?, ?>)
                    item.getModelObject();

            filterDropDownChoice = propertyColumn.createDropDownChoice("selectFilter");
        } else {
            filterDropDownChoice = new DropDownChoice<>("selectFilter");
        }

        return filterDropDownChoice;
    }

    /**
     * Creates a clear button
     *
     * @return A button.
     */
    private AjaxLink<Void> createClearButton() {
        return new AjaxLink<>("clearButton") {
            @Override
            public void onClick(AjaxRequestTarget target) {
                clear(target);
            }
        };
    }

    /**
     * Clears all filter text fields.
     *
     * @param target request target
     */
    @SuppressWarnings("unchecked")
    private void clear(AjaxRequestTarget target) {
        visitChildren(TextField.class, (component, iVisit) -> {
            TextField<String> textField = (TextField<String>) component;

            textField.clearInput();
            textField.setModelObject(null);
            target.add(textField);

            textField.getBehaviors().forEach(behavior -> {
                if (behavior instanceof FilterUpdatingBehavior) {
                    ((FilterUpdatingBehavior<?>) behavior).onUpdate(target);
                }
            });
        });
    }

    /**
     * An interface to mark a column to have a clear button.
     */
    public interface ClearButtonColumn {
    }

    /**
     * A filter updating behavior for multiple properties of an object.
     *
     * @param <T> data type
     */
    private static class FilterUpdatingBehavior<T> extends AjaxFormComponentUpdatingBehavior {
        /**
         * Drop-down choice used as filter component.
         */
        DropDownChoice<?> dropDownChoice;

        /**
         * The text field used as filter component.
         */
        TextField<String> filterTextField;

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
         * @param dropDownChoice  drop-down choice used as filter component
         * @param filterProperty  the filter property
         * @param dataTable       data table displaying filtered data
         * @param dataProvider    data provider which delivers data for the table.
         * @param container       a container with data table controls
         */
        public FilterUpdatingBehavior(DropDownChoice<?> dropDownChoice,
                                      String filterProperty,
                                      GenericDataTable<T> dataTable, GenericDataProvider<T> dataProvider,
                                      WebMarkupContainer container) {
            super("change");
            this.dropDownChoice = dropDownChoice;
            this.filterProperty = filterProperty;
            this.dataTable = dataTable;
            this.dataProvider = dataProvider;
            this.container = container;
        }

        /**
         * Creates a behavior.
         *
         * @param filterTextField text field used as filter component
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
            Map<String, Object> filter = dataProvider.getFilter();

            if (dropDownChoice != null) {
                if (dropDownChoice.getModelObject() != null) {
                    if (dropDownChoice.getModelObject().toString().equals("NONE")) {
                        filter.remove(filterProperty);
                    } else {
                        filter.put(filterProperty, dropDownChoice.getModelObject());
                    }
                } else {
                    filter.remove(filterProperty);
                }
            }

            if (filterTextField != null) {
                if (filterTextField.getModelObject() != null && !filterTextField.getModelObject().isEmpty()) {
                    filter.put(filterProperty, filterTextField.getModelObject());
                } else {
                    filter.remove(filterProperty);
                }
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
