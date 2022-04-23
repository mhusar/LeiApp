package leiapp.ui.table.column;

import org.apache.wicket.extensions.markup.html.repeater.data.grid.ICellPopulator;
import org.apache.wicket.extensions.markup.html.repeater.data.table.PropertyColumn;
import org.apache.wicket.markup.ComponentTag;
import org.apache.wicket.markup.html.basic.Label;
import org.apache.wicket.markup.repeater.Item;
import org.apache.wicket.model.IModel;
import org.apache.wicket.model.PropertyModel;

/**
 * A PropertyColumn with a CSS class usually used to set the width of a column.
 *
 * @param <T> data type
 * @param <S> sort property type
 */
public class CssPropertyColumn<T, S> extends PropertyColumn<T, S> {
    /**
     * A CSS class string.
     */
    private final String cssClass;

    /**
     * Creates a CssPropertyColumn.
     *
     * @param displayModel       display model
     * @param sortProperty       sort property
     * @param propertyExpression property expression
     * @param cssClass           CSS class string
     */
    public CssPropertyColumn(IModel<String> displayModel, S sortProperty, String propertyExpression, String cssClass) {
        super(displayModel, sortProperty, propertyExpression);
        this.cssClass = cssClass;
    }

    /**
     * Returns a CSS class.
     *
     * @return A CSS class string.
     */
    @Override
    public String getCssClass() {
        return cssClass;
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
        PropertyModel<?> propertyModel = new PropertyModel<>(rowModel, getPropertyExpression());
        Label label = new Label(componentId, propertyModel) {
            @Override
            protected void onComponentTag(ComponentTag tag) {
                super.onComponentTag(tag);
                tag.put("title", String.valueOf(propertyModel.getObject()));
            }
        };

        item.add(label);
    }
}
