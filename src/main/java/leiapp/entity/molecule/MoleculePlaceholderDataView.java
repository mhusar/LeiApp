package leiapp.entity.molecule;

import org.apache.wicket.AttributeModifier;
import org.apache.wicket.Component;
import org.apache.wicket.ajax.AjaxRequestTarget;
import org.apache.wicket.ajax.markup.html.form.AjaxCheckBox;
import org.apache.wicket.behavior.Behavior;
import org.apache.wicket.markup.ComponentTag;
import org.apache.wicket.markup.head.IHeaderResponse;
import org.apache.wicket.markup.head.JavaScriptHeaderItem;
import org.apache.wicket.markup.html.basic.Label;
import org.apache.wicket.markup.repeater.Item;
import org.apache.wicket.markup.repeater.data.DataView;
import org.apache.wicket.markup.repeater.data.IDataProvider;
import org.apache.wicket.model.CompoundPropertyModel;
import org.apache.wicket.model.IModel;
import org.apache.wicket.request.resource.JavaScriptResourceReference;
import org.apache.wicket.request.resource.PackageResourceReference;

public class MoleculePlaceholderDataView extends DataView<MoleculePlaceholder> {

    public MoleculePlaceholderDataView(String id, IDataProvider<MoleculePlaceholder> dataProvider) {
        super(id, dataProvider);
        add(new RowSelectBehavior());
    }

    @Override
    protected Item<MoleculePlaceholder> newItem(String id, int index, IModel<MoleculePlaceholder> model) {
        MoleculePlaceholder modelObject = model.getObject();

        return new Item<>(id, index, model) {
            @Override
            protected void onComponentTag(ComponentTag tag) {
                super.onComponentTag(tag);
                tag.put("draggable", "true");
                tag.put("ondragstart", String.format("event.dataTransfer.setData('text/plain', '%s#%s')",
                        modelObject.getId(), modelObject.getClass().getSimpleName()));
            }
        };
    }

    @Override
    protected void populateItem(Item<MoleculePlaceholder> item) {
        item.setDefaultModel(new CompoundPropertyModel<>(item.getModel()));
        item.add(new Label("identifier"));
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
}
