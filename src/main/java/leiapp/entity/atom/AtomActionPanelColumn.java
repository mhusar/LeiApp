package leiapp.entity.atom;

import leiapp.ui.panel.ModalMessagePanel;
import leiapp.ui.panel.OffCanvasFormPanel;
import org.apache.wicket.ajax.AjaxRequestTarget;
import org.apache.wicket.ajax.markup.html.AjaxLink;
import org.apache.wicket.extensions.markup.html.repeater.data.grid.ICellPopulator;
import org.apache.wicket.extensions.markup.html.repeater.data.table.AbstractColumn;
import org.apache.wicket.markup.html.panel.Panel;
import org.apache.wicket.markup.repeater.Item;
import org.apache.wicket.model.CompoundPropertyModel;
import org.apache.wicket.model.IModel;

/**
 * A custom column with actions for atoms.
 */
public class AtomActionPanelColumn extends AbstractColumn<Atom, String> {
    /**
     * Creates a column.
     *
     * @param displayModel title of the column
     */
    public AtomActionPanelColumn(IModel<String> displayModel) {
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
    public void populateItem(Item<ICellPopulator<Atom>> cellItem, String componentId, IModel<Atom> rowModel) {
        cellItem.add(new ActionPanel(componentId, rowModel));
    }

    /**
     * A panel with actions for atom objects.
     */
    private static class ActionPanel extends Panel {
        /**
         * Creates an action panel.
         *
         * @param id    ID of the panel
         * @param model atom model of a cell item
         */
        public ActionPanel(String id, final IModel<Atom> model) {
            super(id, model);

            add(new AjaxLink<Void>("cloneLink") {
                @Override
                public void onClick(AjaxRequestTarget target) {
                    getPage().visitChildren(AtomEditPanel.class, (component, iVisit) -> {
                        OffCanvasFormPanel<Atom> panel = (AtomEditPanel) component;
                        panel.show(target, new CompoundPropertyModel<>(model.getObject().clone()));
                    });
                }
            });
            add(new AjaxLink<Void>("editLink") {
                @Override
                public void onClick(AjaxRequestTarget target) {
                    getPage().visitChildren(AtomEditPanel.class, (component, iVisit) -> {
                        OffCanvasFormPanel<Atom> panel = (AtomEditPanel) component;
                        panel.show(target, new CompoundPropertyModel<>(model.getObject()));
                    });
                }
            });
            add(new AjaxLink<Void>("deleteLink") {
                @Override
                public void onClick(AjaxRequestTarget target) {
                    getPage().visitChildren(AtomDeleteConfirmPanel.class, (component, iVisit) -> {
                        ModalMessagePanel panel = (ModalMessagePanel) component;
                        panel.show(target, model);
                    });
                }
            });
        }
    }
}