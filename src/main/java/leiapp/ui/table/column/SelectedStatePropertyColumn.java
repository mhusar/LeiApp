package leiapp.ui.table.column;

import org.apache.wicket.ajax.AjaxRequestTarget;
import org.apache.wicket.ajax.markup.html.form.AjaxCheckBox;
import org.apache.wicket.extensions.markup.html.repeater.data.grid.ICellPopulator;
import org.apache.wicket.extensions.markup.html.repeater.data.table.PropertyColumn;
import org.apache.wicket.markup.html.panel.Panel;
import org.apache.wicket.markup.repeater.Item;
import org.apache.wicket.model.IModel;
import org.apache.wicket.model.Model;
import org.apache.wicket.model.PropertyModel;

/**
 * A column for the selected state of an object.
 */
public class SelectedStatePropertyColumn<T> extends PropertyColumn<T, String> {
    /**
     * Creates a column to edit the selected state.
     */
    public SelectedStatePropertyColumn() {
        super(Model.of(""), "selected");
    }

    /**
     * Returns the CSS class of the column.
     *
     * @return A CSS class string.
     */
    @Override
    public String getCssClass() {
        return "column-0";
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
        item.add(new SelectedStateEditPanel(componentId, rowModel));
    }

    /**
     * A panel to edit the selected state of an object.
     */
    private class SelectedStateEditPanel extends Panel {
        /**
         * Creates a panel.
         *
         * @param id       component ID of the cell
         * @param rowModel row model
         */
        public SelectedStateEditPanel(String id, IModel<T> rowModel) {
            super(id, rowModel);
            add(new AjaxCheckBox("selected", new PropertyModel<>(rowModel, "selected")) {
                @Override
                protected void onUpdate(AjaxRequestTarget target) {
                }
            });
        }
    }
}
