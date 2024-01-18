package leiapp.entity.sense;

import leiapp.entity.atom.Atom;
import org.apache.wicket.extensions.ajax.markup.html.autocomplete.AbstractAutoCompleteTextRenderer;
import org.apache.wicket.extensions.ajax.markup.html.autocomplete.AutoCompleteBehavior;
import org.apache.wicket.markup.html.form.Form;

import java.util.Iterator;

/**
 * An auto-complete behavior for senses of atoms in an article.
 */
public class SenseAutoCompleteBehavior extends AutoCompleteBehavior<Sense> {
    /**
     * The parent form.
     */
    private final Form<?> form;

    /**
     * Creates an auto-complete behavior for senses of atoms in an article.
     *
     * @param form a form
     */
    public SenseAutoCompleteBehavior(Form<?> form) {
        super(new SenseRenderer());
        this.form = form;
    }

    /**
     * Returns choices for an input string.
     *
     * @param input input string
     * @return An iterator over matching atom senses.
     */
    @Override
    protected Iterator<Sense> getChoices(String input) {
        Atom atom = (Atom) form.getDefaultModelObject();

        return new SenseService().findArticleSenseByShortDefinitionStart(atom.getArticle(), input).iterator();
    }

    /**
     * A text renderer for senses of atoms.
     */
    private static class SenseRenderer extends AbstractAutoCompleteTextRenderer<Sense> {
        /**
         * Returns a text representation of an atom sense.
         *
         * @param sense a sense object
         * @return A string.
         */
        @Override
        protected String getTextValue(Sense sense) {
            return sense.getDefinition();
        }
    }
}
