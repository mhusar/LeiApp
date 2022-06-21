package leiapp.entity.molecule.node;

import leiapp.ui.tree.SelectableTreeContent;
import org.apache.wicket.ajax.AjaxEventBehavior;
import org.apache.wicket.ajax.AjaxRequestTarget;
import org.apache.wicket.ajax.attributes.AjaxRequestAttributes;
import org.apache.wicket.extensions.markup.html.repeater.tree.AbstractTree;
import org.apache.wicket.request.Request;

/**
 * Adds a behavior to tree links to be able to react to drop events.
 */
public class TreeLinkDropBehavior extends AjaxEventBehavior {
    private final AbstractTree<MoleculePlaceholderNode> tree;

    /**
     * Creates a behavior.
     *
     * @param tree a tree.
     */
    public TreeLinkDropBehavior(AbstractTree<MoleculePlaceholderNode> tree) {
        super("drop");
        this.tree = tree;
    }

    /**
     * Called when an event occurs.
     *
     * @param target target that produces an Ajax response
     */
    @Override
    protected void onEvent(AjaxRequestTarget target) {
        Request request = getComponent().getRequest();
        String data = request.getRequestParameters().getParameterValue("data").toString();
        Integer sourceId = Integer.valueOf(data.split("#")[0]);
        String sourceClassName = data.split("#")[1];
        SelectableTreeContent<?>.SelectableFolder folder = getComponent()
                .findParent(SelectableTreeContent.SelectableFolder.class);
        MoleculePlaceholderNode destination = (MoleculePlaceholderNode) folder.getModelObject();

        if (sourceClassName.equals(MoleculePlaceholderNode.class.getSimpleName())) {
            MoleculePlaceholderNode source = new MoleculePlaceholderNodeService().find(sourceId);
            if (moveSourceToDestination(source, destination)) {
                target.add(tree);
            }
        }
    }

    /**
     * Modifies Ajax request attributes.
     *
     * @param attributes Ajax request attributes
     */
    @Override
    protected void updateAjaxAttributes(AjaxRequestAttributes attributes) {
        super.updateAjaxAttributes(attributes);
        StringBuilder buffer = new StringBuilder();

        buffer.append("const dataTransfer = attrs.event.originalEvent.dataTransfer;");
        buffer.append("return { data: (!dataTransfer ? '' : dataTransfer.getData('text/plain')) };");
        attributes.getDynamicExtraParameters().add(buffer);
    }

    /**
     * Moves a source node to a destination node.
     *
     * @param source      a source node
     * @param destination a destination node
     * @return True if something has happened, false otherwise.
     */
    private boolean moveSourceToDestination(MoleculePlaceholderNode source, MoleculePlaceholderNode destination) {
        MoleculePlaceholderNodeService moleculePlaceholderNodeService = new MoleculePlaceholderNodeService();
        MoleculePlaceholderNode parent = moleculePlaceholderNodeService.getParent(source);

        if (source.getType().equals(MoleculePlaceholderNode.Type.DEFAULT)
                || source.getType().equals(MoleculePlaceholderNode.Type.ROOT)
                || destination.getType().equals(MoleculePlaceholderNode.Type.DEFAULT)) {
            return false;
        }

        if ((parent != null && parent.equals(destination))
                || moleculePlaceholderNodeService.isChildOfParent(destination, source)) {
            return false;
        }

        moleculePlaceholderNodeService.removeFromParent(source);
        moleculePlaceholderNodeService.addToParent(source, destination);
        return true;
    }
}
