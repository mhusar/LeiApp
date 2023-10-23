package leiapp.entity.etymon;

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
 * A text field for etymon objects displaying the siglum.
 */
public class EtymonAutoCompleteTextField extends AutoCompleteTextField<Etymon> {
    /**
     * Creates a text field for etymon objects.
     *
     * @param id ID of the text field
     * @param model model etymon model
     */
    public EtymonAutoCompleteTextField(String id, IModel<Etymon> model) {
        super(id, model, Etymon.class, new EtymonChoiceRenderer(), new AutoCompleteSettings());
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
     * @return An iterator over matching etymon objects.
     */
    @Override
    protected Iterator<Etymon> getChoices(String input) {
        return new EtymonService().findByNameStart(input, 10).iterator();
    }

    /**
     * Returns a converter for etymon objects.
     *
     * @param type class type
     * @param <C>  entity type
     * @return A converter.
     */
    @Override
    @SuppressWarnings("unchecked")
    public <C> IConverter<C> getConverter(Class<C> type) {
        return (IConverter<C>) new EtymonConverter();
    }

    /**
     * A choice renderer for etymon objects.
     */
    private static class EtymonChoiceRenderer extends AbstractAutoCompleteTextRenderer<Etymon> {
        /**
         * Returns a text representation on an etymon object.
         *
         * @param etymon an etymon object
         * @return A string.
         */
        @Override
        protected String getTextValue(Etymon etymon) {
            return etymon.getName();
        }
    }

    /**
     * A converter renderer for etymon objects.
     */
    public static class EtymonConverter implements IConverter<Etymon> {
        /**
         * Converts a string to an object.
         *
         * @param value  a string value
         * @param locale a locale
         * @return An etymon object or null.
         * @throws ConversionException thrown when conversion fails
         */
        @Override
        public Etymon convertToObject(String value, Locale locale) throws ConversionException {
            return new EtymonService().findByName(value);
        }

        /**
         * Converts an object to a string.
         *
         * @param etymon an etymon object
         * @param locale  a locale
         * @return A string.
         */
        @Override
        public String convertToString(Etymon etymon, Locale locale) {
            return etymon.getName();
        }
    }
}
