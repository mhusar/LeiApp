package leiapp.entity.bibliography;

import org.apache.wicket.markup.html.form.DropDownChoice;
import org.apache.wicket.markup.html.form.Form;
import org.apache.wicket.markup.html.form.IChoiceRenderer;
import org.apache.wicket.model.LoadableDetachableModel;
import org.apache.wicket.model.PropertyModel;

import java.io.Serializable;
import java.util.Arrays;
import java.util.List;

/**
 * A builder class for dropdown choices of bibliography origins.
 */
public class BibliographyOriginChoiceBuilder implements Serializable {
    /**
     * The parent form.
     */
    private final Form<?> form;

    /**
     * Creates a choice builder.
     *
     * @param form the parent form
     */
    public BibliographyOriginChoiceBuilder(Form<?> form) {
        this.form = form;
    }

    /**
     * Returns a list of choices.
     *
     * @return List of choices.
     */
    private List<BibliographyOrigin.Origin> getChoices() {
        return Arrays.asList(BibliographyOrigin.Origin.values());
    }

    /**
     * Returns a renderer for choices.
     *
     * @return A renderer.
     */
    private IChoiceRenderer<BibliographyOrigin.Origin> getRenderer() {
        return BibliographyOrigin.Origin::name;
    }

    /**
     * Builds a dropdown choice for bibliography origins.
     *
     * @return A DropDownChoice component.
     */
    public DropDownChoice<BibliographyOrigin.Origin> build() {
        return new DropDownChoice<>("origin",
                new PropertyModel<>(form.getDefaultModel(), "origin"),
                new LoadableDetachableModel<>() {
                    @Override
                    protected List<BibliographyOrigin.Origin> load() {
                        return getChoices();
                    }
                }, getRenderer());
    }
}
