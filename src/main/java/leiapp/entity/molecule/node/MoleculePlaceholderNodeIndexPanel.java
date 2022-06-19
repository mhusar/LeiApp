package leiapp.entity.molecule.node;

import leiapp.entity.article.ArticlePlaceholder;
import org.apache.wicket.ajax.AjaxRequestTarget;
import org.apache.wicket.ajax.markup.html.AjaxLink;
import org.apache.wicket.extensions.markup.html.repeater.tree.ITreeProvider;
import org.apache.wicket.extensions.markup.html.repeater.tree.NestedTree;
import org.apache.wicket.markup.html.panel.Panel;
import org.apache.wicket.model.CompoundPropertyModel;
import org.apache.wicket.model.IModel;

import java.util.Iterator;

/**
 * A panel used to edit molecule placeholder nodes.
 */
public class MoleculePlaceholderNodeIndexPanel extends Panel {
    /**
     * Model of an article.
     */
    private final IModel<ArticlePlaceholder> model;

    /**
     * An edit panel for molecule placeholder nodes.
     */
    private final MoleculePlaceholderNodeEditPanel editPanel;

    /**
     * A selectable nested tree for molecule placeholders.
     */
    private final NestedTree<MoleculePlaceholderNode> nestedTree;

    /**
     * Creates a molecule placeholder node edit panel.
     *
     * @param id    ID of the panel
     * @param model model of an article
     */
    public MoleculePlaceholderNodeIndexPanel(String id, IModel<ArticlePlaceholder> model) {
        super(id);
        this.model = model;
        ITreeProvider<MoleculePlaceholderNode> treeProvider = new MoleculePlaceholderNodeTreeProvider(model);
        nestedTree = new MoleculePlaceholderNodeTree("tree", treeProvider);
        editPanel = new MoleculePlaceholderNodeEditPanel(nestedTree);

        add(this.nestedTree.setOutputMarkupId(true));
        add(editPanel);
        add(new NewButton());
    }

    /**
     * A button which runs a molecule placeholder node edit form to create a new molecule placeholder node.
     */
    private class NewButton extends AjaxLink<Void> {
        /**
         * Creates a button.
         */
        public NewButton() {
            super("new");
        }

        /**
         * Called on button click.
         */
        @Override
        public void onClick(AjaxRequestTarget target) {
            MoleculePlaceholderNode node = new MoleculePlaceholderNode();
            Iterator<? extends MoleculePlaceholderNode> rootIterator = nestedTree.getProvider().getRoots();

            node.setArticle(model.getObject());

            if (rootIterator.hasNext()) {
                MoleculePlaceholderNode lastRootNode = null;

                while (rootIterator.hasNext()) {
                    lastRootNode = rootIterator.next();
                }

                node.setIndex(lastRootNode.getIndex() + 1);
            } else {
                node.setIndex(0);
            }

            editPanel.show(target, new CompoundPropertyModel<>(node));
        }
    }
}
