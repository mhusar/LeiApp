package leiapp.entity.atom;

import org.apache.wicket.extensions.ajax.markup.html.autocomplete.AbstractAutoCompleteTextRenderer;
import org.apache.wicket.extensions.ajax.markup.html.autocomplete.AutoCompleteBehavior;
import org.apache.wicket.markup.html.form.Form;

import java.util.Iterator;

/**
 * An auto-complete behavior for definitions of atoms in an article.
 */
public class AtomDefinitionAutoCompleteBehavior extends AutoCompleteBehavior<String> {
    /**
     * The parent form.
     */
    private final Form<?> form;

    /**
     * Creates an auto-complete behavior for definitions of atoms in an article.
     *
     * @param form a form
     */
    public AtomDefinitionAutoCompleteBehavior(Form<?> form) {
        super(new AtomDefinitionRenderer());
        this.form = form;
    }

    /**
     * Returns choices for an input string.
     *
     * @param input input string
     * @return An iterator over matching language geography objects.
     */
    @Override
    protected Iterator<String> getChoices(String input) {
        Atom atom = (Atom) form.getDefaultModelObject();

        return new AtomService().getAtomDefinitionsOfArticle(atom.getArticle(), input).iterator();
    }

    /**
     * A text renderer for definitions of atoms.
     */
    private static class AtomDefinitionRenderer extends AbstractAutoCompleteTextRenderer<String> {
        /**
         * Returns a text representation on a language geography object.
         *
         * @param definition a definition string
         * @return A string.
         */
        @Override
        protected String getTextValue(String definition) {
            return definition;
        }
    }
}
