package leiapp.entity.atom;

import leiapp.entity.article.Article;
import org.apache.wicket.extensions.ajax.markup.html.autocomplete.DefaultCssAutoCompleteTextField;
import org.apache.wicket.markup.head.CssHeaderItem;
import org.apache.wicket.markup.head.IHeaderResponse;
import org.apache.wicket.markup.html.form.Form;
import org.apache.wicket.markup.html.form.TextArea;
import org.apache.wicket.request.resource.CssResourceReference;
import org.apache.wicket.util.convert.ConversionException;
import org.apache.wicket.util.convert.IConverter;

import java.util.Locale;

/**
 * A auto-complete text area for atom definitions.
 */
public class AtomDefinitionAutoCompleteTextArea extends TextArea<AtomDefinition> {
    /**
     * The parent form.
     */
    private final Form<?> form;

    /**
     * Creates a auto-complete text area for atom definitions.
     *
     * @param form a form
     */
    public AtomDefinitionAutoCompleteTextArea(Form<?> form) {
        super("definition");
        add(new AtomDefinitionAutoCompleteBehavior(form));
        setConvertEmptyInputStringToNull(Boolean.TRUE);
        setOutputMarkupId(true);

        this.form = form;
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
     * Converts input to converted input.
     */
    @Override
    public void convertInput() {
        String input = getInput();

        if (input != null) {
            if (input.isEmpty()) {
                if (getConvertEmptyInputStringToNull()) {
                    setConvertedInput(null);
                }
            } else {
                setConvertedInput(getConverter(AtomDefinition.class).convertToObject(input, getLocale()));
            }
        }
    }

    /**
     * Returns a converter for atom definition objects.
     *
     * @param type class type
     * @param <C>  entity type
     * @return A converter.
     */
    @Override
    @SuppressWarnings("unchecked")
    public <C> IConverter<C> getConverter(Class<C> type) {
        return (IConverter<C>) new AtomDefinitionConverter();
    }

    /**
     * A converter for atom definition objects.
     */
    public class AtomDefinitionConverter implements IConverter<AtomDefinition> {
        /**
         * Converts a string to an object.
         *
         * @param value  a string value
         * @param locale a locale
         * @return An atom definition object or null.
         * @throws ConversionException thrown when conversion fails
         */
        @Override
        public AtomDefinition convertToObject(String value, Locale locale) throws ConversionException {
            Atom atom = (Atom) form.getDefaultModelObject();
            Article article = atom.getArticle();
            AtomDefinition definition = new AtomDefinitionService().findByAtomDefinitionString(article, value);

            if (definition == null) {
                definition = new AtomDefinition();

                definition.setArticle(article);
                definition.setDefinition(value);
            }

            return definition;
        }

        /**
         * Converts an object to a string.
         *
         * @param definition an atom definition object
         * @param locale  a locale
         * @return A string.
         */
        @Override
        public String convertToString(AtomDefinition definition, Locale locale) {
            return definition.getDefinition();
        }
    }
}
