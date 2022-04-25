package leiapp.ui.table.column;

import org.apache.wicket.model.IModel;

import java.util.List;

/**
 * A property column for enums which may be filtered with a CSS class usually used to set the width of a column.
 *
 * @param <T> data type
 * @param <Y> choice type
 */
public class CssEnumFilterPropertyColumn<T, Y extends Enum<Y>> extends EnumFilterPropertyColumn<T, Y> {
    /**
     * A CSS class string.
     */
    private final String cssClass;

    /**
     * Creates a property column for enums which may be filtered.
     *
     * @param displayModel       display model
     * @param sortProperty       sort property
     * @param propertyExpression property expression
     * @param choices            a list of choices
     * @param defaultChoice      the default choice
     */
    public CssEnumFilterPropertyColumn(IModel<String> displayModel, String sortProperty, String propertyExpression,
                                       IModel<? extends List<? extends Y>> choices, IModel<Y> defaultChoice,
                                       String cssClass) {
        super(displayModel, sortProperty, propertyExpression, choices, defaultChoice);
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
}
