package leiapp.entity.stamp;

import leiapp.entity.bibliography.supplement.Supplement;
import leiapp.ui.panel.ModalMessagePanel;
import org.apache.wicket.ajax.AjaxRequestTarget;
import org.apache.wicket.ajax.markup.html.AjaxLink;
import org.apache.wicket.extensions.markup.html.repeater.data.grid.ICellPopulator;
import org.apache.wicket.extensions.markup.html.repeater.data.table.AbstractColumn;
import org.apache.wicket.markup.html.panel.Panel;
import org.apache.wicket.markup.repeater.Item;
import org.apache.wicket.model.ChainingModel;
import org.apache.wicket.model.CompoundPropertyModel;
import org.apache.wicket.model.IModel;

/**
 * A custom column with actions for stamps and a filter panel as filter.
 */
public class StampActionPanelColumn extends AbstractColumn<Stamp, String> {
    /**
     * Model of the parent supplement model.
     */
    private final IModel<Supplement> supplementModel;

    /**
     * Creates a column.
     *
     * @param displayModel title of the column
     */
    public StampActionPanelColumn(IModel<String> displayModel, IModel<Supplement> supplementModel) {
        super(displayModel);
        this.supplementModel = supplementModel;
    }

    /**
     * Returns the CSS class of this type of column.
     *
     * @return A string representing a CSS class.
     */
    @Override
    public String getCssClass() {
        return "actionColumn";
    }

    /**
     * Populates cell items with components.
     *
     * @param cellItem    cell item that is populated
     * @param componentId ID of the child component
     * @param rowModel    model of the row
     */
    @Override
    public void populateItem(Item<ICellPopulator<Stamp>> cellItem, String componentId, IModel<Stamp> rowModel) {
        cellItem.add(new ActionPanel(componentId, rowModel));
    }

    /**
     * A panel with actions for stamps.
     */
    private class ActionPanel extends Panel {
        /**
         * Creates an action panel.
         *
         * @param id    ID of the panel
         * @param model stamp model of a cell item
         */
        public ActionPanel(String id, final IModel<Stamp> model) {
            super(id, model);

            add(new AjaxLink<Void>("editLink") {
                @Override
                public void onClick(AjaxRequestTarget target) {
                    StampEditPanel stampEditPanel = (StampEditPanel) getPage().get("stampEditPanel");
                    CompoundPropertyModel<Stamp> propertyModel = new CompoundPropertyModel<>(model.getObject()) {
                        @Override
                        public IModel<?> getChainedModel() {
                            return StampActionPanelColumn.this.supplementModel;
                        }
                    };

                    stampEditPanel.show(target, propertyModel);
                }
            });
            add(new AjaxLink<Void>("deleteLink") {
                @Override
                public void onClick(AjaxRequestTarget target) {
                    ModalMessagePanel stampDeleteConfirmPanel = (ModalMessagePanel) getPage()
                            .get("stampDeleteConfirmPanel");
                    CompoundPropertyModel<Stamp> propertyModel = new CompoundPropertyModel<>(model.getObject()) {
                        @Override
                        public IModel<?> getChainedModel() {
                            return StampActionPanelColumn.this.supplementModel;
                        }
                    };

                    stampDeleteConfirmPanel.show(target, propertyModel);
                }
            });
        }
    }
}