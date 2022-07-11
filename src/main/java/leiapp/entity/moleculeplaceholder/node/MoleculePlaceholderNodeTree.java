package leiapp.entity.moleculeplaceholder.node;

import leiapp.ui.tree.SelectableTreeContent;
import org.apache.wicket.Component;
import org.apache.wicket.extensions.markup.html.repeater.tree.ITreeProvider;
import org.apache.wicket.extensions.markup.html.repeater.tree.NestedTree;
import org.apache.wicket.model.IModel;

import java.util.Set;

/**
 * A selectable nested tree for molecule placeholders.
 */
public class MoleculePlaceholderNodeTree extends NestedTree<MoleculePlaceholderNode> {
    /**
     * Manages the selected node of a tree.
     */
    private final SelectableTreeContent<MoleculePlaceholderNode> content;

    /**
     * Creates a nested tree.
     *
     * @param id       ID of the tree
     * @param content  folder content manager
     * @param provider tree provider
     */
    public MoleculePlaceholderNodeTree(String id, SelectableTreeContent<MoleculePlaceholderNode> content,
                                       ITreeProvider<MoleculePlaceholderNode> provider) {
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
    public MoleculePlaceholderNodeTree(String id, SelectableTreeContent<MoleculePlaceholderNode> content,
                                       ITreeProvider<MoleculePlaceholderNode> provider,
                                       IModel<? extends Set<MoleculePlaceholderNode>> state) {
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
    protected Component newContentComponent(String id, IModel<MoleculePlaceholderNode> model) {
        return content.newContentComponent(id, MoleculePlaceholderNodeTree.this, model);
    }
}
