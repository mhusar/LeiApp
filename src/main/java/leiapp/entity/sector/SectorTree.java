package leiapp.entity.sector;

import leiapp.ui.tree.ISelectableTreeProvider;
import leiapp.ui.tree.SelectableTreeContent;
import org.apache.wicket.Component;
import org.apache.wicket.extensions.markup.html.repeater.tree.NestedTree;
import org.apache.wicket.model.IModel;

import java.util.Set;

/**
 * A selectable nested tree for sectors.
 */
public class SectorTree extends NestedTree<Sector> {
    /**
     * Manages the selected sector of a tree.
     */
    private final SelectableTreeContent<Sector> content;

    /**
     * Creates a nested tree.
     *
     * @param id       ID of the tree
     * @param content  folder content manager
     * @param provider tree provider
     */
    public SectorTree(String id, SelectableTreeContent<Sector> content, ISelectableTreeProvider<Sector> provider) {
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
    public SectorTree(String id, SelectableTreeContent<Sector> content, ISelectableTreeProvider<Sector> provider,
                      IModel<? extends Set<Sector>> state) {
        super(id, provider, state);
        this.content = content;
    }

    /**
     * Creates a new content component
     *
     * @param id    ID of the component
     * @param model sector model
     * @return A component.
     */
    @Override
    protected Component newContentComponent(String id, IModel<Sector> model) {
        return content.newContentComponent(id, SectorTree.this, model);
    }
}
