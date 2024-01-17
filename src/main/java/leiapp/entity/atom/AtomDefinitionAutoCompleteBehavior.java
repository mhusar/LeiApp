package leiapp.entity.atom;

import org.apache.wicket.extensions.ajax.markup.html.autocomplete.AbstractAutoCompleteTextRenderer;
import org.apache.wicket.extensions.ajax.markup.html.autocomplete.AutoCompleteBehavior;
import org.apache.wicket.markup.html.form.Form;

import java.util.Iterator;

/**
 * An auto-complete behavior for definitions of atoms in an article.
 */
public class AtomDefinitionAutoCompleteBehavior extends AutoCompleteBehavior<AtomDefinition> {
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
     * @return An iterator over matching atom definitions.
     */
    @Override
    protected Iterator<AtomDefinition> getChoices(String input) {
        Atom atom = (Atom) form.getDefaultModelObject();

        return new AtomDefinitionService().getAtomDefinitionsOfArticle(atom.getArticle(), input).iterator();
    }

    /**
     * A text renderer for definitions of atoms.
     */
    private static class AtomDefinitionRenderer extends AbstractAutoCompleteTextRenderer<AtomDefinition> {
        /**
         * Returns a text representation of an atom definition.
         *
         * @param definition a definition string
         * @return A string.
         */
        @Override
        protected String getTextValue(AtomDefinition definition) {
            return definition.getDefinition();
        }
    }
}
