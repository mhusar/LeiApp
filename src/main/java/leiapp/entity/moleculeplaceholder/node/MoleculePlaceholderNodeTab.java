package leiapp.entity.moleculeplaceholder.node;

import leiapp.entity.article.ArticlePlaceholder;
import org.apache.wicket.authorization.Action;
import org.apache.wicket.authroles.authorization.strategies.role.annotations.AuthorizeAction;
import org.apache.wicket.extensions.markup.html.tabs.AbstractTab;
import org.apache.wicket.markup.html.WebMarkupContainer;
import org.apache.wicket.model.IModel;

/**
 * A tab for molecule nodes.
 */
@AuthorizeAction(action = Action.RENDER, roles = {"SIGNED_IN"})
public class MoleculePlaceholderNodeTab extends AbstractTab {
    /**
     * Model of an article.
     */
    IModel<ArticlePlaceholder> model;

    /**
     * Creates a molecule node tab.
     *  @param model model of an article
     * @param title title of the tab
     */
    public MoleculePlaceholderNodeTab(IModel<ArticlePlaceholder> model, IModel<String> title) {
        super(title);
        this.model = model;
    }

    /**
     * Returns a panel for tab content.
     * 
     * @param id ID of the panel
     * @return A panel.
     */
    @Override
    public WebMarkupContainer getPanel(String id) {
        return new MoleculePlaceholderNodeIndexPanel(id, model);
    }
}
