package leiapp.entity.geography;

import leiapp.ui.panel.AutoCompletePalette;
import org.apache.wicket.ajax.AjaxRequestTarget;
import org.apache.wicket.ajax.markup.html.AjaxLink;
import org.apache.wicket.extensions.ajax.markup.html.autocomplete.AutoCompleteTextField;
import org.apache.wicket.markup.html.basic.Label;
import org.apache.wicket.markup.html.list.ListItem;
import org.apache.wicket.markup.html.list.ListView;
import org.apache.wicket.model.IModel;
import org.apache.wicket.model.Model;

import java.util.List;

/**
 * A form component panel to select available objects from an auto-complete text field.
 */
public class LangGeoAutoCompletePalette extends AutoCompletePalette<LangGeo> {
    /**
     * Creates a text field for language geography objects.
     *
     * @param id    ID of the text field
     * @param model model of selected objects
     */
    public LangGeoAutoCompletePalette(String id, IModel<List<LangGeo>> model) {
        super(id, model);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public AutoCompleteTextField<LangGeo> createAutoCompleteTextField(String id) {
        return new LangGeoAutoCompleteTextField(id, Model.of(new LangGeo()));
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public ListView<LangGeo> createListView(String id, IModel<List<LangGeo>> model) {
        return new LangGeoListView(id, model);
    }

    /**
     * A list view for language geography objects.
     */
    private static class LangGeoListView extends ListView<LangGeo> {
        /**
         * Creates a list view.
         *
         * @param id    ID of list view
         * @param model model of list view
         */
        public LangGeoListView(String id, IModel<? extends List<LangGeo>> model) {
            super(id, model);
        }

        /**
         * Populates list items.
         *
         * @param listItem a list item
         */
        @Override
        protected void populateItem(ListItem<LangGeo> listItem) {
            listItem.add(new Label("label", listItem.getModelObject().getLangGeoString()));
            listItem.add(new RemoveButton(listItem.getModel(), LangGeoListView.this));
        }
    }

    /**
     * A button removing items from a list view.
     */
    private static class RemoveButton extends AjaxLink<LangGeo> {
        /**
         * The parent list view.
         */
        private final ListView<LangGeo> listView;

        /**
         * Creates a button.
         *
         * @param model    model of a list item
         * @param listView the parent list view
         */
        public RemoveButton(IModel<LangGeo> model, ListView<LangGeo> listView) {
            super("removeButton", model);
            this.listView = listView;
        }

        /**
         * Called on click.
         *
         * @param target target that produces an Ajax response
         */
        @Override
        public void onClick(AjaxRequestTarget target) {
            listView.getModelObject().remove(getModelObject());
            target.add(listView.getParent());
        }
    }
}
