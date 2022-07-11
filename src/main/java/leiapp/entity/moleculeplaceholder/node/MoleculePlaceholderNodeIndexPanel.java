package leiapp.entity.moleculeplaceholder.node;

import leiapp.entity.article.ArticlePlaceholder;
import leiapp.entity.moleculeplaceholder.*;
import leiapp.entity.moleculeplaceholder.classifier.MoleculeClassifier;
import leiapp.ui.table.ControlsContainer;
import leiapp.ui.table.PagingNavigator;
import leiapp.ui.table.column.CssPropertyColumn;
import leiapp.ui.tree.SelectableTreeContent;
import org.apache.wicket.MarkupContainer;
import org.apache.wicket.ajax.AjaxRequestTarget;
import org.apache.wicket.ajax.markup.html.AjaxLink;
import org.apache.wicket.ajax.markup.html.form.AjaxButton;
import org.apache.wicket.authorization.Action;
import org.apache.wicket.authroles.authorization.strategies.role.annotations.AuthorizeAction;
import org.apache.wicket.extensions.markup.html.repeater.data.table.IColumn;
import org.apache.wicket.extensions.markup.html.repeater.data.table.NavigatorLabel;
import org.apache.wicket.extensions.markup.html.repeater.data.table.PropertyColumn;
import org.apache.wicket.extensions.markup.html.repeater.tree.ITreeProvider;
import org.apache.wicket.extensions.markup.html.repeater.tree.NestedTree;
import org.apache.wicket.extensions.markup.html.repeater.util.SortParam;
import org.apache.wicket.markup.ComponentTag;
import org.apache.wicket.markup.html.WebMarkupContainer;
import org.apache.wicket.markup.html.form.Form;
import org.apache.wicket.markup.html.panel.Panel;
import org.apache.wicket.markup.repeater.Item;
import org.apache.wicket.model.CompoundPropertyModel;
import org.apache.wicket.model.IModel;
import org.apache.wicket.model.ResourceModel;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/**
 * A panel used to edit molecule placeholder nodes.
 */
@AuthorizeAction(action = Action.RENDER, roles = {"SIGNED_IN"})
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
    private final MoleculePlaceholderDataTable moleculeDataTable;

    /**
     * Container of data table controls.
     */
    private final WebMarkupContainer container;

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
        MoleculePlaceholderNode rootNode = treeProvider.getRoots().next();
        IModel<MoleculePlaceholderNode> firstChildOfRootNodeModel = treeProvider
                .model(treeProvider.getChildren(rootNode).next());

        List<SortParam<String>> sortParams = new ArrayList<>();
        sortParams.add(new SortParam<>("identifier", true));
        sortParams.add(new SortParam<>("code", true));
        sortParams.add(new SortParam<>("dating", true));

        MoleculePlaceholderDataProviderForNodes dataProvider = new MoleculePlaceholderDataProviderForNodes(
                firstChildOfRootNodeModel, sortParams);
        moleculeDataTable = new MoleculePlaceholderDataTable(getColumns(), dataProvider);
        container = new ControlsContainer(moleculeDataTable);
        content = new MoleculePlaceholderNodeTreeContent(treeProvider, moleculeDataTable, container) {
            @Override
            public void onSelect(IModel<MoleculePlaceholderNode> selectedNodeModel, AjaxRequestTarget target) {
                super.onSelect(selectedNodeModel, target);
                setButtonState(selectedNodeModel, target);

                dataProvider.setModel(selectedNodeModel);
                target.add(moleculeDataTable);
                target.add(container);
            }
        };
        NavigatorLabel navigatorLabel = new NavigatorLabel("navigatorLabel", moleculeDataTable);
        PagingNavigator pagingNavigator = new PagingNavigator("pagingNavigator", moleculeDataTable, container);

        nodeTree = new MoleculePlaceholderNodeTree("tree", content, treeProvider);
        editPanel = new MoleculePlaceholderNodeEditPanel(nodeTree, content);
        AjaxLink<Void> createButton = new CreateButton();
        AjaxLink<Void> deleteButton = new DeleteButton();
        AjaxLink<Void> editButton = new EditButton();
        Form<MoleculePlaceholder> form = new Form<>("form");

        add(new ExpandAllLink());
        add(new CollapseAllLink());
        add(nodeTree.setOutputMarkupId(true));
        add(editPanel);
        add(createButton.setOutputMarkupId(true));
        add(deleteButton.setOutputMarkupId(true));
        add(editButton.setOutputMarkupId(true));
        container.add(navigatorLabel);
        container.add(pagingNavigator);
        container.setOutputMarkupId(true);
        form.add(new MoleculeMoveDragHandle());
        form.add(new SubmitButton());
        form.add(container);
        form.add(moleculeDataTable.setOutputMarkupId(true));
        add(form);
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
     * Returns the list of columns of the data table.
     *
     * @return A list of columns.
     */
    private List<IColumn<MoleculePlaceholder, String>> getColumns() {
        List<IColumn<MoleculePlaceholder, String>> columns = new ArrayList<>();

        columns.add(new MoleculeDragColumn());
        columns.add(new NextClassifierPropertyColumn());
        columns.add(new CssPropertyColumn<>(new ResourceModel("Molecule.identifier"), "identifier",
                "identifier", "shrinkable"));
        columns.add(new PropertyColumn<>(new ResourceModel("Molecule.grammCat"), "grammCat",
                "grammCat"));
        columns.add(new CssPropertyColumn<>(new ResourceModel("Molecule.definition"), "definition",
                "definition", "shrinkable"));
        columns.add(new PropertyColumn<>(new ResourceModel("Molecule.code"), "code",
                "code"));
        columns.add(new PropertyColumn<>(new ResourceModel("Molecule.dating"), "dating",
                "dating"));
        columns.add(new SelectedStatePropertyColumn());

        return columns;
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
        SubmitButton submitButton = (SubmitButton) get("form:submitButton");

        setButtonState(selectedNodeModel);
        target.add(createButton);
        target.add(deleteButton);
        target.add(editButton);
        target.add(submitButton);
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
        SubmitButton submitButton = (SubmitButton) get("form:submitButton");

        if (selectedNode.getType().equals(MoleculePlaceholderNode.Type.DEFAULT)) {
            createButton.setEnabled(false);
            deleteButton.setEnabled(false);
            editButton.setEnabled(false);
            submitButton.setEnabled(false);
        } else if (selectedNode.getType().equals(MoleculePlaceholderNode.Type.ROOT)) {
            createButton.setEnabled(true);
            deleteButton.setEnabled(false);
            editButton.setEnabled(false);
            submitButton.setEnabled(false);
        } else {
            createButton.setEnabled(true);
            deleteButton.setEnabled(true);
            editButton.setEnabled(true);
            submitButton.setEnabled(true);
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

    /**
     * A link which collapses all nodes of the nested tree.
     */
    private class CollapseAllLink extends AjaxLink<Void> {
        /**
         * Creates a link.
         */
        public CollapseAllLink() {
            super("collapseAllLink");
        }

        /**
         * Called on link click.
         *
         * @param target target that produces an Ajax response
         */
        @Override
        public void onClick(AjaxRequestTarget target) {
            ITreeProvider<MoleculePlaceholderNode> treeProvider = nodeTree.getProvider();
            Iterator<? extends MoleculePlaceholderNode> rootIterator = treeProvider.getRoots();

            while (rootIterator.hasNext()) {
                MoleculePlaceholderNode rootNode = rootIterator.next();

                nodeTree.collapse(rootNode);
                collapseChildren(rootNode);
            }
        }

        /**
         * Collapses children of a node recursively.
         *
         * @param node a node
         */
        private void collapseChildren(MoleculePlaceholderNode node) {
            ITreeProvider<MoleculePlaceholderNode> treeProvider = nodeTree.getProvider();

            if (treeProvider.hasChildren(node)) {
                Iterator<? extends MoleculePlaceholderNode> childIterator = treeProvider.getChildren(node);

                while (childIterator.hasNext()) {
                    MoleculePlaceholderNode child = childIterator.next();
                    nodeTree.collapse(child);
                    collapseChildren(child);
                }
            }
        }
    }

    /**
     * A link which expands all nodes of the nested tree.
     */
    private class ExpandAllLink extends AjaxLink<Void> {
        /**
         * Creates a link.
         */
        public ExpandAllLink() {
            super("expandAllLink");
        }

        /**
         * Called on link click.
         *
         * @param target target that produces an Ajax response
         */
        @Override
        public void onClick(AjaxRequestTarget target) {
            ITreeProvider<MoleculePlaceholderNode> treeProvider = nodeTree.getProvider();
            Iterator<? extends MoleculePlaceholderNode> rootIterator = treeProvider.getRoots();

            while (rootIterator.hasNext()) {
                MoleculePlaceholderNode rootNode = rootIterator.next();

                nodeTree.expand(rootNode);
                expandChildren(rootNode);
            }
        }

        /**
         * Expand children of a node recursively.
         *
         * @param node a node
         */
        private void expandChildren(MoleculePlaceholderNode node) {
            ITreeProvider<MoleculePlaceholderNode> treeProvider = nodeTree.getProvider();

            if (treeProvider.hasChildren(node)) {
                Iterator<? extends MoleculePlaceholderNode> childIterator = treeProvider.getChildren(node);

                while (childIterator.hasNext()) {
                    MoleculePlaceholderNode child = childIterator.next();
                    nodeTree.expand(child);
                    expandChildren(child);
                }
            }
        }
    }

    /**
     * A drag handle which moves molecules to nodes.
     */
    private static class MoleculeMoveDragHandle extends MarkupContainer {
        /**
         * Creates a drag handle.
         */
        public MoleculeMoveDragHandle() {
            super("moleculeMoveDragHandle");
        }

        /**
         * Called on component tag.
         *
         * @param tag component tag
         */
        @Override
        protected void onComponentTag(ComponentTag tag) {
            super.onComponentTag(tag);
        }
    }

    /**
     * Submits the form of molecules.
     */
    private class SubmitButton extends AjaxButton {
        /**
         * Creates a submit button.
         */
        public SubmitButton() {
            super("submitButton");
        }

        /**
         * Called on form submit.
         *
         * @param target target that produces an Ajax response
         */
        @Override
        protected void onSubmit(AjaxRequestTarget target) {
            ITreeProvider<MoleculePlaceholderNode> treeProvider = nodeTree.getProvider();
            MoleculePlaceholderService moleculePlaceholderService = new MoleculePlaceholderService();
            MoleculePlaceholderNodeService moleculePlaceholderNodeService = new MoleculePlaceholderNodeService();
            List<Item<MoleculePlaceholder>> rowItems = moleculeDataTable.getRowItems();

            for (Item<MoleculePlaceholder> rowItem : rowItems) {
                MoleculePlaceholder moleculePlaceholder = rowItem.getModelObject();
                MoleculeClassifier nextClassifier = moleculePlaceholder.getNextClassifier();

                if (nextClassifier != null) {
                    MoleculePlaceholderNode node = moleculePlaceholder.getNode();
                    boolean childFound = false;

                    if (treeProvider.hasChildren(node)) { // try to find a child node with this classifier
                        Iterator<? extends MoleculePlaceholderNode> childIterator = treeProvider.getChildren(node);

                        while (childIterator.hasNext()) {
                            MoleculePlaceholderNode childNode = childIterator.next();

                            if (childNode.getClassifier().equals(nextClassifier)) {
                                moleculePlaceholder.setNode(childNode);
                                moleculePlaceholder.setNextClassifier(null);
                                moleculePlaceholderService.merge(moleculePlaceholder);

                                childFound = true;
                                break;
                            }
                        }
                    }

                    if (!childFound) { // if no child was found, create one
                        MoleculePlaceholderNode childNode = new MoleculePlaceholderNode();

                        childNode.setArticle(node.getArticle());
                        childNode.setClassifier(nextClassifier);
                        childNode.setType(MoleculePlaceholderNode.Type.NORMAL);
                        moleculePlaceholderNodeService.persist(childNode);
                        moleculePlaceholderNodeService.addToParent(childNode, node);
                        moleculePlaceholder.setNode(childNode);
                        moleculePlaceholder.setNextClassifier(null);
                        moleculePlaceholderService.merge(moleculePlaceholder);
                    }
                }

                target.add(nodeTree);
                target.add(moleculeDataTable);
            }
        }
    }
}
