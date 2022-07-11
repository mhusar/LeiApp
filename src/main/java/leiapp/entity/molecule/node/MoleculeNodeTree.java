package leiapp.entity.molecule.node;

import leiapp.ui.tree.ISelectableTreeProvider;
import leiapp.ui.tree.SelectableTreeContent;
import org.apache.wicket.Component;
import org.apache.wicket.extensions.markup.html.repeater.tree.ITreeProvider;
import org.apache.wicket.extensions.markup.html.repeater.tree.NestedTree;
import org.apache.wicket.model.IModel;

import java.util.Set;

/**
 * A selectable nested tree for molecules.
 */
public class MoleculeNodeTree extends NestedTree<MoleculeNode> {
    /**
     * Manages the selected node of a tree.
     */
    private final SelectableTreeContent<MoleculeNode> content;

    /**
     * Creates a nested tree.
     *
     * @param id       ID of the tree
     * @param content  folder content manager
     * @param provider tree provider
     */
    public MoleculeNodeTree(String id, SelectableTreeContent<MoleculeNode> content,
                            ISelectableTreeProvider<MoleculeNode> provider) {
        this(id, content, provider, null);
    }

    /**
     * Creates a nested tree.
     *
     * @param id       ID of the tree
     * @param content  folder content manager
     * @param provider tree provider
     * @param state    initial state
     */
    public MoleculeNodeTree(String id, SelectableTreeContent<MoleculeNode> content,
                            ISelectableTreeProvider<MoleculeNode> provider, IModel<? extends Set<MoleculeNode>> state) {
        super(id, provider, state);
        this.content = content;
    }

    /**
     * Creates a new content component
     *
     * @param id    ID of the component
     * @param model node model
     * @return A component.
     */
    @Override
    protected Component newContentComponent(String id, IModel<MoleculeNode> model) {
        return content.newContentComponent(id, MoleculeNodeTree.this, model);
    }
}
