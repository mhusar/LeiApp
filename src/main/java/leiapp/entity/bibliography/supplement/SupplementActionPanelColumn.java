package leiapp.entity.bibliography.supplement;

import leiapp.entity.bibliography.Bibliography;
import leiapp.entity.stamp.Stamp;
import leiapp.entity.stamp.StampEditPage;
import leiapp.ui.panel.FeedbackPanel;
import leiapp.ui.panel.ModalMessagePanel;
import org.apache.wicket.ajax.AjaxRequestTarget;
import org.apache.wicket.ajax.markup.html.AjaxLink;
import org.apache.wicket.extensions.markup.html.repeater.data.grid.ICellPopulator;
import org.apache.wicket.extensions.markup.html.repeater.data.table.AbstractColumn;
import org.apache.wicket.markup.html.link.Link;
import org.apache.wicket.markup.html.panel.Panel;
import org.apache.wicket.markup.repeater.Item;
import org.apache.wicket.model.IModel;
import org.apache.wicket.model.Model;

import java.util.List;

/**
 * A custom column with actions for supplements and a filter panel as filter.
 */
public class SupplementActionPanelColumn extends AbstractColumn<Supplement, String> {
    /**
     * Creates a column.
     *
     * @param displayModel title of the column
     */
    public SupplementActionPanelColumn(IModel<String> displayModel) {
        super(displayModel);
    }

    /**
     * Returns the CSS class of this type of column.
     *
     * @return A string representing a CSS class.
     */
    @Override
    public String getCssClass() {
        return "actionColumn w-20";
    }

    /**
     * Populates cell items with components.
     *
     * @param cellItem    cell item that is populated
     * @param componentId ID of the child component
     * @param rowModel    model of the row
     */
    @Override
    public void populateItem(Item<ICellPopulator<Supplement>> cellItem, String componentId,
                             IModel<Supplement> rowModel) {
        cellItem.add(new ActionPanel(componentId, rowModel));
    }

    /**
     * A panel with actions for supplement entities.
     */
    private static class ActionPanel extends Panel {
        /**
         * Creates an action panel.
         *
         * @param id    ID of the panel
         * @param model supplement model of a cell item
         */
        public ActionPanel(String id, final IModel<Supplement> model) {
            super(id, model);

            add(new Link<Void>("editLink") {
                @Override
                public void onClick() {
                    setResponsePage(new SupplementEditPage(model, getPage().getPageClass()));
                }
            });
            add(new AjaxLink<Void>("deleteLink") {
                @Override
                public void onClick(AjaxRequestTarget target) {
                    ModalMessagePanel supplementDeleteConfirmPanel = (ModalMessagePanel) getPage()
                            .get("supplementDeleteConfirmPanel");
                    SupplementService supplementService = new SupplementService();
                    Supplement supplement = model.getObject();
                    List<Bibliography> bibliographies = supplementService.getBibliographies(supplement);
                    List<Stamp> stamps = supplementService.getStamps(supplement);

                    if (bibliographies.size() == 0 && stamps.size() == 0) {
                        supplementDeleteConfirmPanel.show(target, Model.of(supplement));
                    } else {
                        FeedbackPanel feedbackPanel = (FeedbackPanel) getPage().get("feedbackPanel");

                        if (bibliographies.size() > 0) {
                            error(getString("SupplementActionPanelColumn.supplement-has-bibliography-objects"));
                        }

                        if (stamps.size() > 0) {
                            error(getString("SupplementActionPanelColumn.supplement-has-stamp-objects"));
                        }

                        target.add(feedbackPanel);
                    }
                }
            });
            add(new Link<Void>("editStampsLink") {
                @Override
                public void onClick() {
                    setResponsePage(new StampEditPage(model));
                }
            });
        }
    }
}