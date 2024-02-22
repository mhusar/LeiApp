package leiapp.entity.sense;

import leiapp.entity.atom.Atom;
import org.apache.wicket.extensions.ajax.markup.html.autocomplete.AbstractAutoCompleteTextRenderer;
import org.apache.wicket.extensions.ajax.markup.html.autocomplete.AutoCompleteBehavior;
import org.apache.wicket.markup.html.form.Form;

import java.util.Iterator;

/**
 * An auto-complete behavior for short definitions of senses.
 */
public class SenseShortDefinitionAutoCompleteBehavior extends AutoCompleteBehavior<Sense> {
    /**
     * The parent form.
     */
    private final Form<?> form;

    /**
     * Creates an auto-complete behavior for short definitions of senses.
     *
     * @param form a form
     */
    public SenseShortDefinitionAutoCompleteBehavior(Form<?> form) {
        super(new ShortDefinitionRenderer());
        this.form = form;
    }

    /**
     * Returns choices for an input string.
     *
     * @param input input string
     * @return An iterator over matching senses.
     */
    @Override
    protected Iterator<Sense> getChoices(String input) {
        Atom atom = (Atom) form.getDefaultModelObject();

        return new SenseService().findSensesByShortDefinitionStart(atom.getArticle(), input).iterator();
    }

    /**
     * A text renderer for short definitions of senses.
     */
    private static class ShortDefinitionRenderer extends AbstractAutoCompleteTextRenderer<Sense> {
        /**
         * Returns a text representation of a short definition.
         *
         * @param sense a sense object
         * @return A string.
         */
        @Override
        protected String getTextValue(Sense sense) {
            return sense.getShortDefinition();
        }
    }
}
