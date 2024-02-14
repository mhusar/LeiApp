package leiapp.ui.table.column;

import org.apache.wicket.extensions.markup.html.repeater.data.table.PropertyColumn;
import org.apache.wicket.model.IModel;
import org.apache.wicket.model.Model;

/**
 * A hide-able property column.
 *
 * @param <T> object type
 * @param <S> sort property type
 */
public class HideAblePropertyColumn<T, S> extends PropertyColumn<T, S> {
    /**
     * A visibility model.
     */
    Model<Boolean> visibilityModel = new Model<>(Boolean.TRUE);

    /**
     * Creates a hide-able property column.
     *
     * @param displayModel       display model
     * @param sortProperty       sort property
     * @param propertyExpression property expression
     */
    public HideAblePropertyColumn(IModel<String> displayModel, S sortProperty, String propertyExpression) {
        super(displayModel, sortProperty, propertyExpression);
    }

    /**
     * Creates a hide-able property column.
     *
     * @param displayModel       display model
     * @param sortProperty       sort property
     * @param propertyExpression property expression
     * @param visibility         visibility of column
     */
    public HideAblePropertyColumn(IModel<String> displayModel, S sortProperty, String propertyExpression,
                                  Boolean visibility) {
        super(displayModel, sortProperty, propertyExpression);
        visibilityModel.setObject(visibility);
    }

    /**
     * Returns the visibility of a column.
     *
     * @return A boolean value.
     */
    public boolean getVisibility() {
        return visibilityModel.getObject();
    }

    /**
     * Sets the visibility of a column.
     *
     * @param visibility a boolean value
     */
    public void setVisibility(boolean visibility) {
        visibilityModel.setObject(visibility);
    }
}
