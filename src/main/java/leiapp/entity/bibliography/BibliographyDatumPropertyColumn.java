package leiapp.entity.bibliography;

import leiapp.entity.atom.Atom;
import leiapp.entity.atom.EditableAtomIndexPanel;
import leiapp.entity.bibliography.composite.BibliographySearchPanel2;
import leiapp.entity.bibliography.composite.CompositeBibliography;
import leiapp.ui.table.column.HideAblePropertyColumn;
import org.apache.wicket.ajax.AjaxRequestTarget;
import org.apache.wicket.ajax.markup.html.AjaxLink;
import org.apache.wicket.extensions.markup.html.repeater.data.grid.ICellPopulator;
import org.apache.wicket.markup.html.panel.Panel;
import org.apache.wicket.markup.repeater.Item;
import org.apache.wicket.model.CompoundPropertyModel;
import org.apache.wicket.model.IModel;
import org.apache.wicket.model.PropertyModel;

/**
 * A property column with a bibliography datum auto-complete text field.
 */
public class BibliographyDatumPropertyColumn extends HideAblePropertyColumn<Atom, String> {
    /**
     * Creates a column.
     *
     * @param displayModel       display model
     * @param sortProperty       sort property
     * @param propertyExpression property expression
     */
    public BibliographyDatumPropertyColumn(IModel<String> displayModel, String sortProperty, String propertyExpression) {
        super(displayModel, sortProperty, propertyExpression);
    }

    /**
     * Creates a column.
     *
     * @param displayModel       display model
     * @param sortProperty       sort property
     * @param propertyExpression property expression
     * @param visibility         visibility of column
     */
    public BibliographyDatumPropertyColumn(IModel<String> displayModel, String sortProperty, String propertyExpression,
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
            return "bibliography-datum-column";
        } else {
            return "bibliography-datum-column hidden";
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
    public void populateItem(Item<ICellPopulator<Atom>> item, String componentId, IModel<Atom> rowModel) {
        item.add(new BibliographyDatumPanel(componentId, rowModel));
    }

    /**
     * A panel with a drop-down choice.
     */
    private class BibliographyDatumPanel extends Panel {
        /**
         * Creates a DropDownChoicePanel.
         *
         * @param id       component ID of the cell
         * @param rowModel row model
         */
        public BibliographyDatumPanel(String id, IModel<Atom> rowModel) {
            super(id, rowModel);

            PropertyModel<BibliographyDatum> propertyModel = new PropertyModel<>(rowModel, getPropertyExpression());
            BibliographyDatumAutoCompleteTextField bibliographyTextField =
                    new BibliographyDatumAutoCompleteTextField("bibliographyDatum", propertyModel);
            AjaxLink<Void> bibliographySearchLink = new BibliographySearchLink(rowModel);

            add(bibliographyTextField.setEnabled(false));
            add(bibliographySearchLink);
        }
    }

    /**
     * Creates a link which opens a BibliographySearchPanel.
     */
    private static class BibliographySearchLink extends AjaxLink<Void> {
        /**
         * Model of an atom.
         */
        private final IModel<Atom> rowModel;

        /**
         * Creates a link.
         */
        public BibliographySearchLink(IModel<Atom> rowModel) {
            super("bibliographySearchLink");
            this.rowModel = rowModel;
        }

        /**
         * Called on click.
         *
         * @param target target that produces an Ajax response
         */
        @Override
        public void onClick(AjaxRequestTarget target) {
            getPage().visitChildren(EditableAtomIndexPanel.class, (component, iVisit) -> {
                BibliographySearchPanel2 bibliographySearchPanel2 = (BibliographySearchPanel2) component
                        .get("bibliographySearchPanel2");

                bibliographySearchPanel2.setAtomModel(rowModel);
                bibliographySearchPanel2.show(target, new CompoundPropertyModel<>(new CompositeBibliography()));
            });
        }
    }
}
