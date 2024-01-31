package leiapp.entity.molecule.meaning;

import leiapp.entity.article.Article;
import leiapp.entity.atom.Atom;
import leiapp.entity.molecule.Molecule;
import leiapp.entity.molecule.MoleculeService;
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
 * A auto-complete text area for short definition of senses.
 */
public class MoleculeShortDefinitionAutoCompleteTextArea extends TextArea<Molecule> {
    /**
     * The parent form.
     */
    private final Form<?> form;

    /**
     * Creates a auto-complete text area for short definition of senses.
     *
     * @param form a form
     */
    public MoleculeShortDefinitionAutoCompleteTextArea(Form<?> form) {
        super("molecule");
        add(new MoleculeShortDefinitionAutoCompleteBehavior(form));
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
                setConvertedInput(getConverter(Molecule.class).convertToObject(input, getLocale()));
            }
        }
    }

    /**
     * Returns a converter for molecules.
     *
     * @param type class type
     * @param <C>  entity type
     * @return A converter.
     */
    @Override
    @SuppressWarnings("unchecked")
    public <C> IConverter<C> getConverter(Class<C> type) {
        return (IConverter<C>) new MoleculeConverter();
    }

    /**
     * A converter for molecule objects.
     */
    public class MoleculeConverter implements IConverter<Molecule> {
        /**
         * Converts a string to an object.
         *
         * @param value  a string value
         * @param locale a locale
         * @return A sense object or null.
         * @throws ConversionException thrown when conversion fails
         */
        @Override
        public Molecule convertToObject(String value, Locale locale) throws ConversionException {
            Atom atom = (Atom) form.getDefaultModelObject();
            Article article = atom.getArticle();
            Molecule molecule = new MoleculeService().findMoleculeByShortDefinition(article, value);

            if (molecule == null) {
                molecule = new Molecule();

                molecule.setArticle(article);
                molecule.setBaseAtom(atom);
                molecule.setDefinition(value);
                molecule.setShortDefinition(value);
                molecule.setType(Molecule.Type.NORMAL);
            }

            return molecule;
        }

        /**
         * Converts an object to a string.
         *
         * @param molecule a molecule object
         * @param locale   a locale
         * @return A string.
         */
        @Override
        public String convertToString(Molecule molecule, Locale locale) {
            return molecule.getShortDefinition();
        }
    }
}
