package leiapp.ui.table;

import leiapp.data.GenericDataProvider;
import leiapp.util.Pair;
import org.apache.wicket.ajax.AjaxChannel;
import org.apache.wicket.ajax.AjaxRequestTarget;
import org.apache.wicket.ajax.attributes.AjaxRequestAttributes;
import org.apache.wicket.ajax.attributes.ThrottlingSettings;
import org.apache.wicket.ajax.form.AjaxFormComponentUpdatingBehavior;
import org.apache.wicket.extensions.markup.html.repeater.data.table.DataTable;
import org.apache.wicket.markup.html.WebMarkupContainer;
import org.apache.wicket.markup.html.form.DropDownChoice;
import org.apache.wicket.markup.html.form.TextField;

import java.time.Duration;
import java.util.Map;

/**
 * Implementation of a form component updating behavior for a filter text field.
 */
public class FilterUpdatingBehavior<T> extends AjaxFormComponentUpdatingBehavior {
    /**
     * The text field used as value filter component.
     */
    final TextField<String> filterTextField;

    /**
     * The dropdown choice used as property filter component.
     */
    final DropDownChoice<Pair<String, String>> filterPropertyChoice;

    /**
     * Data table displaying filtered data.
     */
    final DataTable<T, String> dataTable;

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
     * @param filterTextField      text field used a value filter component
     * @param filterPropertyChoice dropdown choice used a property filter component
     * @param dataTable            data table displaying filtered data
     * @param dataProvider         data provider which delivers data for the table.
     * @param container            a container with data table controls
     */
    public FilterUpdatingBehavior(TextField<String> filterTextField,
                                  DropDownChoice<Pair<String, String>> filterPropertyChoice,
                                  DataTable<T, String> dataTable, GenericDataProvider<T> dataProvider,
                                  WebMarkupContainer container) {
        super("input");
        this.filterTextField = filterTextField;
        this.filterPropertyChoice = filterPropertyChoice;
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
        filter.clear();

        if (filterTextField.getModelObject() != null && !filterTextField.getModelObject().isEmpty()) {
            filter.put(filterPropertyChoice.getModelObject().getKey(), filterTextField.getModelObject());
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
