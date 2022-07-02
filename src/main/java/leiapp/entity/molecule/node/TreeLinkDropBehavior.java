package leiapp.entity.molecule.node;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import leiapp.entity.molecule.MoleculePlaceholder;
import leiapp.entity.molecule.MoleculePlaceholderService;
import leiapp.ui.tree.SelectableTreeContent;
import org.apache.wicket.Component;
import org.apache.wicket.ajax.AjaxEventBehavior;
import org.apache.wicket.ajax.AjaxRequestTarget;
import org.apache.wicket.ajax.attributes.AjaxRequestAttributes;
import org.apache.wicket.extensions.markup.html.repeater.tree.AbstractTree;
import org.apache.wicket.request.Request;

import java.util.List;

/**
 * Adds a behavior to tree links to be able to react to drop events.
 */
public class TreeLinkDropBehavior extends AjaxEventBehavior {
    /**
     * A tree for molecule nodes.
     */
    private final AbstractTree<MoleculePlaceholderNode> nodeTree;

    /**
     * A component that is added to a request target.
     */
    private final Component component;

    /**
     * Creates a behavior.
     *
     * @param nodeTree a tree for nodes
     */
    public TreeLinkDropBehavior(AbstractTree<MoleculePlaceholderNode> nodeTree, Component component) {
        super("drop");
        this.nodeTree = nodeTree;
        this.component = component;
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

        if (data.contains("#")) {
            if (data.startsWith("[")) {
                try {
                    onSourceListDestinationEvent(target, data);
                } catch (JsonProcessingException e) {
                    e.printStackTrace();
                }
            } else {
                onSourceDestinationEvent(target, data);
            }
        }
    }

    /**
     * Called when multiple draggables are dragged with a drag handle to a destination.
     *
     * @param target target that produces an Ajax response
     */
    protected void onSourceListDestinationEvent(AjaxRequestTarget target, String data) throws JsonProcessingException {
        SelectableTreeContent<?>.SelectableFolder folder = getComponent()
                .findParent(SelectableTreeContent.SelectableFolder.class);
        MoleculePlaceholderNode destination = (MoleculePlaceholderNode) folder.getModelObject();
        String sourceIdJsonList = data.split("#")[0];
        String sourceClassName = data.split("#")[1];
        List<Integer> sourceIds = new ObjectMapper().readValue(sourceIdJsonList, new TypeReference<>() {});

        if (sourceClassName.equals(MoleculePlaceholder.class.getSimpleName())) {
            MoleculePlaceholderService moleculePlaceholderService = new MoleculePlaceholderService();

            for (Integer sourceId : sourceIds) {
                MoleculePlaceholder molecule = moleculePlaceholderService.find(sourceId);

                molecule.setNode(destination);
                moleculePlaceholderService.merge(molecule);
            }

            target.add(nodeTree);
            target.add(component);
        }
    }

    /**
     * Called when something is dragged from a source to a destination.
     *
     * @param target target that produces an Ajax response
     * @param data   data of the drop event
     */
    protected void onSourceDestinationEvent(AjaxRequestTarget target, String data) {
        Integer sourceId = Integer.valueOf(data.split("#")[0]);
        String sourceClassName = data.split("#")[1];
        SelectableTreeContent<?>.SelectableFolder folder = getComponent()
                .findParent(SelectableTreeContent.SelectableFolder.class);
        MoleculePlaceholderNode destination = (MoleculePlaceholderNode) folder.getModelObject();

        if (sourceClassName.equals(MoleculePlaceholder.class.getSimpleName())) {
            MoleculePlaceholder source = new MoleculePlaceholderService().find(sourceId);

            if (addMoleculeToNode(source, destination)) {
                target.add(nodeTree);
                target.add(component);
            }
        } else if (sourceClassName.equals(MoleculePlaceholderNode.class.getSimpleName())) {
            MoleculePlaceholderNode source = new MoleculePlaceholderNodeService().find(sourceId);

            if (moveNodeToNode(source, destination)) {
                target.add(nodeTree);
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
     * Adds a molecule to a node.
     *
     * @param source      a source molecule
     * @param destination a destination node
     * @return True if it worked, false otherwise.
     */
    private boolean addMoleculeToNode(MoleculePlaceholder source, MoleculePlaceholderNode destination) {
        if (source.getNode().equals(destination) || destination.getType().equals(MoleculePlaceholderNode.Type.ROOT)) {
            return false;
        }

        source.setNode(destination);
        new MoleculePlaceholderService().merge(source);
        return true;
    }

    /**
     * Moves a source node to a destination node.
     *
     * @param source      a source node
     * @param destination a destination node
     * @return True if it worked, false otherwise.
     */
    private boolean moveNodeToNode(MoleculePlaceholderNode source, MoleculePlaceholderNode destination) {
        MoleculePlaceholderNodeService moleculePlaceholderNodeService = new MoleculePlaceholderNodeService();
        MoleculePlaceholderNode parent = moleculePlaceholderNodeService.getParent(source);

        if (source.getType().equals(MoleculePlaceholderNode.Type.DEFAULT)
                || source.getType().equals(MoleculePlaceholderNode.Type.ROOT)
                || destination.getType().equals(MoleculePlaceholderNode.Type.DEFAULT)) {
            return false;
        }

        if (source.equals(destination) || (parent != null && parent.equals(destination))
                || moleculePlaceholderNodeService.isChildOfParent(destination, source)) {
            return false;
        }

        moleculePlaceholderNodeService.removeFromParent(source);
        moleculePlaceholderNodeService.addToParent(source, destination);
        return true;
    }
}
