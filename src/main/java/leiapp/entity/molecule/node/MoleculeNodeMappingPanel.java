package leiapp.entity.molecule.node;

import leiapp.entity.article.Article;
import leiapp.entity.molecule.*;
import leiapp.entity.molecule.classifier.MoleculeClassifier;
import leiapp.ui.table.ControlsContainer;
import leiapp.ui.table.PagingNavigator;
import leiapp.ui.table.column.CssPropertyColumn;
import leiapp.ui.table.column.SelectedStatePropertyColumn;
import leiapp.ui.tree.ISelectableTreeProvider;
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
import org.apache.wicket.extensions.markup.html.repeater.util.SortParam;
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
 * A panel used to map molecules to molecule nodes.
 */
@AuthorizeAction(action = Action.RENDER, roles = {"SIGNED_IN"})
public class MoleculeNodeMappingPanel extends Panel {
    /**
     * Model of parent article.
     */
    private final IModel<Article> model;

    /**
     * An edit panel for molecule nodes.
     */
    private final MoleculeNodeEditPanel editPanel;

    /**
     * A selectable nested tree for molecule nodes.
     */
    private final MoleculeNodeTree nodeTree;

    /**
     * Manages the selected node of a tree.
     */
    private final SelectableTreeContent<MoleculeNode> treeContent;

    /**
     * A data table for molecules of a node.
     */
    private final MoleculeDataTable moleculeDataTable;

    /**
     * Container of data table controls.
     */
    private final WebMarkupContainer container;

    /**
     * Creates a molecule node mapping panel.
     *
     * @param id    ID of the panel
     * @param model model of an article
     */
    public MoleculeNodeMappingPanel(String id, IModel<Article> model) {
        super(id);
        this.model = model;
        List<SortParam<String>> sortParams = new ArrayList<>();
        sortParams.add(new SortParam<>("baseAtom.form", true));
        sortParams.add(new SortParam<>("baseAtom.langGeo.code1", true));
        sortParams.add(new SortParam<>("baseAtom.langGeo.code2", true));
        sortParams.add(new SortParam<>("baseAtom.dating", true));

        ISelectableTreeProvider<MoleculeNode> treeProvider = new MoleculeNodeTreeProvider(model);
        IModel<MoleculeNode> defaultNodeModel = treeProvider.getDefaultSelected();
        MoleculeDataProviderForNodes dataProvider = new MoleculeDataProviderForNodes(defaultNodeModel, sortParams);
        moleculeDataTable = new MoleculeDataTable(getColumns(), dataProvider);
        container = new ControlsContainer(moleculeDataTable);
        treeContent = getContent(treeProvider, dataProvider);
        NavigatorLabel navigatorLabel = new NavigatorLabel("navigatorLabel", moleculeDataTable);
        PagingNavigator pagingNavigator = new PagingNavigator("pagingNavigator", moleculeDataTable, container);
        nodeTree = new MoleculeNodeTree("tree", treeContent, treeProvider);
        editPanel = new MoleculeNodeEditPanel(nodeTree, treeContent);
        AjaxLink<Void> createButton = new CreateButton();
        AjaxLink<Void> deleteButton = new DeleteButton();
        AjaxLink<Void> editButton = new EditButton();
        Form<Molecule> form = new Form<>("form");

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
     *
     * @throws IllegalStateException throws an exception if article, root node or default node don’t exist
     */
    @Override
    protected void onInitialize() throws IllegalStateException {
        super.onInitialize();

        ISelectableTreeProvider<MoleculeNode> treeProvider = (ISelectableTreeProvider<MoleculeNode>) nodeTree
                .getProvider();
        Iterator<? extends MoleculeNode> rootNodeIterator = treeProvider.getRoots();

        if (rootNodeIterator.hasNext()) {
            MoleculeNode rootNode = treeProvider.getRoots().next();

            setButtonState(treeProvider.getDefaultSelected());
            nodeTree.expand(rootNode);
        } else {
            throw new IllegalStateException();
        }
    }

    /**
     * Returns the list of columns of the data table.
     *
     * @return A list of columns.
     */
    // TODO: Fix code1!
    private List<IColumn<Molecule, String>> getColumns() {
        List<IColumn<Molecule, String>> columns = new ArrayList<>();

        columns.add(new MoleculeDragColumn());
        columns.add(new NextClassifierPropertyColumn());
        columns.add(new CssPropertyColumn<>(new ResourceModel("Atom.form"), "baseAtom.form", "baseAtom.form",
                "shrinkable"));
        columns.add(new PropertyColumn<>(new ResourceModel("Atom.grammCat"), "baseAtom.grammCat.abbreviation",
                "baseAtom.grammCat.abbreviation"));
        columns.add(new CssPropertyColumn<>(new ResourceModel("Atom.definition"), "baseAtom.sense.definition",
                "baseAtom.sense.definition", "shrinkable"));
        columns.add(new PropertyColumn<>(new ResourceModel("Bibliography.langGeoCode"), "baseAtom.langGeo.code1",
                "baseAtom.langGeo.langGeoString"));
        columns.add(new PropertyColumn<>(new ResourceModel("Bibliography.dating"), "baseAtom.dating.orderString",
                "baseAtom.dating.datingString"));
        columns.add(new SelectedStatePropertyColumn<>());

        return columns;
    }

    /**
     * Creates a manager for tree content.
     *
     * @param treeProvider a tree provider
     * @param dataProvider a data provider
     * @return A tree content manager.
     */
    private MoleculeNodeTreeContent getContent(ISelectableTreeProvider<MoleculeNode> treeProvider,
                                               MoleculeDataProviderForNodes dataProvider) {
        return new MoleculeNodeTreeContent(treeProvider, moleculeDataTable, container) {
            @Override
            public void onSelect(IModel<MoleculeNode> selectedNodeModel, AjaxRequestTarget target) {
                super.onSelect(selectedNodeModel, target);
                MoleculeNodeMappingPanel.this.onSelect(selectedNodeModel, target);

                dataProvider.setModel(selectedNodeModel);
                target.add(moleculeDataTable);
                target.add(container);
            }
        };
    }

    /**
     * Changes the state of buttons depending on the selected node.
     *
     * @param selectedNodeModel model of the selected node
     * @param target            target that produces an Ajax response
     */
    private void onSelect(IModel<MoleculeNode> selectedNodeModel, AjaxRequestTarget target) {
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
    private void setButtonState(IModel<MoleculeNode> selectedNodeModel) {
        MoleculeNode selectedNode = selectedNodeModel.getObject();
        CreateButton createButton = (CreateButton) get("createButton");
        DeleteButton deleteButton = (DeleteButton) get("deleteButton");
        EditButton editButton = (EditButton) get("editButton");
        SubmitButton submitButton = (SubmitButton) get("form:submitButton");

        if (selectedNode.getType().equals(MoleculeNode.Type.DEFAULT)) {
            createButton.setEnabled(false);
            deleteButton.setEnabled(false);
            editButton.setEnabled(false);
            submitButton.setEnabled(false);
        } else if (selectedNode.getType().equals(MoleculeNode.Type.ROOT)) {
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
     * A button which runs a molecule node edit form to create a new molecule node.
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
            MoleculeNode node = new MoleculeNode();

            node.setArticle(model.getObject());
            node.setType(MoleculeNode.Type.NORMAL);
            editPanel.show(target, new CompoundPropertyModel<>(node));
        }
    }

    /**
     * A button which deletes a molecule node.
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
            IModel<MoleculeNode> selectedNodeModel = treeContent.getSelected();
            MoleculeNode selectedNode = selectedNodeModel.getObject();

            boolean hasChildren = nodeTree.getProvider().hasChildren(selectedNode);

            if (!hasChildren) {
                treeContent.resetSelected(target);
                new MoleculeNodeService().remove(selectedNode);
                target.add(nodeTree);
            }
        }
    }

    /**
     * A button which runs a molecule node edit form to edit a molecule node.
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
            editPanel.show(target, new CompoundPropertyModel<>(treeContent.getSelected()));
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
            ITreeProvider<MoleculeNode> treeProvider = nodeTree.getProvider();
            Iterator<? extends MoleculeNode> rootIterator = treeProvider.getRoots();

            while (rootIterator.hasNext()) {
                MoleculeNode rootNode = rootIterator.next();

                nodeTree.collapse(rootNode);
                collapseChildren(rootNode);
            }
        }

        /**
         * Collapses children of a node recursively.
         *
         * @param node a node
         */
        private void collapseChildren(MoleculeNode node) {
            ITreeProvider<MoleculeNode> treeProvider = nodeTree.getProvider();

            if (treeProvider.hasChildren(node)) {
                Iterator<? extends MoleculeNode> childIterator = treeProvider.getChildren(node);

                while (childIterator.hasNext()) {
                    MoleculeNode child = childIterator.next();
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
            ITreeProvider<MoleculeNode> treeProvider = nodeTree.getProvider();
            Iterator<? extends MoleculeNode> rootIterator = treeProvider.getRoots();

            while (rootIterator.hasNext()) {
                MoleculeNode rootNode = rootIterator.next();

                nodeTree.expand(rootNode);
                expandChildren(rootNode);
            }
        }

        /**
         * Expand children of a node recursively.
         *
         * @param node a node
         */
        private void expandChildren(MoleculeNode node) {
            ITreeProvider<MoleculeNode> treeProvider = nodeTree.getProvider();

            if (treeProvider.hasChildren(node)) {
                Iterator<? extends MoleculeNode> childIterator = treeProvider.getChildren(node);

                while (childIterator.hasNext()) {
                    MoleculeNode child = childIterator.next();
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
            ITreeProvider<MoleculeNode> treeProvider = nodeTree.getProvider();
            MoleculeService moleculeService = new MoleculeService();
            MoleculeNodeService moleculeNodeService = new MoleculeNodeService();
            List<Item<Molecule>> rowItems = moleculeDataTable.getRowItems();

            for (Item<Molecule> rowItem : rowItems) {
                Molecule molecule = rowItem.getModelObject();
                MoleculeClassifier nextClassifier = molecule.getNextClassifier();

                if (nextClassifier != null) {
                    MoleculeNode node = molecule.getNode();
                    boolean childFound = false;

                    if (treeProvider.hasChildren(node)) { // try to find a child node with this classifier
                        Iterator<? extends MoleculeNode> childIterator = treeProvider.getChildren(node);

                        while (childIterator.hasNext()) {
                            MoleculeNode childNode = childIterator.next();

                            if (childNode.getClassifier().equals(nextClassifier)) {
                                molecule.setNode(childNode);
                                molecule.setNextClassifier(null);
                                moleculeService.merge(molecule);

                                childFound = true;
                                break;
                            }
                        }
                    }

                    if (!childFound) { // if no child was found, create one
                        MoleculeNode childNode = new MoleculeNode();

                        childNode.setArticle(node.getArticle());
                        childNode.setClassifier(nextClassifier);
                        childNode.setType(MoleculeNode.Type.NORMAL);
                        moleculeNodeService.persist(childNode);
                        moleculeNodeService.addToParent(childNode, node);
                        molecule.setNode(childNode);
                        molecule.setNextClassifier(null);
                        moleculeService.merge(molecule);
                    }
                }

                target.add(nodeTree);
                target.add(moleculeDataTable);
            }
        }
    }
}
