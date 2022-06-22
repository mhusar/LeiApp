package leiapp.ui.tree;

import org.apache.wicket.Component;
import org.apache.wicket.ajax.AjaxRequestTarget;
import org.apache.wicket.extensions.markup.html.repeater.tree.AbstractTree;
import org.apache.wicket.extensions.markup.html.repeater.tree.ITreeProvider;
import org.apache.wicket.extensions.markup.html.repeater.tree.content.Folder;
import org.apache.wicket.markup.head.CssHeaderItem;
import org.apache.wicket.markup.head.IHeaderResponse;
import org.apache.wicket.model.IModel;
import org.apache.wicket.request.resource.CssResourceReference;
import org.apache.wicket.request.resource.PackageResourceReference;

import java.io.Serializable;
import java.util.Optional;

/**
 * A helper class to manager for tree content and select state.
 *
 * @param <T> entity type
 */
public class SelectableTreeContent<T> implements Serializable {
    /**
     * A tree provider.
     */
    protected final ITreeProvider<T> provider;

    /**
     * The selected node.
     */
    protected IModel<T> selectedNode;

    /**
     * Creates a manager for tree content.
     *
     * @param provider a tree provider
     */
    public SelectableTreeContent(ITreeProvider<T> provider) {
        this.provider = provider;
        selectedNode = getDefaultSelected();
    }

    /**
     * Returns the model of the default selected node.
     *
     * @return A node that should always exist.
     */
    public IModel<T> getDefaultSelected() {
        return provider.model(provider.getRoots().next());
    }

    /**
     * Returns the model of the selected node.
     *
     * @return The selected node or null.
     */
    public IModel<T> getSelected() {
        return selectedNode;
    }

    /**
     * A callback method which is called when a node is selected.
     *
     * @param selectedNode the selected node
     * @param target target that produces an Ajax response
     */
    public void onSelect(IModel<T> selectedNode, AjaxRequestTarget target) {
        // override this method
    }

    /**
     * Resets the selected node to the root node.
     *
     * @param target target that produces an Ajax response
     */
    public void resetSelected(AjaxRequestTarget target) {
        if (selectedNode != null) {
            selectedNode.detach();
        }

        selectedNode = getDefaultSelected();
        onSelect(selectedNode, target);
    }

    /**
     * Determines if the node for an object is selected.
     *
     * @param nodeObject a node’s object
     * @return True or false.
     */
    protected boolean isSelected(T nodeObject) {
        return selectedNode != null && selectedNode.equals(provider.model(nodeObject));
    }

    /**
     * Selects the node of a tree.
     *
     * @param nodeObject     a node’s object
     * @param tree           a tree
     * @param targetOptional an optional target
     */
    public void select(T nodeObject, AbstractTree<T> tree, final Optional<AjaxRequestTarget> targetOptional) {
        if (selectedNode != null) {
            targetOptional.ifPresent(target -> tree.updateNode(selectedNode.getObject(), target));

            selectedNode.detach();
            selectedNode = null;
        }

        selectedNode = provider.model(nodeObject);
        targetOptional.ifPresent(target -> onSelect(selectedNode, target));
        targetOptional.ifPresent(target -> tree.updateNode(nodeObject, target));
    }

     /**
     * Creates a new content component
     *
     * @param id    ID of the component
     * @param tree  parent tree
     * @param model node model
     * @return A component.
     */
    public Component newContentComponent(String id, final AbstractTree<T> tree, IModel<T> model) {
        return new SelectableFolder(id, tree, model);
    }

    /**
     * A selectable and draggable folder for tree nodes.
     */
    public class SelectableFolder extends Folder<T> {
        /**
         * The parent tree.
         */
        private final AbstractTree<T> tree;

        /**
         * @param id    ID of the folder
         * @param tree  parent tree
         * @param model node model
         */
        public SelectableFolder(String id, AbstractTree<T> tree, IModel<T> model) {
            super(id, tree, model);
            this.tree = tree;
        }

        /**
         * Renders header items to the web response.
         *
         * @param response the response object
         */
        @Override
        public void renderHead(IHeaderResponse response) {
            super.renderHead(response);
            PackageResourceReference style = new CssResourceReference(SelectableTreeContent.class, "style.css");
            CssHeaderItem styleItem = CssHeaderItem.forReference(style);

            response.render(styleItem);
        }

        /**
         * Returns the style class for closed nodes.
         *
         * @return A style class.
         */
        @Override
        protected String getClosedStyleClass() {
            return "tree-folder-closed";
        }

        /**
         * Returns the style class for open nodes.
         *
         * @return A style class.
         */
        @Override
        protected String getOpenStyleClass() {
            return "tree-folder-open";
        }

        /**
         * Returns the style class for other nodes.
         *
         * @return A style class.
         */
        @Override
        protected String getOtherStyleClass(T nodeObject) {
            return "tree-folder-other";
        }

        /**
         * Returns the style class for selected nodes.
         *
         * @return A style class.
         */
        @Override
        protected String getSelectedStyleClass() {
            return "selected";
        }

        /**
         * Delegates to others methods depending on the given model is a folder, expanded, collapsed or selected.
         *
         * @return A style class.
         */
        @Override
        protected String getStyleClass() {
            return super.getStyleClass();
        }

        /**
         * Determines if a node is clickable.
         *
         * @return Always true.
         */
        @Override
        protected boolean isClickable() {
            return true;
        }

        /**
         * Determines if a node is selected.
         *
         * @return True or false.
         */
        @Override
        protected boolean isSelected() {
            return SelectableTreeContent.this.isSelected(getModelObject());
        }

        /**
         * Called on folder click.
         *
         * @param targetOptional optional target that produces an Ajax response
         */
        @Override
        public void onClick(Optional<AjaxRequestTarget> targetOptional) {
            SelectableTreeContent.this.select(getModelObject(), tree, targetOptional);
        }
    }
}
