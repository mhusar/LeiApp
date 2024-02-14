package leiapp.entity.dating;

import leiapp.entity.atom.Atom;
import leiapp.entity.atom.EditableAtomIndexPanel;
import leiapp.ui.table.column.HideAblePropertyColumn;
import org.apache.wicket.ajax.AjaxRequestTarget;
import org.apache.wicket.ajax.markup.html.AjaxLink;
import org.apache.wicket.extensions.markup.html.repeater.data.grid.ICellPopulator;
import org.apache.wicket.markup.html.form.TextField;
import org.apache.wicket.markup.html.panel.Panel;
import org.apache.wicket.markup.repeater.Item;
import org.apache.wicket.model.CompoundPropertyModel;
import org.apache.wicket.model.IModel;
import org.apache.wicket.model.PropertyModel;

/**
 * A property column with a text field for datings.
 */
public class DatingEditPropertyColumn extends HideAblePropertyColumn<Atom, String> {
    /**
     * Creates a TextFieldPropertyColumn for datings.
     *
     * @param displayModel       display model
     * @param sortProperty       sort property
     * @param propertyExpression property expression
     */
    public DatingEditPropertyColumn(IModel<String> displayModel, String sortProperty, String propertyExpression) {
        super(displayModel, sortProperty, propertyExpression);
    }

    /**
     * Creates a TextFieldPropertyColumn for datings.
     *
     * @param displayModel       display model
     * @param sortProperty       sort property
     * @param propertyExpression property expression
     * @param visibility         visibility of column
     */
    public DatingEditPropertyColumn(IModel<String> displayModel, String sortProperty, String propertyExpression,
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
            return "dating-text-field-column";
        } else {
            return "dating-text-field-column hidden";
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
        item.add(new DatingPanel(componentId, rowModel));
    }

    /**
     * A panel with a text field.
     */
    private class DatingPanel extends Panel {
        /**
         * Creates a TextFieldPanel.
         *
         * @param id       component ID of the cell
         * @param rowModel row model
         */
        public DatingPanel(String id, IModel<Atom> rowModel) {
            super(id, rowModel);

            PropertyModel<String> propertyModel = new PropertyModel<>(rowModel, getPropertyExpression());
            TextField<String> datingTextField = new TextField<>("dating", propertyModel);
            AjaxLink<Void> datingEditLink = new DatingEditLink(rowModel);

            add(datingTextField.setEnabled(false));
            add(datingEditLink);
        }
    }

    /**
     * Creates a link which opens a DatingEditPanel.
     */
    private static class DatingEditLink extends AjaxLink<Void> {
        /**
         * Model of an atom.
         */
        private final IModel<Atom> rowModel;

        /**
         * Creates a link.
         */
        public DatingEditLink(IModel<Atom> rowModel) {
            super("datingEditLink");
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
                DatingEditPanel datingEditPanel = (DatingEditPanel) component.get("datingEditPanel2");

                datingEditPanel.setAtomModel(rowModel);
                datingEditPanel.show(target, new CompoundPropertyModel<>(rowModel.getObject().getAlternativeDating()));
            });
        }
    }
}
