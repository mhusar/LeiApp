package leiapp.ui.table.column;

import org.apache.wicket.ajax.AjaxRequestTarget;
import org.apache.wicket.ajax.form.AjaxFormComponentUpdatingBehavior;
import org.apache.wicket.extensions.markup.html.repeater.data.grid.ICellPopulator;
import org.apache.wicket.markup.html.form.TextField;
import org.apache.wicket.markup.html.panel.Panel;
import org.apache.wicket.markup.repeater.Item;
import org.apache.wicket.model.IModel;
import org.apache.wicket.model.PropertyModel;

/**
 * A property column with a text field.
 *
 * @param <T> object type
 */
public abstract class TextFieldPropertyColumn<T> extends HideAblePropertyColumn<T, String> {
    /**
     * Creates a TextFieldPropertyColumn.
     *
     * @param displayModel       display model
     * @param sortProperty       sort property
     * @param propertyExpression property expression
     */
    public TextFieldPropertyColumn(IModel<String> displayModel, String sortProperty, String propertyExpression) {
        super(displayModel, sortProperty, propertyExpression);
    }

    /**
     * Creates a TextFieldPropertyColumn.
     *
     * @param displayModel       display model
     * @param sortProperty       sort property
     * @param propertyExpression property expression
     * @param visibility         visibility of column
     */
    public TextFieldPropertyColumn(IModel<String> displayModel, String sortProperty, String propertyExpression,
                                   Boolean visibility) {
        super(displayModel, sortProperty, propertyExpression, visibility);
    }

    /**
     * Returns the CSS class of the column.
     *
     * @return A CSS class.
     */
    @Override
    public String getCssClass() {
        if (getVisibility()) {
            return "text-field-column";
        } else {
            return "text-field-column hidden";
        }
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
        item.add(new TextFieldPanel(componentId, rowModel));
    }

    /**
     * Called on update
     *
     * @param target   request target
     * @param rowModel row model
     */
    protected abstract void onUpdate(AjaxRequestTarget target, IModel<T> rowModel);

    /**
     * A panel with a text field.
     */
    private class TextFieldPanel extends Panel {
        /**
         * Creates a TextFieldPanel.
         *
         * @param id       component ID of the cell
         * @param rowModel row model
         */
        public TextFieldPanel(String id, IModel<T> rowModel) {
            super(id, rowModel);

            PropertyModel<String> propertyModel = new PropertyModel<>(rowModel, getPropertyExpression());
            TextField<String> textField = new TextField<>("text", propertyModel);

            add(textField);
            textField.add(new AjaxFormComponentUpdatingBehavior("change") {
                @Override
                protected void onUpdate(AjaxRequestTarget target) {
                    TextFieldPropertyColumn.this.onUpdate(target, rowModel);
                }
            });
        }
    }
}
