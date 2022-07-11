package leiapp.entity.atom;

import leiapp.entity.article.ArticlePlaceholder;
import leiapp.entity.molecule.MoleculePlaceholderIndexPanel;
import org.apache.wicket.authorization.Action;
import org.apache.wicket.authroles.authorization.strategies.role.annotations.AuthorizeAction;
import org.apache.wicket.extensions.markup.html.tabs.AbstractTab;
import org.apache.wicket.markup.html.WebMarkupContainer;
import org.apache.wicket.model.IModel;

/**
 * A tab for atoms.
 */
@AuthorizeAction(action = Action.RENDER, roles = {"SIGNED_IN"})
public class AtomTab extends AbstractTab {
    /**
     * Model of an article.
     */
    IModel<ArticlePlaceholder> model;

    /**
     * Creates an atom tab.
     *
     * @param model model of an article
     * @param title title of the tab
     */
    public AtomTab(IModel<ArticlePlaceholder> model, IModel<String> title) {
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
        return new AtomIndexPanel(id, model);
    }
}
