package leiapp.entity.molecule.node;

import leiapp.entity.article.ArticlePlaceholder;
import leiapp.ui.tree.SelectableTreeContent;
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
    private final NestedTree<MoleculePlaceholderNode> tree;

    /**
     * Manages the selected node of a tree.
     */
    private final SelectableTreeContent<MoleculePlaceholderNode> content;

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
        content = new MoleculePlaceholderNodeTreeContent(treeProvider);
        tree = new MoleculePlaceholderNodeTree("tree", content, treeProvider);
        editPanel = new MoleculePlaceholderNodeEditPanel(tree);

        add(this.tree.setOutputMarkupId(true));
        add(editPanel);
        add(new CreateButton());
        add(new DeleteButton());
        add(new EditButton());
    }

    /**
     * A button which runs a molecule placeholder node edit form to create a new molecule placeholder node.
     */
    private class CreateButton extends AjaxLink<Void> {
        /**
         * Creates a button.
         */
        public CreateButton() {
            super("createButton");
        }

        /**
         * Called on button click.
         */
        @Override
        public void onClick(AjaxRequestTarget target) {
            MoleculePlaceholderNode node = new MoleculePlaceholderNode();
            IModel<MoleculePlaceholderNode> selectedNodeModel = content.getSelected();
            Iterator<? extends MoleculePlaceholderNode> iterator;

            node.setArticle(model.getObject());

            if (selectedNodeModel != null) { // will be a child node
                MoleculePlaceholderNode parentNode = selectedNodeModel.getObject();
                iterator = tree.getProvider().getChildren(parentNode);

                node.setParent(parentNode);
            } else { // will be a root node
                iterator = tree.getProvider().getRoots();
            }

            // set node index
            if (iterator.hasNext()) {
                MoleculePlaceholderNode lastNode = null;

                while (iterator.hasNext()) {
                    lastNode = iterator.next();
                }

                node.setIndex(lastNode.getIndex() + 1);
            } else {
                node.setIndex(0);
            }

            editPanel.show(target, new CompoundPropertyModel<>(node));
        }
    }

    /**
     * A button which deletes a molecule placeholder node.
     */
    private class DeleteButton extends AjaxLink<Void> {
        /**
         * Creates a button.
         */
        public DeleteButton() {
            super("deleteButton");
        }

        /**
         * Called on button click.
         */
        @Override
        public void onClick(AjaxRequestTarget target) {
            IModel<MoleculePlaceholderNode> selectedNodeModel = content.getSelected();
            MoleculePlaceholderNode selectedNode = selectedNodeModel.getObject();

            if (selectedNodeModel != null) {
                boolean hasChildren = tree.getProvider().hasChildren(selectedNode);

                if (!hasChildren) {
                    content.clearSelected();
                    new MoleculePlaceholderNodeService().remove(selectedNode);
                    target.add(tree);
                }
            }
        }
    }

    /**
     * A button which runs a molecule placeholder node edit form to edit a molecule placeholder node.
     */
    private class EditButton extends AjaxLink<Void> {
        /**
         * Creates a button.
         */
        public EditButton() {
            super("editButton");
        }

        /**
         * Called on button click.
         */
        @Override
        public void onClick(AjaxRequestTarget target) {
            editPanel.show(target, new CompoundPropertyModel<>(content.getSelected()));
        }
    }
}
