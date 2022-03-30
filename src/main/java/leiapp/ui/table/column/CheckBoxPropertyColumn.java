package leiapp.ui.table.column;

import org.apache.wicket.ajax.AjaxRequestTarget;
import org.apache.wicket.ajax.form.AjaxFormComponentUpdatingBehavior;
import org.apache.wicket.extensions.markup.html.repeater.data.grid.ICellPopulator;
import org.apache.wicket.extensions.markup.html.repeater.data.table.PropertyColumn;
import org.apache.wicket.markup.html.form.CheckBox;
import org.apache.wicket.markup.html.panel.Panel;
import org.apache.wicket.markup.repeater.Item;
import org.apache.wicket.model.IModel;
import org.apache.wicket.model.PropertyModel;

/**
 * A property column with a checkbox.
 *
 * @param <T> object type
 */
public abstract class CheckBoxPropertyColumn<T> extends PropertyColumn<T, String> {
    /**
     * Creates a CheckBoxPropertyColumn.
     *
     * @param displayModel       display model
     * @param sortProperty       sort property
     * @param propertyExpression property expression
     */
    public CheckBoxPropertyColumn(IModel<String> displayModel, String sortProperty, String propertyExpression) {
        super(displayModel, sortProperty, propertyExpression);
    }

    /**
     * Returns the CSS class of the column.
     *
     * @return A CSS class.
     */
    @Override
    public String getCssClass() {
        return "checkbox-column";
    }

    /**
     * Populates the current table cell item.
     *
     * @param item        item representing the current table cell being rendered
     * @param componentId id of the component used to render the cell
     * @param rowModel    model of the row item
     */
    @Override
    public void populateItem(Item<ICellPopulator<T>> item, String componentId, IModel<T> rowModel) {
        item.add(new CheckBoxPanel(componentId, rowModel));
    }

    /**
     * Called on update
     *
     * @param target   request target
     * @param rowModel row model
     */
    protected abstract void onUpdate(AjaxRequestTarget target, IModel<T> rowModel);

    /**
     * A panel with a checkbox.
     */
    private class CheckBoxPanel extends Panel {
        /**
         * Creates a CheckBoxPanel.
         *
         * @param id       component ID of the cell
         * @param rowModel row model
         */
        public CheckBoxPanel(String id, IModel<T> rowModel) {
            super(id, rowModel);

            CheckBox checkbox = new CheckBox("checkbox", new PropertyModel<>(rowModel, getPropertyExpression()));

            add(checkbox);
            checkbox.add(new AjaxFormComponentUpdatingBehavior("change") {
                @Override
                protected void onUpdate(AjaxRequestTarget target) {
                    CheckBoxPropertyColumn.this.onUpdate(target, rowModel);
                }
            });
        }
    }
}
