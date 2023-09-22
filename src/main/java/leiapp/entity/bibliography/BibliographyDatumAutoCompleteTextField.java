package leiapp.entity.bibliography;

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
 * A text field for displaying the siglum of bibliography datum objects.
 */
public class BibliographyDatumAutoCompleteTextField extends AutoCompleteTextField<BibliographyDatum> {
    /**
     * Creates a text field for bibliography datum objects.
     *
     * @param id ID of the text field
     */
    public BibliographyDatumAutoCompleteTextField(String id) {
        super(id, BibliographyDatum.class, new BibliographyDatumChoiceRenderer());
    }

    /**
     * Creates a text field for bibliography datum objects.
     *
     * @param id    ID of the text field
     * @param model model of a bibliography datum
     */
    public BibliographyDatumAutoCompleteTextField(String id, IModel<BibliographyDatum> model) {
        super(id, model, new BibliographyDatumChoiceRenderer());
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
     * @return An iterator over matching bibliography datum objects.
     */
    @Override
    protected Iterator<BibliographyDatum> getChoices(String input) {
        return new BibliographyDatumService().findBySiglumStart(input, 10).iterator();
    }

    /**
     * Returns a converter for bibliography datum objects.
     *
     * @param type class type
     * @param <C>  entity type
     * @return A converter.
     */
    @Override
    @SuppressWarnings("unchecked")
    public <C> IConverter<C> getConverter(Class<C> type) {
        return (IConverter<C>) new BibliographyDatumConverter();
    }

    /**
     * A choice renderer for bibliography datum objects.
     */
    private static class BibliographyDatumChoiceRenderer extends AbstractAutoCompleteTextRenderer<BibliographyDatum> {
        /**
         * Returns a text representation on a bibliography datum object.
         *
         * @param datum a bibliography datum object
         * @return A string.
         */
        @Override
        protected String getTextValue(BibliographyDatum datum) {
            return String.format("%s [%d]", datum.getBibliography().getSiglum(), datum.getId());
        }
    }

    /**
     * A converter renderer for bibliography datum objects.
     */
    public static class BibliographyDatumConverter implements IConverter<BibliographyDatum> {
        /**
         * Converts a string to an object.
         *
         * @param value  a string value
         * @param locale a locale
         * @return A bibliography datum object or null.
         * @throws ConversionException thrown when conversion fails
         */
        @Override
        public BibliographyDatum convertToObject(String value, Locale locale) throws ConversionException {
            Pattern pattern = Pattern.compile("^[^\\[\\]]+ \\[([0-9]+)]$");
            Matcher matcher = pattern.matcher(value);

            if (matcher.matches()) {
                Integer id = Integer.valueOf(matcher.group(1));

                return new BibliographyDatumService().find(id);
            }

            return null;
        }

        /**
         * Converts an object to a string.
         *
         * @param datum  a bibliography datum object
         * @param locale a locale
         * @return A string.
         */
        @Override
        public String convertToString(BibliographyDatum datum, Locale locale) {
            return String.format("%s [%d]", datum.getBibliography().getSiglum(), datum.getId());
        }
    }
}
