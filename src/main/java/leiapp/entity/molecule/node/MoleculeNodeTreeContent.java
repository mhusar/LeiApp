package leiapp.entity.molecule.node;

import leiapp.entity.molecule.MoleculeDataTable;
import leiapp.entity.molecule.classifier.MoleculeClassifier;
import leiapp.ui.tree.SelectableTreeContent;
import org.apache.wicket.Component;
import org.apache.wicket.MarkupContainer;
import org.apache.wicket.ajax.AjaxRequestTarget;
import org.apache.wicket.ajax.markup.html.AjaxFallbackLink;
import org.apache.wicket.extensions.markup.html.repeater.tree.AbstractTree;
import org.apache.wicket.extensions.markup.html.repeater.tree.ITreeProvider;
import org.apache.wicket.markup.ComponentTag;
import org.apache.wicket.markup.html.WebMarkupContainer;
import org.apache.wicket.markup.html.basic.Label;
import org.apache.wicket.model.IModel;
import org.apache.wicket.model.Model;

import java.util.Optional;

/**
 * A helper class to manager for tree content and select state for molecule nodes.
 */
public class MoleculeNodeTreeContent extends SelectableTreeContent<MoleculeNode> {
    /**
     * A data table that is added to a request target.
     */
    private final MoleculeDataTable dataTable;

    /**
     * A container for data table controls.
     */
    private final WebMarkupContainer container;

    /**
     * Creates a manager for tree content.
     *
     * @param treeProvider a tree provider
     */
    public MoleculeNodeTreeContent(ITreeProvider<MoleculeNode> treeProvider, MoleculeDataTable dataTable,
                                   WebMarkupContainer container) {
        super(treeProvider);
        this.dataTable = dataTable;
        this.container = container;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public IModel<MoleculeNode> getDefaultSelected() {
        ITreeProvider<MoleculeNode> treeProvider = super.provider;
        MoleculeNode rootNode = treeProvider.getRoots().next();
        MoleculeNode firstChildOfRootNode = treeProvider.getChildren(rootNode).next();

        return treeProvider.model(firstChildOfRootNode);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public Component newContentComponent(String id, AbstractTree<MoleculeNode> tree,
                                         IModel<MoleculeNode> model) {
        return new SelectableFolder(id, tree, model) {
            SelectableFolder _this;

            @Override
            protected void onInitialize() {
                super.onInitialize();
                _this = this;
            }

            @Override
            protected Component newLabelComponent(String id, IModel<MoleculeNode> model) {
                MoleculeNode modelObject = model.getObject();
                MoleculeClassifier classifier = modelObject.getClassifier();
                String differentiator = modelObject.getDifferentiator();
                String numbering = modelObject.getNumbering();
                String labelString = "";

                if (modelObject.getType().equals(MoleculeNode.Type.DEFAULT)) {
                    labelString = "[?]";
                } else if (modelObject.getType().equals(MoleculeNode.Type.ROOT)) {
                    labelString = "[ROOT]";
                } else {
                    if (numbering != null) {
                        labelString = String.format("<b>%s</b>", numbering);
                    } else if (classifier != null && differentiator != null) {
                        labelString = String.format("<b>%d.</b> %s: <b>%s</b>", classifier.getIdentifier(),
                                classifier.getShortDescription(), differentiator);
                    } else if (classifier != null) {
                        labelString = String.format("<b>%d.</b> %s", classifier.getIdentifier(),
                                classifier.getShortDescription());
                    }
                }

                return new Label(id, Model.of(labelString)).setEscapeModelStrings(false);
            }

            @Override
            protected MarkupContainer newLinkComponent(String id, IModel<MoleculeNode> model) {
                return new AjaxFallbackLink<Void>(id) {
                    @Override
                    protected void onInitialize() {
                        super.onInitialize();
                        add(new TreeLinkDropBehavior(tree, dataTable, container));
                    }

                    @Override
                    protected void onComponentTag(ComponentTag tag) {
                        super.onComponentTag(tag);
                        MoleculeNode modelObject = _this.getModelObject();

                        if (modelObject.getType().equals(MoleculeNode.Type.NORMAL)) {
                            tag.put("draggable", "true");
                        }

                        if (modelObject.getType().equals(MoleculeNode.Type.NORMAL)
                                || modelObject.getType().equals(MoleculeNode.Type.DEFAULT)) {
                            tag.put("data-droppable", "true");
                        }

                        tag.put("ondragover", "event.preventDefault()");
                        tag.put("ondragstart", String.format("event.dataTransfer.setData('text/plain', '%s#%s')",
                                modelObject.getId(), modelObject.getClass().getSimpleName()));
                        tag.put("ondrop", "event.preventDefault();");
                    }

                    /**
                     * Determines if a link is enabled.
                     *
                     * @return True or false.
                     */
                    @Override
                    public boolean isEnabled() {
                        return isClickable();
                    }

                    @Override
                    public void onClick(Optional<AjaxRequestTarget> target) {
                        _this.onClick(target);
                    }
                };
            }
        };
    }
}
