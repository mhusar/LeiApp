package leiapp.ui.table.column;

import org.apache.wicket.extensions.markup.html.repeater.data.grid.ICellPopulator;
import org.apache.wicket.extensions.markup.html.repeater.data.table.PropertyColumn;
import org.apache.wicket.markup.ComponentTag;
import org.apache.wicket.markup.html.basic.Label;
import org.apache.wicket.markup.html.form.DropDownChoice;
import org.apache.wicket.markup.html.form.EnumChoiceRenderer;
import org.apache.wicket.markup.repeater.Item;
import org.apache.wicket.model.IModel;
import org.apache.wicket.model.PropertyModel;
import org.apache.wicket.model.ResourceModel;

import java.util.List;

/**
 * A property column for enums which may be filtered.
 *
 * @param <T> data type
 * @param <Y> choice type
 */
public class EnumFilterPropertyColumn<T, Y extends Enum<Y>> extends PropertyColumn<T, String> {
    /**
     * A list of choices.
     */
    private final IModel<? extends List<? extends Y>> choices;

    /**
     * The default choice.
     */
    private final IModel<Y> defaultChoice;

    /**
     * Creates a property column for enums which may be filtered.
     *
     * @param displayModel       display model
     * @param sortProperty       sort property
     * @param propertyExpression property expression
     * @param choices            a list of choices
     * @param defaultChoice      the default choice
     */
    public EnumFilterPropertyColumn(IModel<String> displayModel, String sortProperty, String propertyExpression,
                                    IModel<? extends List<? extends Y>> choices, IModel<Y> defaultChoice) {
        super(displayModel, sortProperty, propertyExpression);
        this.choices = choices;
        this.defaultChoice = defaultChoice;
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
        String className = defaultChoice.getObject().getClass().getSimpleName();
        String objectString = propertyModel.getObject().toString();
        ResourceModel resourceModel = new ResourceModel(String.format("%s.%s", className, objectString));
        Label label = new Label(componentId, resourceModel) {
            @Override
            protected void onComponentTag(ComponentTag tag) {
                super.onComponentTag(tag);
                tag.put("title", resourceModel.getObject());
            }
        };

        item.add(label);
    }

    /**
     * Creates a DropDownChoice using given choices as parameters.
     *
     * @param id id of the DropDownChoice
     * @return A DropDownChoice component.
     */
    public DropDownChoice<Y> createDropDownChoice(String id) {
        return new DropDownChoice<>(id, defaultChoice, choices, new EnumChoiceRenderer<>());
    }
}
