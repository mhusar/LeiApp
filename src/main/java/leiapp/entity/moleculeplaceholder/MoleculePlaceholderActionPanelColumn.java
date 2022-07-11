package leiapp.entity.moleculeplaceholder;

import leiapp.ui.panel.ModalFormPanel;
import leiapp.ui.panel.ModalMessagePanel;
import org.apache.wicket.ajax.AjaxRequestTarget;
import org.apache.wicket.ajax.markup.html.AjaxLink;
import org.apache.wicket.extensions.markup.html.repeater.data.grid.ICellPopulator;
import org.apache.wicket.extensions.markup.html.repeater.data.table.AbstractColumn;
import org.apache.wicket.markup.html.panel.Panel;
import org.apache.wicket.markup.repeater.Item;
import org.apache.wicket.model.CompoundPropertyModel;
import org.apache.wicket.model.IModel;

/**
 * A custom column with actions for molecule placeholders and a filter panel as filter.
 */
public class MoleculePlaceholderActionPanelColumn extends AbstractColumn<MoleculePlaceholder, String> {
    /**
     * Creates a column.
     *
     * @param displayModel title of the column
     */
    public MoleculePlaceholderActionPanelColumn(IModel<String> displayModel) {
        super(displayModel);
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
    public void populateItem(Item<ICellPopulator<MoleculePlaceholder>> cellItem, String componentId,
                             IModel<MoleculePlaceholder> rowModel) {
        cellItem.add(new ActionPanel(componentId, rowModel));
    }

    /**
     * A panel with actions for molecule placeholder objects.
     */
    private static class ActionPanel extends Panel {
        /**
         * Creates an action panel.
         *
         * @param id    ID of the panel
         * @param model molecule placeholder model of a cell item
         */
        public ActionPanel(String id, final IModel<MoleculePlaceholder> model) {
            super(id, model);

            add(new AjaxLink<Void>("editLink") {
                @Override
                public void onClick(AjaxRequestTarget target) {
                    getPage().visitChildren(MoleculePlaceholderEditPanel.class, (component, iVisit) -> {
                        ModalFormPanel<MoleculePlaceholder> panel = (MoleculePlaceholderEditPanel) component;
                        panel.show(target, new CompoundPropertyModel<>(model.getObject()));
                    });
                }
            });
            add(new AjaxLink<Void>("deleteLink") {
                @Override
                public void onClick(AjaxRequestTarget target) {
                    getPage().visitChildren(MoleculePlaceholderDeleteConfirmPanel.class, (component, iVisit) -> {
                        ModalMessagePanel panel = (ModalMessagePanel) component;
                        panel.show(target, model);
                    });
                }
            });
        }
    }
}