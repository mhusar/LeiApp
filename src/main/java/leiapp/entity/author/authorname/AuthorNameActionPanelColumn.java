package leiapp.entity.author.authorname;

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
 * A custom column with actions for author names and a filter panel as filter.
 */
public class AuthorNameActionPanelColumn extends AbstractColumn<AuthorName, String> {
    /**
     * Creates a column.
     *
     * @param displayModel title of the column
     */
    public AuthorNameActionPanelColumn(IModel<String> displayModel) {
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
    public void populateItem(Item<ICellPopulator<AuthorName>> cellItem, String componentId,
                             IModel<AuthorName> rowModel) {
        cellItem.add(new ActionPanel(componentId, rowModel));
    }

    /**
     * A panel with actions for author name objects.
     */
    private static class ActionPanel extends Panel {
        /**
         * Creates an action panel.
         *
         * @param id    ID of the panel
         * @param model author name model of a cell item
         */
        public ActionPanel(String id, final IModel<AuthorName> model) {
            super(id, model);

            add(new AjaxLink<Void>("editLink") {
                @Override
                public void onClick(AjaxRequestTarget target) {
                    AuthorNameEditPanel authorNameEditPanel = (AuthorNameEditPanel) getPage()
                            .get("authorNameEditPanel");

                    authorNameEditPanel.show(target, new CompoundPropertyModel<>(model.getObject()));
                }
            });
            add(new AjaxLink<Void>("deleteLink") {
                @Override
                public void onClick(AjaxRequestTarget target) {
                    ModalMessagePanel authorNameDeleteConfirmPanel = (ModalMessagePanel) getPage()
                            .get("authorNameDeleteConfirmPanel");

                    authorNameDeleteConfirmPanel.show(target, model);
                }
            });
        }
    }
}