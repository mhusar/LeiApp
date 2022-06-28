package leiapp.entity.molecule;

import leiapp.entity.molecule.classifier.MoleculeClassifier;
import leiapp.entity.molecule.classifier.MoleculeClassifierService;
import org.apache.wicket.AttributeModifier;
import org.apache.wicket.Component;
import org.apache.wicket.MarkupContainer;
import org.apache.wicket.ajax.AjaxRequestTarget;
import org.apache.wicket.ajax.markup.html.form.AjaxCheckBox;
import org.apache.wicket.behavior.Behavior;
import org.apache.wicket.markup.ComponentTag;
import org.apache.wicket.markup.head.IHeaderResponse;
import org.apache.wicket.markup.head.JavaScriptHeaderItem;
import org.apache.wicket.markup.html.basic.Label;
import org.apache.wicket.markup.html.form.TextField;
import org.apache.wicket.markup.repeater.Item;
import org.apache.wicket.markup.repeater.data.DataView;
import org.apache.wicket.markup.repeater.data.IDataProvider;
import org.apache.wicket.model.CompoundPropertyModel;
import org.apache.wicket.model.IModel;
import org.apache.wicket.request.resource.JavaScriptResourceReference;
import org.apache.wicket.request.resource.PackageResourceReference;
import org.apache.wicket.util.convert.ConversionException;
import org.apache.wicket.util.convert.IConverter;

import java.util.List;
import java.util.Locale;

/**
 * A data view for molecules.
 */
public class MoleculePlaceholderDataView extends DataView<MoleculePlaceholder> {
    /**
     * Creates a data view.
     *
     * @param id           ID of the data view
     * @param dataProvider a data provider
     */
    public MoleculePlaceholderDataView(String id, IDataProvider<MoleculePlaceholder> dataProvider) {
        super(id, dataProvider);
        add(new RowSelectBehavior());
    }

    /**
     * Creates a new item.
     *
     * @param id    ID of the item
     * @param index index of the item
     * @param model model of the item
     * @return An item.
     */
    @Override
    protected Item<MoleculePlaceholder> newItem(String id, int index, IModel<MoleculePlaceholder> model) {
        MoleculePlaceholder modelObject = model.getObject();
        Item<MoleculePlaceholder> item = super.newItem(id, index, model);

        item.add(new MoleculeMoveDragHandle() {
            @Override
            protected void onComponentTag(ComponentTag tag) {
                super.onComponentTag(tag);
                tag.put("draggable", "true");
                tag.put("ondragstart", String.format("event.dataTransfer.setData('text/plain', '%s#%s')",
                        modelObject.getId(), modelObject.getClass().getSimpleName()));
            }
        });

        return item;
    }

    /**
     * Populates an item.
     *
     * @param item an item
     */
    @Override
    protected void populateItem(Item<MoleculePlaceholder> item) {
        item.setDefaultModel(new CompoundPropertyModel<>(item.getModel()));
        item.add(new TextField<MoleculeClassifier>("nextClassifier") {
            @Override
            public <C> IConverter<C> getConverter(Class<C> type) {
                return (IConverter<C>) new MoleculeClassifierConverter();
            }
        });
        item.add(new Label("identifier"));
        item.add(new Label("grammCat"));
        item.add(new Label("definition"));
        item.add(new Label("code"));
        item.add(new Label("dating"));
        item.add(new AjaxCheckBox("selected") {
            @Override
            protected void onUpdate(AjaxRequestTarget target) {
                if (item.getModelObject().getSelected()) {
                    item.add(AttributeModifier.append("class", "table-info"));
                } else {
                    item.add(AttributeModifier.remove("class"));
                }

                target.add(item);
            }
        });
        item.setOutputMarkupId(true);
    }

    /**
     * A behavior enabling ctrl/shift row selection.
     */
    private static class RowSelectBehavior extends Behavior {
        /**
         * Renders to the web response what the component wants to contribute.
         *
         * @param component component object
         * @param response  response object
         */
        @Override
        public void renderHead(Component component, IHeaderResponse response) {
            PackageResourceReference javaScriptReference = new JavaScriptResourceReference(MoleculePlaceholderDataView.class,
                    "scripts/row-select.js");
            response.render(JavaScriptHeaderItem.forReference(javaScriptReference));
        }
    }

    /**
     * A drag handle which moves a molecule to a node.
     */
    private static class MoleculeMoveDragHandle extends MarkupContainer {
        /**
         * Creates a drag handle.
         */
        public MoleculeMoveDragHandle() {
            super("moleculeMoveDragHandle");
        }
    }

    /**
     * An object to text converter for molecules.
     */
    private static class MoleculeClassifierConverter implements IConverter<MoleculeClassifier> {
        /**
         * Converts a string to an object.
         *
         * @param value  a string value
         * @param locale a locale
         * @return A molecule or null.
         * @throws ConversionException thrown when conversion fails
         */
        @Override
        public MoleculeClassifier convertToObject(String value, Locale locale) throws ConversionException {
            if (value.equals("")) {
                return null;
            }

            List<MoleculeClassifier> classifiers = new MoleculeClassifierService()
                    .findByIdentifier(Integer.valueOf(value));

            if (classifiers.isEmpty()) {
                return null;
            } else {
                return classifiers.get(0);
            }
        }

        /**
         * Converts an object to a string.
         *
         * @param classifier a classifier
         * @param locale     a locale
         * @return A string.
         */
        @Override
        public String convertToString(MoleculeClassifier classifier, Locale locale) {
            if (classifier == null) {
                return "";
            }

            return String.valueOf(classifier.getIdentifier());
        }
    }
}
