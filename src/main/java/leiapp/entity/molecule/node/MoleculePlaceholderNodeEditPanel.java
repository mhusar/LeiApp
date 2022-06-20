package leiapp.entity.molecule.node;

import leiapp.auth.WebSession;
import leiapp.entity.molecule.classifier.MoleculeClassifier;
import leiapp.entity.molecule.classifier.MoleculeClassifierService;
import leiapp.ui.panel.FeedbackPanel;
import leiapp.ui.panel.ModalFormPanel;
import org.apache.wicket.ajax.AjaxRequestTarget;
import org.apache.wicket.authorization.Action;
import org.apache.wicket.authroles.authorization.strategies.role.annotations.AuthorizeAction;
import org.apache.wicket.extensions.markup.html.repeater.tree.NestedTree;
import org.apache.wicket.markup.html.form.*;
import org.apache.wicket.model.CompoundPropertyModel;
import org.apache.wicket.model.IModel;
import org.apache.wicket.model.PropertyModel;

import java.util.List;

/**
 * A panel containing a modal window dialog to edit a molecule placeholder nodes.
 */
@AuthorizeAction(action = Action.RENDER, roles = {"SIGNED_IN"})
public class MoleculePlaceholderNodeEditPanel extends ModalFormPanel<MoleculePlaceholderNode> {
    /**
     * A nested tree.
     */
    private final NestedTree<MoleculePlaceholderNode> tree;

    /**
     * A feedback panel.
     */
    private final FeedbackPanel feedbackPanel;

    /**
     * Creates a panel.
     *
     * @param tree nested tree that is refreshed
     */
    public MoleculePlaceholderNodeEditPanel(NestedTree<MoleculePlaceholderNode> tree) {
        super("moleculePlaceholderNodeEditPanel");
        this.tree = tree;
        feedbackPanel = new FeedbackPanel();
        DropDownChoice<MoleculeClassifier> classifierChoice = MoleculeClassifierChoiceBuilder.build(null);
        TextField<String> differentiatorTextField = new TextField<>("differentiator");

        getForm().add(feedbackPanel);
        getForm().add(classifierChoice);
        getForm().add(differentiatorTextField);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public String getTitleString() {
        MoleculePlaceholderNode moleculePlaceholder = (MoleculePlaceholderNode) getForm().getDefaultModelObject();
        String titleString;

        if (moleculePlaceholder == null) {
            titleString = getString("MoleculePlaceholderNodeEditPanel.createTitle");
        } else {
            if (new MoleculePlaceholderNodeService().isTransient(moleculePlaceholder)) {
                titleString = getString("MoleculePlaceholderNodeEditPanel.createTitle");
            } else {
                titleString = getString("MoleculePlaceholderNodeEditPanel.editTitle");
            }
        }

        return titleString;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public String getConfirmationString() {
        return getString("Action.save");
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void onCancel(AjaxRequestTarget target) {
        WebSession.get().clearFeedbackMessages();
        target.add(feedbackPanel);
    }

    /**
     * Persists or merges a molecule placeholder node.
     *
     * @param target target that produces an Ajax response
     */
    @Override
    @SuppressWarnings("unused")
    public void onConfirm(AjaxRequestTarget target, Form<?> form) {
        MoleculePlaceholderNodeService moleculePlaceholderNodeService = new MoleculePlaceholderNodeService();
        MoleculePlaceholderNode moleculePlaceholderNode = (MoleculePlaceholderNode) getForm().getDefaultModelObject();

        if (moleculePlaceholderNodeService.isTransient(moleculePlaceholderNode)) {
            moleculePlaceholderNodeService.persist(moleculePlaceholderNode);
        } else {
            moleculePlaceholderNodeService.merge(moleculePlaceholderNode);
        }

        if (moleculePlaceholderNode.getParent() != null) {
            tree.expand(moleculePlaceholderNode.getParent());
        }

        target.add(tree);
        target.add(feedbackPanel);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    protected void onError(AjaxRequestTarget target, Form<?> form) {
        target.add(feedbackPanel);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void show(AjaxRequestTarget target, CompoundPropertyModel<MoleculePlaceholderNode> model) {
        super.show(target, model);
        DropDownChoice<MoleculeClassifier> classifierChoice = MoleculeClassifierChoiceBuilder
                .build(new PropertyModel<>(model, "classifier"));

        getForm().get("moleculeClassifierChoice").replaceWith(classifierChoice);
        target.add(getForm());
    }

    /**
     * A dropdown builder class for molecule classifiers.
     */
    private static class MoleculeClassifierChoiceBuilder {
        /**
         * Returns a list of choices.
         *
         * @return List of choices.
         */
        private static List<MoleculeClassifier> getChoices() {
            return new MoleculeClassifierService().getAll();
        }

        /**
         * Returns a renderer for choices.
         *
         * @return A renderer.
         */
        private static IChoiceRenderer<MoleculeClassifier> getRenderer() {
            return new ChoiceRenderer<>() {
                @Override
                public Object getDisplayValue(MoleculeClassifier classifier) {
                    return String.format("%d. %s", classifier.getIdentifier(), classifier.getShortDescription());
                }

                @Override
                public String getIdValue(MoleculeClassifier object, int index) {
                    return super.getIdValue(object, index);
                }
            };
        }

        /**
         * Builds a dropdown choice for molecule classifiers.
         *
         * @return A DropDownChoice component.
         */
        public static DropDownChoice<MoleculeClassifier> build(IModel<MoleculeClassifier> model) {
            return new DropDownChoice<>("moleculeClassifierChoice", model, getChoices(), getRenderer());
        }
    }
}