package leiapp.entity.geography;

import org.apache.wicket.extensions.ajax.markup.html.autocomplete.AbstractAutoCompleteTextRenderer;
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
 * A text field for language geography objects.
 */
public class LangGeoAutoCompleteTextField extends AutoCompleteTextField<LangGeo> {
    /**
     * Creates a text field for language geography objects.
     *
     * @param id    ID of the text field
     * @param model model of text field
     */
    public LangGeoAutoCompleteTextField(String id, IModel<LangGeo> model) {
        super(id, model, new LangGeoChoiceRenderer());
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
     * @return An iterator over matching language geography objects.
     */
    @Override
    protected Iterator<LangGeo> getChoices(String input) {
        return new LangGeoService().findByLangGeoStringStart(input, 10).iterator();
    }

    /**
     * Returns a converter for language geography objects.
     *
     * @param type class type
     * @param <C>  entity type
     * @return A converter.
     */
    @Override
    @SuppressWarnings("unchecked")
    public <C> IConverter<C> getConverter(Class<C> type) {
        return (IConverter<C>) new LangGeoConverter();
    }

    /**
     * A choice renderer for language geography objects.
     */
    private static class LangGeoChoiceRenderer extends AbstractAutoCompleteTextRenderer<LangGeo> {
        /**
         * Returns a text representation on a language geography object.
         *
         * @param langGeo a language geography object
         * @return A string.
         */
        @Override
        protected String getTextValue(LangGeo langGeo) {
            return langGeo.getLangGeoString();
        }
    }

    /**
     * A converter for language geography objects.
     */
    public static class LangGeoConverter implements IConverter<LangGeo> {
        /**
         * Converts a string to an object.
         *
         * @param value  a string value
         * @param locale a locale
         * @return A language geography object or null.
         * @throws ConversionException thrown when conversion fails
         */
        @Override
        public LangGeo convertToObject(String value, Locale locale) throws ConversionException {
            return new LangGeoService().findByLangGeoString(value);
        }

        /**
         * Converts an object to a string.
         *
         * @param langGeo a language geography object
         * @param locale  a locale
         * @return A string.
         */
        @Override
        public String convertToString(LangGeo langGeo, Locale locale) {
            return langGeo.getLangGeoString();
        }
    }
}
