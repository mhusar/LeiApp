package leiapp.entity.geography;

import leiapp.entity.atom.Atom;
import org.apache.wicket.extensions.markup.html.repeater.data.grid.ICellPopulator;
import org.apache.wicket.extensions.markup.html.repeater.data.table.IColumn;
import org.apache.wicket.extensions.markup.html.repeater.data.table.PropertyColumn;
import org.apache.wicket.markup.html.basic.Label;
import org.apache.wicket.markup.html.panel.Panel;
import org.apache.wicket.markup.repeater.Item;
import org.apache.wicket.model.IModel;

/**
 * A column for displaying a label for a language geography object.
 */
public class LangGeoPropertyColumn extends PropertyColumn<Atom, String> implements IColumn<Atom, String> {
    /**
     * Creates a property column.
     *
     * @param displayModel       display model
     * @param sortProperty       sort property
     * @param propertyExpression property expression
     */
    public LangGeoPropertyColumn(IModel<String> displayModel, String sortProperty, String propertyExpression) {
        super(displayModel, sortProperty, propertyExpression);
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
        cellItem.add(new LangGeoPanel(componentId, rowModel));
    }

    /**
     * A panel for displaying a label for a language geography object.
     */
    private static class LangGeoPanel extends Panel {
        /**
         * Creates a panel
         *
         * @param id    ID of the panel
         * @param model model of the panel
         */
        public LangGeoPanel(String id, IModel<Atom> model) {
            super(id);
            String labelString = "";

            if (model.getObject().getLangGeo() != null) {
                LangGeo langGeo = model.getObject().getLangGeo();
                labelString = langGeo.getArea();

                if (langGeo.getPoint() != null) {
                    labelString += " (" + langGeo.getPoint() + ")";
                }
            }

            add(new Label("label", labelString));
        }
    }
}
