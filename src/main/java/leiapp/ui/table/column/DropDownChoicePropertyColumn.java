package leiapp.ui.table.column;

import org.apache.wicket.ajax.AjaxRequestTarget;
import org.apache.wicket.ajax.form.AjaxFormComponentUpdatingBehavior;
import org.apache.wicket.extensions.markup.html.repeater.data.grid.ICellPopulator;
import org.apache.wicket.markup.html.form.DropDownChoice;
import org.apache.wicket.markup.html.form.IChoiceRenderer;
import org.apache.wicket.markup.html.panel.Panel;
import org.apache.wicket.markup.repeater.Item;
import org.apache.wicket.model.IModel;
import org.apache.wicket.model.PropertyModel;

import java.util.List;

/**
 * A property column with a drop-down choice.
 *
 * @param <T> object type
 * @param <Y> property object type
 */
public abstract class DropDownChoicePropertyColumn<T, Y> extends HideAblePropertyColumn<T, String> {
    /**
     * Model of the row.
     */
    private IModel<T> rowModel;

    /**
     * Creates a DropDownChoicePropertyColumn.
     *
     * @param displayModel       display model
     * @param sortProperty       sort property
     * @param propertyExpression property expression
     */
    public DropDownChoicePropertyColumn(IModel<String> displayModel, String sortProperty, String propertyExpression) {
        super(displayModel, sortProperty, propertyExpression);
    }

    /**
     * Creates a DropDownChoicePropertyColumn.
     *
     * @param displayModel       display model
     * @param sortProperty       sort property
     * @param propertyExpression property expression
     * @param visibility         visibility of column
     */
    public DropDownChoicePropertyColumn(IModel<String> displayModel, String sortProperty, String propertyExpression,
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
            return "drop-down-choice-column";
        } else {
            return "drop-down-choice-column hidden";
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
        this.rowModel = rowModel;
        item.add(new DropDownChoicePanel(componentId, rowModel));
    }

    /**
     * Returns a list of choices.
     *
     * @return List of choices.
     */
    protected abstract List<Y> getChoices();

    /**
     * Returns a renderer for choices.
     *
     * @return A renderer.
     */
    protected abstract IChoiceRenderer<Y> getRenderer();

    /**
     * Returns the model of the row.
     *
     * @return Model of the row.
     */
    protected IModel<T> getRowModel() {
        return rowModel;
    }

    /**
     * Called on update.
     *
     * @param target   request target
     * @param rowModel row model
     */
    protected abstract void onUpdate(AjaxRequestTarget target, IModel<T> rowModel);

    /**
     * A panel with a drop-down choice.
     */
    private class DropDownChoicePanel extends Panel {
        /**
         * Creates a DropDownChoicePanel.
         *
         * @param id       component ID of the cell
         * @param rowModel row model
         */
        public DropDownChoicePanel(String id, IModel<T> rowModel) {
            super(id, rowModel);

            PropertyModel<Y> propertyModel = new PropertyModel<>(rowModel, getPropertyExpression());
            DropDownChoice<Y> dropDownChoice = new DropDownChoice<>("choice", propertyModel, getChoices(),
                    getRenderer());

            if (getChoices().size() < 2) {
                dropDownChoice.setEnabled(false);
            }

            add(dropDownChoice);
            dropDownChoice.add(new AjaxFormComponentUpdatingBehavior("change") {
                @Override
                protected void onUpdate(AjaxRequestTarget target) {
                    DropDownChoicePropertyColumn.this.onUpdate(target, rowModel);
                }
            });
        }
    }
}
