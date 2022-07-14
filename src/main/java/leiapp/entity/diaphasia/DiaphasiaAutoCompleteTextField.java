package leiapp.entity.diaphasia;

import org.apache.wicket.extensions.ajax.markup.html.autocomplete.AbstractAutoCompleteTextRenderer;
import org.apache.wicket.extensions.ajax.markup.html.autocomplete.AutoCompleteTextField;
import org.apache.wicket.extensions.ajax.markup.html.autocomplete.DefaultCssAutoCompleteTextField;
import org.apache.wicket.markup.head.CssHeaderItem;
import org.apache.wicket.markup.head.IHeaderResponse;
import org.apache.wicket.request.resource.CssResourceReference;
import org.apache.wicket.util.convert.ConversionException;
import org.apache.wicket.util.convert.IConverter;

import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/**
 * A text field for diaphasia objects.
 */
public class DiaphasiaAutoCompleteTextField extends AutoCompleteTextField<Diaphasia> {
    /**
     * Creates a text field for diaphasia objects.
     *
     * @param id ID of the text field
     */
    public DiaphasiaAutoCompleteTextField(String id) {
        super(id, Diaphasia.class, new DiaphasiaChoiceRenderer());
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
     * @return An iterator over matching diaphasia objects.
     */
    @Override
    protected Iterator<Diaphasia> getChoices(String input) {
        return new DiaphasiaService().findByNameStart(input, 10).iterator();
    }

    /**
     * Returns a converter for diaphasia objects.
     *
     * @param type class type
     * @param <C>  entity type
     * @return A converter.
     */
    @Override
    @SuppressWarnings("unchecked")
    public <C> IConverter<C> getConverter(Class<C> type) {
        return (IConverter<C>) new DiaphasiaConverter();
    }

    /**
     * A choice renderer for diaphasia objects.
     */
    private static class DiaphasiaChoiceRenderer extends AbstractAutoCompleteTextRenderer<Diaphasia> {
        /**
         * Returns a text representation on a diaphasia object.
         *
         * @param diaphasia a diaphasia object
         * @return A string.
         */
        @Override
        protected String getTextValue(Diaphasia diaphasia) {
            return diaphasia.getName();
        }
    }

    /**
     * A converter renderer for Diaphasia objects.
     */
    public static class DiaphasiaConverter implements IConverter<Diaphasia> {
        /**
         * Converts a string to an object.
         *
         * @param value  a string value
         * @param locale a locale
         * @return A diaphasia object or null.
         * @throws ConversionException thrown when conversion fails
         */
        @Override
        public Diaphasia convertToObject(String value, Locale locale) throws ConversionException {
            List<Diaphasia> foundData = new DiaphasiaService().findByName(value);

            if (foundData.isEmpty()) {
                return null;
            } else {
                return foundData.get(0);
            }
        }

        /**
         * Converts an object to a string.
         *
         * @param diaphasia a diaphasia object
         * @param locale    a locale
         * @return A string.
         */
        @Override
        public String convertToString(Diaphasia diaphasia, Locale locale) {
            return diaphasia.getName();
        }
    }
}
