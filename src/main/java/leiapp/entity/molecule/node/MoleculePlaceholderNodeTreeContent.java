package leiapp.entity.molecule.node;

import leiapp.entity.molecule.classifier.MoleculeClassifier;
import leiapp.ui.tree.SelectableTreeContent;
import org.apache.wicket.Component;
import org.apache.wicket.MarkupContainer;
import org.apache.wicket.ajax.AjaxRequestTarget;
import org.apache.wicket.ajax.markup.html.AjaxFallbackLink;
import org.apache.wicket.extensions.markup.html.repeater.tree.AbstractTree;
import org.apache.wicket.extensions.markup.html.repeater.tree.ITreeProvider;
import org.apache.wicket.markup.ComponentTag;
import org.apache.wicket.markup.html.basic.Label;
import org.apache.wicket.model.IModel;
import org.apache.wicket.model.Model;

import java.util.Optional;

/**
 * A helper class to manager for tree content and select state for molecule nodes.
 */
public class MoleculePlaceholderNodeTreeContent extends SelectableTreeContent<MoleculePlaceholderNode> {
    /**
     * Creates a manager for tree content.
     *
     * @param provider a tree provider
     */
    public MoleculePlaceholderNodeTreeContent(ITreeProvider<MoleculePlaceholderNode> provider) {
        super(provider);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public Component newContentComponent(String id, AbstractTree<MoleculePlaceholderNode> tree,
                                         IModel<MoleculePlaceholderNode> model) {
        return new SelectableFolder(id, tree, model) {
            SelectableFolder _this;

            @Override
            protected void onInitialize() {
                super.onInitialize();
                _this = this;
            }

            @Override
            protected Component newLabelComponent(String id, IModel<MoleculePlaceholderNode> model) {
                MoleculePlaceholderNode modelObject = model.getObject();
                MoleculeClassifier classifier = modelObject.getClassifier();
                String differentiator = modelObject.getDifferentiator();
                String labelString;

                if (modelObject.getType().equals(MoleculePlaceholderNode.Type.DEFAULT)) {
                    labelString = "[?]";
                } else if (modelObject.getType().equals(MoleculePlaceholderNode.Type.ROOT)) {
                    labelString = "[ROOT]";
                } else if (differentiator != null) {
                    labelString = String.format("<b>%d.</b> %s: <b>%s</b>", classifier.getIdentifier(),
                            classifier.getShortDescription(), differentiator);
                } else {
                    labelString = String.format("<b>%d.</b> %s", classifier.getIdentifier(),
                            classifier.getShortDescription());
                }

                return new Label(id, Model.of(labelString)).setEscapeModelStrings(false);
            }

            @Override
            protected MarkupContainer newLinkComponent(String id, IModel<MoleculePlaceholderNode> model) {
                return new AjaxFallbackLink<Void>(id) {
                    @Override
                    protected void onInitialize() {
                        super.onInitialize();
                        add(new TreeLinkDropBehavior(tree));
                    }

                    @Override
                    protected void onComponentTag(ComponentTag tag) {
                        super.onComponentTag(tag);
                        MoleculePlaceholderNode modelObject = _this.getModelObject();

                        if (modelObject.getType().equals(MoleculePlaceholderNode.Type.NORMAL)) {
                            tag.put("draggable", "true");
                        }

                        tag.put("ondragenter", "event.preventDefault()");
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
