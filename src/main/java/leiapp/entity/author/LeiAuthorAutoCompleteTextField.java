package leiapp.entity.author;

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
 * A text field for LEI authors displaying the label of the author object.
 */
public class LeiAuthorAutoCompleteTextField extends AutoCompleteTextField<Author> {
    /**
     * Creates a text field for author objects.
     *
     * @param id ID of the text field
     * @param model author model
     */
    public LeiAuthorAutoCompleteTextField(String id, IModel<Author> model) {
        super(id, model, Author.class, new AuthorChoiceRenderer(), new AutoCompleteSettings());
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
     * @return An iterator over matching author objects.
     */
    @Override
    protected Iterator<Author> getChoices(String input) {
        return new AuthorService().findLeiAuthorsByLabelStart(input, 10).iterator();
    }

    /**
     * Returns a converter for author objects.
     *
     * @param type class type
     * @param <C>  entity type
     * @return A converter.
     */
    @Override
    @SuppressWarnings("unchecked")
    public <C> IConverter<C> getConverter(Class<C> type) {
        return (IConverter<C>) new AuthorConverter();
    }

    /**
     * A choice renderer for author objects.
     */
    private static class AuthorChoiceRenderer extends AbstractAutoCompleteTextRenderer<Author> {
        /**
         * Returns a text representation on an author object.
         *
         * @param author an author object
         * @return A string.
         */
        @Override
        protected String getTextValue(Author author) {
            return author.getLabel();
        }
    }

    /**
     * A converter renderer for author objects.
     */
    public static class AuthorConverter implements IConverter<Author> {
        /**
         * Converts a string to an object.
         *
         * @param value  a string value
         * @param locale a locale
         * @return An author object or null.
         * @throws ConversionException thrown when conversion fails
         */
        @Override
        public Author convertToObject(String value, Locale locale) throws ConversionException {
            return new AuthorService().findByLabel(value);
        }

        /**
         * Converts an object to a string.
         *
         * @param author an author object
         * @param locale  a locale
         * @return A string.
         */
        @Override
        public String convertToString(Author author, Locale locale) {
            return author.getLabel();
        }
    }
}
