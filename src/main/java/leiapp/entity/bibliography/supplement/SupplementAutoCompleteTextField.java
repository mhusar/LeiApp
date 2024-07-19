package leiapp.entity.bibliography.supplement;

import org.apache.wicket.extensions.ajax.markup.html.autocomplete.AbstractAutoCompleteTextRenderer;
import org.apache.wicket.extensions.ajax.markup.html.autocomplete.AutoCompleteTextField;
import org.apache.wicket.extensions.ajax.markup.html.autocomplete.DefaultCssAutoCompleteTextField;
import org.apache.wicket.markup.head.CssHeaderItem;
import org.apache.wicket.markup.head.CssReferenceHeaderItem;
import org.apache.wicket.markup.head.IHeaderResponse;
import org.apache.wicket.model.IModel;
import org.apache.wicket.request.resource.CssResourceReference;
import org.apache.wicket.util.convert.ConversionException;
import org.apache.wicket.util.convert.IConverter;

import java.util.Iterator;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * A text field for displaying the siglum of supplements.
 */
public class SupplementAutoCompleteTextField extends AutoCompleteTextField<Supplement> {
    /**
     * Creates a text field for supplements.
     *
     * @param id ID of the text field
     */
    public SupplementAutoCompleteTextField(String id) {
        super(id, Supplement.class, new SupplementChoiceRenderer());
    }

    /**
     * Creates a text field for supplements.
     *
     * @param id    ID of the text field
     * @param model model of a supplement
     */
    public SupplementAutoCompleteTextField(String id, IModel<Supplement> model) {
        super(id, model, new SupplementChoiceRenderer());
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
     * @return An iterator over matching supplements.
     */
    @Override
    protected Iterator<Supplement> getChoices(String input) {
        return new SupplementService().findBySiglumStart(input, 10).iterator();
    }

    /**
     * Returns a converter for supplements.
     *
     * @param type class type
     * @param <C>  entity type
     * @return A converter.
     */
    @Override
    @SuppressWarnings("unchecked")
    public <C> IConverter<C> getConverter(Class<C> type) {
        return (IConverter<C>) new SupplementConverter();
    }

    /**
     * A choice renderer for supplements.
     */
    private static class SupplementChoiceRenderer extends AbstractAutoCompleteTextRenderer<Supplement> {
        /**
         * Returns a text representation on a supplement object.
         *
         * @param supplement a supplement object
         * @return A string.
         */
        @Override
        protected String getTextValue(Supplement supplement) {
            return String.format("%s [%d]", supplement.getSiglum(), supplement.getId());
        }
    }

    /**
     * A converter renderer for supplements.
     */
    public static class SupplementConverter implements IConverter<Supplement> {
        /**
         * Converts a string to an object.
         *
         * @param value  a string value
         * @param locale a locale
         * @return A supplement object or null.
         * @throws ConversionException thrown when conversion fails
         */
        @Override
        public Supplement convertToObject(String value, Locale locale) throws ConversionException {
            Pattern pattern = Pattern.compile("^[^\\[\\]]+ \\[([0-9]+)]$");
            Matcher matcher = pattern.matcher(value);

            if (matcher.matches()) {
                Integer id = Integer.valueOf(matcher.group(1));

                return new SupplementService().find(id);
            }

            return null;
        }

        /**
         * Converts an object to a string.
         *
         * @param supplement a supplement object
         * @param locale     a locale
         * @return A string.
         */
        @Override
        public String convertToString(Supplement supplement, Locale locale) {
            return String.format("%s [%d]", supplement.getSiglum(), supplement.getId());
        }
    }
}
