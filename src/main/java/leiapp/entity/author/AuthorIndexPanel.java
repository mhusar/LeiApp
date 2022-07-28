package leiapp.entity.author;

import leiapp.entity.article.Article;
import org.apache.wicket.authorization.Action;
import org.apache.wicket.authroles.authorization.strategies.role.annotations.AuthorizeAction;
import org.apache.wicket.markup.html.panel.Panel;
import org.apache.wicket.model.IModel;

/**
 * An index panel that lists authors of an article in a data table.
 */
@AuthorizeAction(action = Action.RENDER, roles = {"SIGNED_IN"})
public class AuthorIndexPanel extends Panel {
    /**
     * Model of an article.
     */
    private final IModel<Article> model;

    /**
     * Creates an author index panel.
     *
     * @param id ID of the panel
     * @param model model of an article
     */
    public AuthorIndexPanel(String id, IModel<Article> model) {
        super(id);
        this.model = model;
    }
}
