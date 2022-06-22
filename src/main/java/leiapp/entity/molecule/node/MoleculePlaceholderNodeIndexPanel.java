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
    private MoleculePlaceholderNodeEditPanel editPanel;

    /**
     * A selectable nested tree for molecule placeholders.
     */
    private NestedTree<MoleculePlaceholderNode> tree;

    /**
     * Manages the selected node of a tree.
     */
    private SelectableTreeContent<MoleculePlaceholderNode> content;

    /**
     * Creates a molecule placeholder node edit panel.
     *
     * @param id    ID of the panel
     * @param model model of an article
     */
    public MoleculePlaceholderNodeIndexPanel(String id, IModel<ArticlePlaceholder> model) {
        super(id);
        this.model = model;
        AjaxLink<Void> createButton = new CreateButton();
        AjaxLink<Void> deleteButton = new DeleteButton();
        AjaxLink<Void> editButton = new EditButton();

        // initial state of the buttons
        add(createButton.setOutputMarkupId(true));
        add(deleteButton.setEnabled(false).setOutputMarkupId(true));
        add(editButton.setEnabled(false).setOutputMarkupId(true));
    }

    /**
     * Called when the panel is initialized.
     */
    @Override
    protected void onInitialize() {
        super.onInitialize();

        ITreeProvider<MoleculePlaceholderNode> treeProvider = new MoleculePlaceholderNodeTreeProvider(model);
        content = new MoleculePlaceholderNodeTreeContent(treeProvider) {
            @Override
            public void onSelect(IModel<MoleculePlaceholderNode> selectedNodeModel, AjaxRequestTarget target) {
                super.onSelect(selectedNodeModel, target);
                setButtonState(selectedNodeModel, target);
            }
        };
        tree = new MoleculePlaceholderNodeTree("tree", content, treeProvider);
        editPanel = new MoleculePlaceholderNodeEditPanel(tree, content);

        add(tree.setOutputMarkupId(true));
        add(editPanel);
    }

    /**
     * Changes the state of buttons depending on the selected node.
     *
     * @param selectedNodeModel model of the selected node
     * @param target target that produces an Ajax response
     */
    private void setButtonState(IModel<MoleculePlaceholderNode> selectedNodeModel,
                                AjaxRequestTarget target) {
        MoleculePlaceholderNode selectedNode = selectedNodeModel.getObject();
        CreateButton createButton = (CreateButton) get("createButton");
        DeleteButton deleteButton = (DeleteButton) get("deleteButton");
        EditButton editButton = (EditButton) get("editButton");

        if (selectedNode.getType().equals(MoleculePlaceholderNode.Type.DEFAULT)) {
            createButton.setEnabled(false);
            deleteButton.setEnabled(false);
            editButton.setEnabled(false);
        } else if (selectedNode.getType().equals(MoleculePlaceholderNode.Type.ROOT)) {
            createButton.setEnabled(true);
            deleteButton.setEnabled(false);
            editButton.setEnabled(false);
        } else {
            createButton.setEnabled(true);
            deleteButton.setEnabled(true);
            editButton.setEnabled(true);
        }

        if (tree.getProvider().hasChildren(selectedNode)) {
            deleteButton.setEnabled(false);
        }

        target.add(createButton);
        target.add(deleteButton);
        target.add(editButton);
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
         *
         * @param target target that produces an Ajax response
         */
        @Override
        public void onClick(AjaxRequestTarget target) {
            MoleculePlaceholderNode node = new MoleculePlaceholderNode();

            node.setArticle(model.getObject());
            node.setType(MoleculePlaceholderNode.Type.NORMAL);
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
         *
         * @param target target that produces an Ajax response
         */
        @Override
        public void onClick(AjaxRequestTarget target) {
            IModel<MoleculePlaceholderNode> selectedNodeModel = content.getSelected();
            MoleculePlaceholderNode selectedNode = selectedNodeModel.getObject();

            boolean hasChildren = tree.getProvider().hasChildren(selectedNode);

            if (!hasChildren) {
                content.resetSelected(target);
                new MoleculePlaceholderNodeService().remove(selectedNode);
                target.add(tree);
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
         *
         * @param target target that produces an Ajax response
         */
        @Override
        public void onClick(AjaxRequestTarget target) {
            editPanel.show(target, new CompoundPropertyModel<>(content.getSelected()));
        }
    }
}
