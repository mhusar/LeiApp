package leiapp.entity.author;

import leiapp.entity.author.authorname.AuthorNameEditPage;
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
 * A custom column with actions for authors and a filter panel as filter.
 */
public class AuthorActionPanelColumn extends AbstractColumn<Author, String> {
    /**
     * Creates a column.
     *
     * @param displayModel title of the column
     */
    public AuthorActionPanelColumn(IModel<String> displayModel) {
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
    public void populateItem(Item<ICellPopulator<Author>> cellItem, String componentId, IModel<Author> rowModel) {
        cellItem.add(new ActionPanel(componentId, rowModel));
    }

    /**
     * A panel with actions for author objects.
     */
    private static class ActionPanel extends Panel {
        /**
         * Creates an action panel.
         *
         * @param id    ID of the panel
         * @param model author model of a cell item
         */
        public ActionPanel(String id, final IModel<Author> model) {
            super(id, model);

            add(new Link<Void>("editLink") {
                @Override
                public void onClick() {
                    setResponsePage(new AuthorEditPage(model, getPage().getPageClass()));
                }
            });
            add(new AjaxLink<Void>("deleteLink") {
                @Override
                public void onClick(AjaxRequestTarget target) {
                    ModalMessagePanel authorDeleteConfirmPanel = (ModalMessagePanel) getPage()
                            .get("authorDeleteConfirmPanel");

                    authorDeleteConfirmPanel.show(target, model);
                }
            });
            add(new Link<Void>("editAuthorNamesLink") {
                @Override
                public void onClick() {
                    setResponsePage(new AuthorNameEditPage(model));
                }
            });
        }
    }
}