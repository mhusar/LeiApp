package leiapp.entity.grammcat;

import org.apache.wicket.markup.html.form.DropDownChoice;
import org.apache.wicket.markup.html.form.IChoiceRenderer;
import org.apache.wicket.model.IModel;
import org.apache.wicket.model.LoadableDetachableModel;

import java.io.Serializable;
import java.util.List;

/**
 * A builder class for dropdown choices of grammatical categories.
 */
public class GrammCatChoiceBuilder implements Serializable {
    /**
     * ID of form component.
     */
    private final String id;

    /**
     * A grammatical category model.
     */
    private final IModel<GrammCat> model;

    /**
     * Creates a dropdown choice builder.
     *
     * @param id    ID of form component
     * @param model a model
     */
    public GrammCatChoiceBuilder(String id, IModel<GrammCat> model) {
        this.model = model;
        this.id = id;
    }

    /**
     * Returns a list of choices.
     *
     * @return List of choices.
     */
    private List<GrammCat> getChoices() {
        return new GrammCatService().getAll();
    }

    /**
     * Returns a renderer for choices.
     *
     * @return A renderer.
     */
    private IChoiceRenderer<GrammCat> getRenderer() {
        return GrammCat::getAbbreviation;
    }

    /**
     * Builds a dropdown choice for grammatical categories.
     *
     * @return A DropDownChoice component.
     */
    public DropDownChoice<GrammCat> build() {
        return new DropDownChoice<>(id, model, new LoadableDetachableModel<>() {
            @Override
            protected List<GrammCat> load() {
                return getChoices();
            }
        }, getRenderer());
    }
}
