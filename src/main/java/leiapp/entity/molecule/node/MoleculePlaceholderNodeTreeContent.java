package leiapp.entity.molecule.node;

import leiapp.entity.molecule.classifier.MoleculeClassifier;
import leiapp.ui.tree.SelectableTreeContent;
import org.apache.wicket.Component;
import org.apache.wicket.extensions.markup.html.repeater.tree.AbstractTree;
import org.apache.wicket.extensions.markup.html.repeater.tree.ITreeProvider;
import org.apache.wicket.markup.html.basic.Label;
import org.apache.wicket.model.IModel;
import org.apache.wicket.model.Model;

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
        };
    }
}
