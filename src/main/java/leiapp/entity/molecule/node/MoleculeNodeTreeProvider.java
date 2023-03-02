package leiapp.entity.molecule.node;

import leiapp.entity.article.Article;
import leiapp.ui.tree.ISelectableTreeProvider;
import org.apache.wicket.model.IModel;
import org.apache.wicket.model.Model;

import java.util.Iterator;

/**
 * A tree provider for molecule nodes.
 */
public class MoleculeNodeTreeProvider implements ISelectableTreeProvider<MoleculeNode> {
    /**
     * Model of parent article.
     */
    private final IModel<Article> model;

    /**
     * Creates a tree provider for molecule nodes.
     *
     * @param model model of parent article
     */
    public MoleculeNodeTreeProvider(IModel<Article> model) {
        this.model = model;
    }

    /**
     * Detaches models of the tree.
     */
    @Override
    public void detach() {
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public IModel<MoleculeNode> getDefaultSelected() throws IllegalStateException {
        Iterator<? extends MoleculeNode> iterator = getRoots();

        if (iterator.hasNext()) {
            MoleculeNode rootNode = getRoots().next();
            Iterator<? extends MoleculeNode> childIterator = getChildren(rootNode);

            if (childIterator.hasNext()) {
                MoleculeNode firstChildOfRootNode = childIterator.next();

                return model(firstChildOfRootNode);
            }
        }

        throw new IllegalStateException();
    }

    /**
     * Returns the root nodes of the tree.
     *
     * @return An iterator over molecule nodes.
     * @throws IllegalStateException throws an exception if there is no article
     */
    @Override
    public Iterator<? extends MoleculeNode> getRoots() throws IllegalStateException {
        if (model != null && model.getObject() != null) {
            new MoleculeNodeService().getRoots(model.getObject());

            return new MoleculeNodeService().getRoots(model.getObject()).iterator();
        }

        throw new IllegalStateException();
    }

    /**
     * Determines if a node has children.
     *
     * @param node a node
     * @return True or false.
     */
    @Override
    public boolean hasChildren(MoleculeNode node) {
        return new MoleculeNodeService().getChildren(node).size() > 0;
    }

    /**
     * Returns the children of a molecule node.
     *
     * @param node a node
     * @return An iterator over a list of nodes.
     */
    @Override
    public Iterator<? extends MoleculeNode> getChildren(MoleculeNode node) {
        return new MoleculeNodeService().getChildren(node).iterator();
    }

    /**
     * Create a model for a molecule node.
     *
     * @param node a node
     * @return A molecule node model.
     */
    @Override
    public IModel<MoleculeNode> model(MoleculeNode node) {
        return Model.of(node);
    }
}
