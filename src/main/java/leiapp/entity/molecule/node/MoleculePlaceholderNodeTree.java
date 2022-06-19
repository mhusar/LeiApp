package leiapp.entity.molecule.node;

import leiapp.entity.molecule.classifier.MoleculeClassifier;
import org.apache.wicket.Component;
import org.apache.wicket.extensions.markup.html.repeater.tree.ITreeProvider;
import org.apache.wicket.extensions.markup.html.repeater.tree.NestedTree;
import org.apache.wicket.extensions.markup.html.repeater.tree.content.Folder;
import org.apache.wicket.markup.html.basic.Label;
import org.apache.wicket.model.IModel;
import org.apache.wicket.model.Model;

import java.util.Set;

/**
 * A selectable nested tree for molecule placeholders.
 */
public class MoleculePlaceholderNodeTree extends NestedTree<MoleculePlaceholderNode> {
    /**
     * Creates a nested tree.
     *
     * @param id       ID of the tree
     * @param provider tree provider
     */
    public MoleculePlaceholderNodeTree(String id, ITreeProvider<MoleculePlaceholderNode> provider) {
        super(id, provider);
    }

    /**
     * Creates a nested tree.
     *
     * @param id       ID of the tree
     * @param provider tree provider
     * @param state    initial state
     */
    public MoleculePlaceholderNodeTree(String id, ITreeProvider<MoleculePlaceholderNode> provider,
                                       IModel<? extends Set<MoleculePlaceholderNode>> state) {
        super(id, provider, state);
    }

    /**
     * Creates a new content component
     *
     * @param id    ID of the component
     * @param model node model
     * @return A component.
     */
    @Override
    protected Component newContentComponent(String id, IModel<MoleculePlaceholderNode> model) {
        return new Folder<>(id, MoleculePlaceholderNodeTree.this, model) {
            protected Component newLabelComponent(String id, IModel<MoleculePlaceholderNode> model) {
                MoleculeClassifier classifier = model.getObject().getClassifier();
                String differentiator = model.getObject().getDifferentiator();
                String labelString;

                if (differentiator != null) {
                    labelString = String.format("<b>%d.</b> %s: <b>%s</b>", classifier.getIdentifier(),
                            classifier.getDescription(), differentiator);
                } else {
                    labelString = String.format("<b>%d.</b> %s", classifier.getIdentifier(),
                            classifier.getDescription());
                }

                return new Label(id, Model.of(labelString)).setEscapeModelStrings(false);
            }
        };
    }
}
