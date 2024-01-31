package leiapp.entity.molecule.meaning;

import leiapp.entity.atom.Atom;
import leiapp.entity.molecule.Molecule;
import leiapp.entity.molecule.MoleculeService;
import org.apache.wicket.extensions.ajax.markup.html.autocomplete.AbstractAutoCompleteTextRenderer;
import org.apache.wicket.extensions.ajax.markup.html.autocomplete.AutoCompleteBehavior;
import org.apache.wicket.markup.html.form.Form;

import java.util.Iterator;

/**
 * An auto-complete behavior for short definitions of molecules.
 */
public class MoleculeShortDefinitionAutoCompleteBehavior extends AutoCompleteBehavior<Molecule> {
    /**
     * The parent form.
     */
    private final Form<?> form;

    /**
     * Creates an auto-complete behavior for short definitions of molecules.
     *
     * @param form a form
     */
    public MoleculeShortDefinitionAutoCompleteBehavior(Form<?> form) {
        super(new ShortDefinitionRenderer());
        this.form = form;
    }

    /**
     * Returns choices for an input string.
     *
     * @param input input string
     * @return An iterator over matching molecules.
     */
    @Override
    protected Iterator<Molecule> getChoices(String input) {
        Atom atom = (Atom) form.getDefaultModelObject();

        return new MoleculeService().findMoleculesByShortDefinitionStart(atom.getArticle(), input).iterator();
    }

    /**
     * A text renderer for short definitions of molecules.
     */
    private static class ShortDefinitionRenderer extends AbstractAutoCompleteTextRenderer<Molecule> {
        /**
         * Returns a text representation of a short definition.
         *
         * @param molecule a molecule object
         * @return A string.
         */
        @Override
        protected String getTextValue(Molecule molecule) {
            return molecule.getShortDefinition();
        }
    }
}
