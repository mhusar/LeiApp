package leiapp.entity.inventory;

import org.apache.wicket.extensions.ajax.markup.html.autocomplete.AbstractAutoCompleteTextRenderer;
import org.apache.wicket.extensions.ajax.markup.html.autocomplete.AutoCompleteSettings;
import org.apache.wicket.extensions.ajax.markup.html.autocomplete.AutoCompleteTextField;
import org.apache.wicket.extensions.ajax.markup.html.autocomplete.DefaultCssAutoCompleteTextField;
import org.apache.wicket.markup.head.CssHeaderItem;
import org.apache.wicket.markup.head.IHeaderResponse;
import org.apache.wicket.model.IModel;
import org.apache.wicket.request.resource.CssResourceReference;
import org.apache.wicket.util.convert.ConversionException;
import org.apache.wicket.util.convert.IConverter;

import java.util.Iterator;
import java.util.Locale;

/**
 * A text field for inventory objects displaying the siglum.
 */
public class InventoryAutoCompleteTextField extends AutoCompleteTextField<Inventory> {
    /**
     * Creates a text field for inventory objects.
     *
     * @param id ID of the text field
     * @param model model inventory model
     */
    public InventoryAutoCompleteTextField(String id, IModel<Inventory> model) {
        super(id, model, Inventory.class, new InventoryChoiceRenderer(), new AutoCompleteSettings());
    }

    /**
     * Renders a reference to default CSS stylesheets in the head.
     *
     * @param response a response
     */
    @Override
    public void renderHead(final IHeaderResponse response) {
        super.renderHead(response);

        response.render(CssHeaderItem.forReference(
                new CssResourceReference(DefaultCssAutoCompleteTextField.class,
                        "DefaultCssAutoCompleteTextField.css")));
    }

    /**
     * Returns choices for an input string.
     *
     * @param input input string
     * @return An iterator over matching inventory objects.
     */
    @Override
    protected Iterator<Inventory> getChoices(String input) {
        return new InventoryService().findByNameStart(input, 10).iterator();
    }

    /**
     * Returns a converter for inventory objects.
     *
     * @param type class type
     * @param <C>  entity type
     * @return A converter.
     */
    @Override
    @SuppressWarnings("unchecked")
    public <C> IConverter<C> getConverter(Class<C> type) {
        return (IConverter<C>) new InventoryConverter();
    }

    /**
     * A choice renderer for inventory objects.
     */
    private static class InventoryChoiceRenderer extends AbstractAutoCompleteTextRenderer<Inventory> {
        /**
         * Returns a text representation on an inventory object.
         *
         * @param inventory an inventory object
         * @return A string.
         */
        @Override
        protected String getTextValue(Inventory inventory) {
            return inventory.getName();
        }
    }

    /**
     * A converter renderer for inventory objects.
     */
    public static class InventoryConverter implements IConverter<Inventory> {
        /**
         * Converts a string to an object.
         *
         * @param value  a string value
         * @param locale a locale
         * @return An inventory object or null.
         * @throws ConversionException thrown when conversion fails
         */
        @Override
        public Inventory convertToObject(String value, Locale locale) throws ConversionException {
            return new InventoryService().findByName(value);
        }

        /**
         * Converts an object to a string.
         *
         * @param inventory an inventory object
         * @param locale  a locale
         * @return A string.
         */
        @Override
        public String convertToString(Inventory inventory, Locale locale) {
            return inventory.getName();
        }
    }
}
