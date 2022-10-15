package leiapp.entity.bibliography;

import org.apache.wicket.extensions.ajax.markup.html.autocomplete.AbstractAutoCompleteTextRenderer;
import org.apache.wicket.extensions.ajax.markup.html.autocomplete.AutoCompleteTextField;
import org.apache.wicket.extensions.ajax.markup.html.autocomplete.DefaultCssAutoCompleteTextField;
import org.apache.wicket.markup.head.CssHeaderItem;
import org.apache.wicket.markup.head.CssReferenceHeaderItem;
import org.apache.wicket.markup.head.IHeaderResponse;
import org.apache.wicket.request.resource.CssResourceReference;
import org.apache.wicket.util.convert.ConversionException;
import org.apache.wicket.util.convert.IConverter;

import java.util.Iterator;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * A text field for displaying the siglum of bibliography objects.
 */
public class BibliographyAutoCompleteTextField extends AutoCompleteTextField<Bibliography> {
    /**
     * Creates a text field for bibliography objects.
     *
     * @param id ID of the text field
     */
    public BibliographyAutoCompleteTextField(String id) {
        super(id, Bibliography.class, new BibliographyChoiceRenderer());
    }

    /**
     * Renders a reference to default CSS stylesheets in the head.
     *
     * @param response a response
     */
    @Override
    public void renderHead(final IHeaderResponse response) {
        super.renderHead(response);

        CssResourceReference resourceReference = new CssResourceReference(DefaultCssAutoCompleteTextField.class,
                "DefaultCssAutoCompleteTextField.css");
        CssReferenceHeaderItem headerItem = CssHeaderItem.forReference(resourceReference);

        response.render(headerItem);
    }

    /**
     * Returns choices for an input string.
     *
     * @param input input string
     * @return An iterator over matching bibliography objects.
     */
    @Override
    protected Iterator<Bibliography> getChoices(String input) {
        return new BibliographyService().findBySiglumStart(input, 10).iterator();
    }

    /**
     * Returns a converter for bibliography objects.
     *
     * @param type class type
     * @param <C>  entity type
     * @return A converter.
     */
    @Override
    @SuppressWarnings("unchecked")
    public <C> IConverter<C> getConverter(Class<C> type) {
        return (IConverter<C>) new BibliographyConverter();
    }

    /**
     * A choice renderer for bibliography objects.
     */
    private static class BibliographyChoiceRenderer extends AbstractAutoCompleteTextRenderer<Bibliography> {
        /**
         * Returns a text representation on a bibliography object.
         *
         * @param bibliography a bibliography object
         * @return A string.
         */
        @Override
        protected String getTextValue(Bibliography bibliography) {
            return String.format("%s [%d]", bibliography.getLeiSiglum(), bibliography.getId());
        }
    }

    /**
     * A converter renderer for Bibliography objects.
     */
    public static class BibliographyConverter implements IConverter<Bibliography> {
        /**
         * Converts a string to an object.
         *
         * @param value  a string value
         * @param locale a locale
         * @return A bibliography object or null.
         * @throws ConversionException thrown when conversion fails
         */
        @Override
        public Bibliography convertToObject(String value, Locale locale) throws ConversionException {
            Pattern pattern = Pattern.compile("^[^\\[\\]]+ \\[([0-9]+)]$");
            Matcher matcher = pattern.matcher(value);

            if (matcher.matches()) {
                Integer id = Integer.valueOf(matcher.group(1));
                return new BibliographyService().find(id);
            }

            return null;
        }

        /**
         * Converts an object to a string.
         *
         * @param bibliography a bibliography object
         * @param locale  a locale
         * @return A string.
         */
        @Override
        public String convertToString(Bibliography bibliography, Locale locale) {
            return String.format("%s [%d]", bibliography.getLeiSiglum(), bibliography.getId());
        }
    }
}
