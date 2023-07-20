package leiapp.entity.bibliography.composite.public2;

import org.apache.wicket.ajax.AjaxRequestTarget;
import org.apache.wicket.ajax.markup.html.AjaxLink;
import org.apache.wicket.model.CompoundPropertyModel;
import org.apache.wicket.model.IModel;

/**
 * A button for bibliography descriptions.
 */
public class PublicDescriptionButton extends AjaxLink<PublicCompositeBibliography2> {
    /**
     * The description panel.
     */
    private final PublicDescriptionOffCanvasPanel panel;

    /**
     * Creates a button.
     *
     * @param model model of row
     * @param panel description panel
     */
    public PublicDescriptionButton(IModel<PublicCompositeBibliography2> model, PublicDescriptionOffCanvasPanel panel) {
        super("descriptionButton", model);
        this.panel = panel;
    }

    /**
     * Called on click.
     *
     * @param target target that produces an Ajax response
     */
    @Override
    public void onClick(AjaxRequestTarget target) {
        panel.show(target, new CompoundPropertyModel<>(getModel()));
    }
}
