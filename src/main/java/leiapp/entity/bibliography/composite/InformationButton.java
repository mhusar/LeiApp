package leiapp.entity.bibliography.composite;

import org.apache.wicket.ajax.AjaxRequestTarget;
import org.apache.wicket.ajax.markup.html.AjaxLink;
import org.apache.wicket.model.CompoundPropertyModel;
import org.apache.wicket.model.IModel;

/**
 * A button for bibliography information.
 */
public class InformationButton extends AjaxLink<CompositeBibliography> {
    /**
     * The information panel.
     */
    private final InformationOffCanvasPanel panel;

    /**
     * Creates a button.
     *
     * @param model model of row
     */
    public InformationButton(IModel<CompositeBibliography> model, InformationOffCanvasPanel panel) {
        super("informationButton", model);
        this.panel = panel;

        if (model.getObject().getBibliographyInformationId() == null) {
            setVisible(false);
        }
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
