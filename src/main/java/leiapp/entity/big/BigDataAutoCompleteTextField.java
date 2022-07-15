package leiapp.entity.big;

import org.apache.wicket.extensions.ajax.markup.html.autocomplete.AbstractAutoCompleteTextRenderer;
import org.apache.wicket.extensions.ajax.markup.html.autocomplete.AutoCompleteTextField;
import org.apache.wicket.extensions.ajax.markup.html.autocomplete.DefaultCssAutoCompleteTextField;
import org.apache.wicket.markup.head.CssHeaderItem;
import org.apache.wicket.markup.head.IHeaderResponse;
import org.apache.wicket.request.resource.CssResourceReference;
import org.apache.wicket.util.convert.ConversionException;
import org.apache.wicket.util.convert.IConverter;

import java.util.Iterator;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * A text field for BigData objects displaying the siglum.
 */
public class BigDataAutoCompleteTextField extends AutoCompleteTextField<BigData> {
    /**
     * Creates a text field for BigData objects.
     *
     * @param id ID of the text field
     */
    public BigDataAutoCompleteTextField(String id) {
        super(id, BigData.class, new BigDataChoiceRenderer());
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
     * @return An iterator over matching BigData objects.
     */
    @Override
    protected Iterator<BigData> getChoices(String input) {
        return new BigDataService().findBySiglumOrSiglumInSourceStart(input, 10).iterator();
    }

    /**
     * Returns a converter for BigData objects.
     *
     * @param type class type
     * @param <C>  entity type
     * @return A converter.
     */
    @Override
    @SuppressWarnings("unchecked")
    public <C> IConverter<C> getConverter(Class<C> type) {
        return (IConverter<C>) new BigDataConverter();
    }

    /**
     * A choice renderer for BigData objects.
     */
    private static class BigDataChoiceRenderer extends AbstractAutoCompleteTextRenderer<BigData> {
        /**
         * Returns a text representation on a BigData object.
         *
         * @param bigData a BigData object
         * @return A string.
         */
        @Override
        protected String getTextValue(BigData bigData) {
            return String.format("%s [%d]", bigData.getLeiSiglum(), bigData.getId());
        }
    }

    /**
     * A converter renderer for BigData objects.
     */
    public static class BigDataConverter implements IConverter<BigData> {
        /**
         * Converts a string to an object.
         *
         * @param value  a string value
         * @param locale a locale
         * @return A BigData object or null.
         * @throws ConversionException thrown when conversion fails
         */
        @Override
        public BigData convertToObject(String value, Locale locale) throws ConversionException {
            Pattern pattern = Pattern.compile("^[^\\[\\]]+ \\[([0-9]+)]$");
            Matcher matcher = pattern.matcher(value);

            if (matcher.matches()) {
                Integer id = Integer.valueOf(matcher.group(1));
                return new BigDataService().find(id);
            }

            return null;
        }

        /**
         * Converts an object to a string.
         *
         * @param bigData a BigData object
         * @param locale  a locale
         * @return A string.
         */
        @Override
        public String convertToString(BigData bigData, Locale locale) {
            return String.format("%s [%d]", bigData.getLeiSiglum(), bigData.getId());
        }
    }
}
