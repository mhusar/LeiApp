package leiapp.entity.atom;

import leiapp.entity.article.Article;
import org.apache.wicket.authorization.Action;
import org.apache.wicket.authroles.authorization.strategies.role.annotations.AuthorizeAction;
import org.apache.wicket.extensions.markup.html.tabs.AbstractTab;
import org.apache.wicket.markup.html.WebMarkupContainer;
import org.apache.wicket.model.IModel;

/**
 * A tab for listing atoms of an article.
 */
@AuthorizeAction(action = Action.RENDER, roles = {"SIGNED_IN"})
public class AtomIndexTab extends AbstractTab {
    /**
     * Model of an article.
     */
    IModel<Article> model;

    /**
     * Type of atoms.
     */
    private final AtomType.Type type;

    /**
     * Creates an atom tab.
     *
     * @param model model of an article
     * @param title title of the tab
     */
    public AtomIndexTab(IModel<Article> model, IModel<String> title, AtomType.Type type) {
        super(title);
        this.model = model;
        this.type = type;
    }

    /**
     * Returns a panel for tab content.
     * 
     * @param id ID of the panel
     * @return A panel.
     */
    @Override
    public WebMarkupContainer getPanel(String id) {
        return new EditableAtomIndexPanel(id, model, type);
    }
}
