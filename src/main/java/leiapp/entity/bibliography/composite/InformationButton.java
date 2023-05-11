package leiapp.entity.bibliography.composite;

import org.apache.wicket.ajax.AjaxRequestTarget;
import org.apache.wicket.ajax.markup.html.AjaxLink;
import org.apache.wicket.model.IModel;

/**
 * A button for bibliography information.
 */
public class InformationButton extends AjaxLink<CompositeBibliography> {
    /**
     * Creates a button.
     *
     * @param model model of row
     */
    public InformationButton(IModel<CompositeBibliography> model) {
        super("informationButton", model);
    }

    /**
     * Called on click.
     *
     * @param target target that produces an Ajax response
     */
    @Override
    public void onClick(AjaxRequestTarget target) {
    }
}
