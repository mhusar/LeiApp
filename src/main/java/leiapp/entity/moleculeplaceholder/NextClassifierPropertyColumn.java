package leiapp.entity.moleculeplaceholder;

import leiapp.entity.moleculeplaceholder.classifier.MoleculeClassifier;
import leiapp.entity.moleculeplaceholder.classifier.MoleculeClassifierConverter;
import org.apache.wicket.extensions.markup.html.repeater.data.grid.ICellPopulator;
import org.apache.wicket.extensions.markup.html.repeater.data.table.PropertyColumn;
import org.apache.wicket.markup.html.form.TextField;
import org.apache.wicket.markup.html.panel.Panel;
import org.apache.wicket.markup.repeater.Item;
import org.apache.wicket.model.IModel;
import org.apache.wicket.model.Model;
import org.apache.wicket.model.PropertyModel;
import org.apache.wicket.util.convert.IConverter;

/**
 * A column to edit the next classifier.
 */
public class NextClassifierPropertyColumn extends PropertyColumn<MoleculePlaceholder, String> {
    /**
     * Creates a column to edit the next classifier.
     */
    public NextClassifierPropertyColumn() {
        super(Model.of("#"), "nextClassifier");
    }

    /**
     * Returns the CSS class of the column.
     *
     * @return A CSS class string.
     */
    @Override
    public String getCssClass() {
        return "column-1";
    }

    /**
     * Populates the current table cell item.
     *
     * @param item        item representing the current table cell being rendered
     * @param componentId id of the component used to render the cell
     * @param rowModel    model of the row item
     */
    @Override
    public void populateItem(Item<ICellPopulator<MoleculePlaceholder>> item, String componentId,
                             IModel<MoleculePlaceholder> rowModel) {
        item.add(new NextClassifierEditPanel(componentId, rowModel));
    }

    /**
     * A panel to edit the next classifier of a molecule.
     */
    private static class NextClassifierEditPanel extends Panel {
        /**
         * Creates a panel.
         *
         * @param id       component ID of the cell
         * @param rowModel row model
         */
        @SuppressWarnings("unchecked")
        public NextClassifierEditPanel(String id, IModel<MoleculePlaceholder> rowModel) {
            super(id, rowModel);

            TextField<MoleculeClassifier> moleculeClassifierTextField = new TextField<>("nextClassifier",
                    new PropertyModel<>(rowModel, "nextClassifier")) {
                @Override
                public <C> IConverter<C> getConverter(Class<C> type) {
                    return (IConverter<C>) new MoleculeClassifierConverter();
                }
            };
            add(moleculeClassifierTextField);
        }
    }
}
