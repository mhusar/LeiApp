package leiapp.entity.diaphasia;

import leiapp.ui.panel.ModalMessagePanel;
import org.apache.wicket.ajax.AjaxRequestTarget;
import org.apache.wicket.ajax.markup.html.AjaxLink;
import org.apache.wicket.extensions.markup.html.repeater.data.grid.ICellPopulator;
import org.apache.wicket.extensions.markup.html.repeater.data.table.AbstractColumn;
import org.apache.wicket.markup.html.link.Link;
import org.apache.wicket.markup.html.panel.Panel;
import org.apache.wicket.markup.repeater.Item;
import org.apache.wicket.model.IModel;

/**
 * A custom column with actions for diaphasia and a filter panel as filter.
 */
public class DiaphasiaActionPanelColumn extends AbstractColumn<Diaphasia, String> {
    /**
     * Creates a column.
     *
     * @param displayModel title of the column
     */
    public DiaphasiaActionPanelColumn(IModel<String> displayModel) {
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
    public void populateItem(Item<ICellPopulator<Diaphasia>> cellItem, String componentId, IModel<Diaphasia> rowModel) {
        cellItem.add(new ActionPanel(componentId, rowModel));
    }

    /**
     * A panel with actions for diaphasia objects.
     */
    private static class ActionPanel extends Panel {
        /**
         * Creates an action panel.
         *
         * @param id    ID of the panel
         * @param model diaphasia model of a cell item
         */
        public ActionPanel(String id, final IModel<Diaphasia> model) {
            super(id, model);

            add(new Link<Void>("editLink") {
                @Override
                public void onClick() {
                    setResponsePage(new DiaphasiaEditPage(model, getPage().getPageClass()));
                }
            });
            add(new AjaxLink<Void>("deleteLink") {
                @Override
                public void onClick(AjaxRequestTarget target) {
                    ModalMessagePanel DiaphasiaDeleteConfirmPanel = (ModalMessagePanel) getPage()
                            .get("diaphasiaDeleteConfirmPanel");

                    DiaphasiaDeleteConfirmPanel.show(target, model);
                }
            });
        }
    }
}