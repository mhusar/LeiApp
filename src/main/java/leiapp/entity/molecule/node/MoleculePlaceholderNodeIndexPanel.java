package leiapp.entity.molecule.node;

import leiapp.entity.article.ArticlePlaceholder;
import leiapp.entity.molecule.MoleculePlaceholder;
import leiapp.entity.molecule.MoleculePlaceholderDataProviderForNodes;
import leiapp.ui.tree.SelectableTreeContent;
import org.apache.wicket.ajax.AjaxRequestTarget;
import org.apache.wicket.ajax.markup.html.AjaxLink;
import org.apache.wicket.extensions.markup.html.repeater.tree.ITreeProvider;
import org.apache.wicket.extensions.markup.html.repeater.tree.NestedTree;
import org.apache.wicket.extensions.markup.html.repeater.util.SortParam;
import org.apache.wicket.markup.ComponentTag;
import org.apache.wicket.markup.html.WebMarkupContainer;
import org.apache.wicket.markup.html.basic.Label;
import org.apache.wicket.markup.html.panel.Panel;
import org.apache.wicket.markup.repeater.Item;
import org.apache.wicket.markup.repeater.data.DataView;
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
    private final MoleculePlaceholderNodeEditPanel editPanel;

    /**
     * A selectable nested tree for molecule placeholder nodes.
     */
    private final NestedTree<MoleculePlaceholderNode> nodeTree;

    /**
     * Manages the selected node of a tree.
     */
    private final SelectableTreeContent<MoleculePlaceholderNode> content;

    /**
     * A data view for molecules of a node.
     */
    private final DataView<MoleculePlaceholder> moleculeDataView;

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
        WebMarkupContainer moleculeContainer = new WebMarkupContainer("container");

        MoleculePlaceholderNode rootNode = treeProvider.getRoots().next();
        IModel<MoleculePlaceholderNode> firstChildOfRootNodeModel = treeProvider
                .model(treeProvider.getChildren(rootNode).next());

        moleculeDataView = new DataView<>("molecules",
                new MoleculePlaceholderDataProviderForNodes(firstChildOfRootNodeModel,
                        new SortParam<>("identifier", true))) {
            @Override
            protected Item<MoleculePlaceholder> newItem(String id, int index, IModel<MoleculePlaceholder> model) {
                MoleculePlaceholder modelObject = model.getObject();

                return new Item<>(id, index, model) {
                    @Override
                    protected void onComponentTag(ComponentTag tag) {
                        super.onComponentTag(tag);
                        tag.put("draggable", "true");
                        tag.put("ondragstart", String.format("event.dataTransfer.setData('text/plain', '%s#%s')",
                                modelObject.getId(), modelObject.getClass().getSimpleName()));
                    }
                };
            }

            @Override
            protected void populateItem(Item<MoleculePlaceholder> item) {
                item.setDefaultModel(new CompoundPropertyModel<>(item.getModel()));
                item.add(new Label("identifier"));
                item.add(new Label("definition"));
                item.add(new Label("code"));
                item.add(new Label("dating"));
            }
        };
        content = new MoleculePlaceholderNodeTreeContent(treeProvider, moleculeDataView) {
            @Override
            public void onSelect(IModel<MoleculePlaceholderNode> selectedNodeModel, AjaxRequestTarget target) {
                super.onSelect(selectedNodeModel, target);
                setButtonState(selectedNodeModel, target);

                MoleculePlaceholderDataProviderForNodes dataProvider = (MoleculePlaceholderDataProviderForNodes) moleculeDataView.getDataProvider();
                dataProvider.setModel(selectedNodeModel);
                target.add(moleculeContainer);
            }
        };

        nodeTree = new MoleculePlaceholderNodeTree("tree", content, treeProvider);
        editPanel = new MoleculePlaceholderNodeEditPanel(nodeTree, content);
        AjaxLink<Void> createButton = new CreateButton();
        AjaxLink<Void> deleteButton = new DeleteButton();
        AjaxLink<Void> editButton = new EditButton();

        add(nodeTree.setOutputMarkupId(true));
        add(editPanel);
        add(createButton.setOutputMarkupId(true));
        add(deleteButton.setOutputMarkupId(true));
        add(editButton.setOutputMarkupId(true));
        moleculeContainer.add(moleculeDataView);
        add(moleculeContainer.setOutputMarkupId(true));
    }

    /**
     * Called when the panel is initialized.
     */
    @Override
    protected void onInitialize() {
        super.onInitialize();
        ITreeProvider<MoleculePlaceholderNode> treeProvider = nodeTree.getProvider();
        MoleculePlaceholderNode rootNode = treeProvider.getRoots().next();

        setButtonState(content.getDefaultSelected());
        nodeTree.expand(rootNode);
    }

    /**
     * Changes the state of buttons depending on the selected node.
     *
     * @param selectedNodeModel model of the selected node
     * @param target            target that produces an Ajax response
     */
    private void setButtonState(IModel<MoleculePlaceholderNode> selectedNodeModel, AjaxRequestTarget target) {
        CreateButton createButton = (CreateButton) get("createButton");
        DeleteButton deleteButton = (DeleteButton) get("deleteButton");
        EditButton editButton = (EditButton) get("editButton");

        setButtonState(selectedNodeModel);
        target.add(createButton);
        target.add(deleteButton);
        target.add(editButton);
    }

    /**
     * Changes the state of buttons depending on the selected node.
     *
     * @param selectedNodeModel model of the selected node
     */
    private void setButtonState(IModel<MoleculePlaceholderNode> selectedNodeModel) {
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

        if (nodeTree.getProvider().hasChildren(selectedNode)) {
            deleteButton.setEnabled(false);
        }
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

            boolean hasChildren = nodeTree.getProvider().hasChildren(selectedNode);

            if (!hasChildren) {
                content.resetSelected(target);
                new MoleculePlaceholderNodeService().remove(selectedNode);
                target.add(nodeTree);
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
