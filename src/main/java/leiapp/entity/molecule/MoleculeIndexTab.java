package leiapp.entity.molecule;

import leiapp.entity.article.Article;
import org.apache.wicket.authorization.Action;
import org.apache.wicket.authroles.authorization.strategies.role.annotations.AuthorizeAction;
import org.apache.wicket.extensions.markup.html.tabs.AbstractTab;
import org.apache.wicket.markup.html.WebMarkupContainer;
import org.apache.wicket.model.IModel;

/**
 * A tab for listing molecules of an article.
 */
@AuthorizeAction(action = Action.RENDER, roles = {"SIGNED_IN"})
public class MoleculeIndexTab extends AbstractTab {
    /**
     * Model of an article.
     */
    IModel<Article> model;

    /**
     * Creates a molecule tab.
     * @param model model of an article
     * @param title title of the tab
     */
    public MoleculeIndexTab(IModel<Article> model, IModel<String> title) {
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
        return new MoleculeIndexPanel(id, model);
    }
}
