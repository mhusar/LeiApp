package leiapp.entity.molecule.node;

import leiapp.entity.article.ArticlePlaceholder;
import org.apache.wicket.extensions.markup.html.repeater.tree.ITreeProvider;
import org.apache.wicket.extensions.markup.html.repeater.tree.NestedTree;
import org.apache.wicket.markup.html.panel.Panel;
import org.apache.wicket.model.IModel;

/**
 * A panel used to edit molecule placeholder nodes.
 */
public class MoleculePlaceholderNodeEditPanel extends Panel {
    /**
     * Model of an article.
     */
    private final IModel<ArticlePlaceholder> model;

    /**
     * Creates a molecule placeholder node edit panel.
     *
     * @param id    ID of the panel
     * @param model model of an article
     */
    public MoleculePlaceholderNodeEditPanel(String id, IModel<ArticlePlaceholder> model) {
        super(id);
        this.model = model;
        ITreeProvider<MoleculePlaceholderNode> treeProvider = new MoleculePlaceholderNodeTreeProvider(model);
        NestedTree<MoleculePlaceholderNode> nestedTree = new MoleculePlaceholderNodeTree("tree", treeProvider);

        add(nestedTree.setOutputMarkupId(true));
    }
}
