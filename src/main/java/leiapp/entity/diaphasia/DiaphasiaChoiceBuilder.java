package leiapp.entity.diaphasia;

import org.apache.wicket.markup.html.form.DropDownChoice;
import org.apache.wicket.markup.html.form.IChoiceRenderer;
import org.apache.wicket.model.IModel;
import org.apache.wicket.model.LoadableDetachableModel;

import java.io.Serializable;
import java.util.List;

/**
 * A builder class for dropdown choices of diaphasia.
 */
public class DiaphasiaChoiceBuilder implements Serializable {
    /**
     * ID of form component.
     */
    private final String id;

    /**
     * A diaphasia model.
     */
    private final IModel<Diaphasia> model;

    /**
     * Creates a dropdown choice builder.
     *
     * @param id    ID of form component
     * @param model a model
     */
    public DiaphasiaChoiceBuilder(String id, IModel<Diaphasia> model) {
        this.id = id;
        this.model = model;
    }

    /**
     * Returns a list of choices.
     *
     * @return List of choices.
     */
    private List<Diaphasia> getChoices() {
        return new DiaphasiaService().getAll();
    }

    /**
     * Returns a renderer for choices.
     *
     * @return A renderer.
     */
    private IChoiceRenderer<Diaphasia> getRenderer() {
        return Diaphasia::getAbbreviation;
    }

    /**
     * Builds a dropdown choice for diaphasia.
     *
     * @return A DropDownChoice component.
     */
    public DropDownChoice<Diaphasia> build() {
        return new DropDownChoice<>(id, model, new LoadableDetachableModel<>() {
            @Override
            protected List<Diaphasia> load() {
                return getChoices();
            }
        }, getRenderer());
    }
}
