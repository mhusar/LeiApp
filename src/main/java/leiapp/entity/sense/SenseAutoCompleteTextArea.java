package leiapp.entity.sense;

import leiapp.entity.article.Article;
import leiapp.entity.atom.Atom;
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
 * A auto-complete text area for senses.
 */
public class SenseAutoCompleteTextArea extends TextArea<Sense> {
    /**
     * The parent form.
     */
    private final Form<?> form;

    /**
     * Creates a auto-complete text area for senses.
     *
     * @param form a form
     */
    public SenseAutoCompleteTextArea(Form<?> form) {
        super("sense");
        add(new SenseAutoCompleteBehavior(form));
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
                setConvertedInput(getConverter(Sense.class).convertToObject(input, getLocale()));
            }
        }
    }

    /**
     * Returns a converter for sense objects.
     *
     * @param type class type
     * @param <C>  entity type
     * @return A converter.
     */
    @Override
    @SuppressWarnings("unchecked")
    public <C> IConverter<C> getConverter(Class<C> type) {
        return (IConverter<C>) new SenseConverter();
    }

    /**
     * A converter for sense objects.
     */
    public class SenseConverter implements IConverter<Sense> {
        /**
         * Converts a string to an object.
         *
         * @param value  a string value
         * @param locale a locale
         * @return A sense object or null.
         * @throws ConversionException thrown when conversion fails
         */
        @Override
        public Sense convertToObject(String value, Locale locale) throws ConversionException {
            Atom atom = (Atom) form.getDefaultModelObject();
            Article article = atom.getArticle();
            Sense sense = new SenseService().findArticleSenseByShortDefinition(article, value);

            if (sense == null) {
                sense = new Sense();

                sense.setArticle(article);
                sense.setDefinition(value);
                sense.setShortDefinition(value);
            }

            return sense;
        }

        /**
         * Converts an object to a string.
         *
         * @param sense  a sense object
         * @param locale a locale
         * @return A string.
         */
        @Override
        public String convertToString(Sense sense, Locale locale) {
            return sense.getShortDefinition();
        }
    }
}
