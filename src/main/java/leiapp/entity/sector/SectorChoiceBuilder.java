package leiapp.entity.sector;

import org.apache.wicket.markup.html.form.DropDownChoice;
import org.apache.wicket.markup.html.form.Form;
import org.apache.wicket.markup.html.form.IChoiceRenderer;
import org.apache.wicket.model.LoadableDetachableModel;
import org.apache.wicket.model.PropertyModel;

import java.io.Serializable;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

/**
 * A builder class for dropdown choices of bibliography origins.
 */
public class SectorChoiceBuilder implements Serializable {
    /**
     * The parent form.
     */
    private final Form<?> form;

    /**
     * Creates a choice builder.
     *
     * @param form the parent form
     */
    public SectorChoiceBuilder(Form<?> form) {
        this.form = form;
    }

    /**
     * Returns a list of choices.
     *
     * @return List of choices.
     */
    private List<Sector> getChoices() {
        return new SectorService().getAll().stream()
                .filter(s -> s.getType() == Sector.Type.NORMAL)
                .sorted(Comparator.comparing(Sector::getName))
                .collect(Collectors.toList());
    }

    /**
     * Returns a renderer for choices.
     *
     * @return A renderer.
     */
    private IChoiceRenderer<Sector> getRenderer() {
        return Sector::getName;
    }

    /**
     * Builds a dropdown choice for bibliography origins.
     *
     * @return A DropDownChoice component.
     */
    public DropDownChoice<Sector> build() {
        return new DropDownChoice<>("sector",
                new PropertyModel<>(form.getDefaultModel(), "sector"),
                new LoadableDetachableModel<>() {
                    @Override
                    protected List<Sector> load() {
                        return getChoices();
                    }
                }, getRenderer());
    }
}
