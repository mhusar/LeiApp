package leiapp.entity.moleculeplaceholder.node;

import leiapp.entity.article.ArticlePlaceholder;
import org.apache.wicket.extensions.markup.html.repeater.tree.ITreeProvider;
import org.apache.wicket.model.IModel;
import org.apache.wicket.model.Model;

import java.util.Iterator;

/**
 * A tree provider for molecule placeholder nodes.
 */
public class MoleculePlaceholderNodeTreeProvider implements ITreeProvider<MoleculePlaceholderNode> {
    /**
     * Model of parent article.
     */
    private final IModel<ArticlePlaceholder> model;

    /**
     * Creates a tree provider for molecule placeholder nodes.
     *
     * @param model model of parent article
     */
    public MoleculePlaceholderNodeTreeProvider(IModel<ArticlePlaceholder> model) {
        this.model = model;
    }

    /**
     * Detaches models of the tree.
     */
    @Override
    public void detach() {
    }

    /**
     * Returns the root nodes of the tree.
     *
     * @return An iterator over molecule placeholder nodes.
     */
    @Override
    public Iterator<? extends MoleculePlaceholderNode> getRoots() {
        return new MoleculePlaceholderNodeService().getRoots(model.getObject()).iterator();
    }

    /**
     * Determines if a node has children.
     *
     * @param node a node
     * @return True or false.
     */
    @Override
    public boolean hasChildren(MoleculePlaceholderNode node) {
        return new MoleculePlaceholderNodeService().getChildren(node).size() > 0;
    }

    /**
     * Returns the children of a molecule placeholder node.
     *
     * @param node a node
     * @return An iterator over a list of nodes.
     */
    @Override
    public Iterator<? extends MoleculePlaceholderNode> getChildren(MoleculePlaceholderNode node) {
        return new MoleculePlaceholderNodeService().getChildren(node).iterator();
    }

    /**
     * Create a model for a molecule placeholder node.
     *
     * @param node a node
     * @return A molecule placeholder node model.
     */
    @Override
    public IModel<MoleculePlaceholderNode> model(MoleculePlaceholderNode node) {
        return Model.of(node);
    }
}
