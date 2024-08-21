package leiapp.ui.panel;

import org.apache.wicket.MarkupContainer;
import org.apache.wicket.ajax.AjaxRequestTarget;
import org.apache.wicket.ajax.markup.html.form.AjaxButton;
import org.apache.wicket.extensions.ajax.markup.html.autocomplete.AutoCompleteTextField;
import org.apache.wicket.markup.html.form.Form;
import org.apache.wicket.markup.html.form.FormComponentPanel;
import org.apache.wicket.markup.html.list.ListView;
import org.apache.wicket.model.IModel;

import java.util.Collections;
import java.util.List;

/**
 * A form component panel to select available objects from an auto-complete text field.
 *
 * @param <T> entity type
 */
public abstract class AutoCompletePalette<T extends Comparable<T>> extends FormComponentPanel<List<T>> {
    /**
     * An auto-complete text field.
     */
    protected AutoCompleteTextField<T> autoCompleteTextField;

    /**
     * A list choice component.
     */
    protected ListView<T> listView;

    /**
     * A placeholder item for the list view.
     */
    protected MarkupContainer placeholderItem;

    /**
     * Creates a text field for language geography objects.
     *
     * @param id    ID of the text field
     * @param model model of selected objects
     */
    public AutoCompletePalette(String id, IModel<List<T>> model) {
        super(id, model);

        init();
        setOutputMarkupId(true);
    }

    /**
     * Initializes form components.
     */
    private void init() {
        this.autoCompleteTextField = createAutoCompleteTextField("available");
        this.listView = createListView("list", getModel());
        this.placeholderItem = createPlaceholderItem("placeholderItem");
        Form<T> form = new Form<>("form");

        form.add(autoCompleteTextField);
        form.add(new AddButton());
        add(form);
        add(listView);
        add(placeholderItem.setOutputMarkupId(true));
    }

    /**
     * Called on all visible components before any component is rendered.
     */
    @Override
    protected void onBeforeRender() {
        listView.setModel(getModel());
        placeholderItem.setVisible(listView.getModelObject().isEmpty());
        super.onBeforeRender();
    }

    /**
     * Converts input to converted input.
     */
    @Override
    public void convertInput() {
        setModelObject(listView.getModelObject());
        setConvertedInput(listView.getModelObject());
    }

    /**
     * Returns the implementation of an auto-complete text field.
     *
     * @param id ID of text field
     * @return A text field.
     */
    public abstract AutoCompleteTextField<T> createAutoCompleteTextField(String id);

    /**
     * Returns the implementation of a list view component.
     *
     * @param id    ID of list view
     * @param model model of list view
     * @return A list view.
     */
    public abstract ListView<T> createListView(String id, IModel<List<T>> model);

    /**
     * Creates a placeholder item.
     *
     * @param id ID of the item
     * @return A markup container.
     */
    public abstract MarkupContainer createPlaceholderItem(String id);

    /**
     * A button which adds objects from the auto-complete text field to the list view.
     */
    private class AddButton extends AjaxButton {
        /**
         * Creates a button.
         */
        public AddButton() {
            super("addButton");
        }

        /**
         * Called on click.
         *
         * @param target that produces an Ajax response
         */
        @Override
        public void onSubmit(AjaxRequestTarget target) {
            T convertedInput = autoCompleteTextField.getConvertedInput();

            if (convertedInput != null) {
                listView.getModelObject().add(convertedInput);
                Collections.sort(listView.getModelObject());
                autoCompleteTextField.setModelObject(null);
                placeholderItem.setVisible(listView.getModelObject().isEmpty());

                target.add(AutoCompletePalette.this);
                target.add(placeholderItem);
            }
        }
    }
}
