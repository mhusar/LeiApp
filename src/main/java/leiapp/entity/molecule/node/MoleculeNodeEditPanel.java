package leiapp.entity.molecule.node;

import leiapp.auth.WebSession;
import leiapp.entity.molecule.classifier.MoleculeClassifier;
import leiapp.entity.molecule.classifier.MoleculeClassifierService;
import leiapp.ui.panel.FeedbackPanel;
import leiapp.ui.panel.ModalFormPanel;
import leiapp.ui.tree.SelectableTreeContent;
import org.apache.wicket.ajax.AjaxRequestTarget;
import org.apache.wicket.authorization.Action;
import org.apache.wicket.authroles.authorization.strategies.role.annotations.AuthorizeAction;
import org.apache.wicket.extensions.markup.html.repeater.tree.NestedTree;
import org.apache.wicket.markup.html.form.*;
import org.apache.wicket.markup.html.form.validation.AbstractFormValidator;
import org.apache.wicket.model.CompoundPropertyModel;
import org.apache.wicket.model.IModel;
import org.apache.wicket.model.PropertyModel;
import org.apache.wicket.validation.ValidationError;

import java.util.List;
import java.util.Optional;

/**
 * A panel containing a modal window dialog to edit a molecule nodes.
 */
@AuthorizeAction(action = Action.RENDER, roles = {"SIGNED_IN"})
public class MoleculeNodeEditPanel extends ModalFormPanel<MoleculeNode> {
    /**
     * A nested tree.
     */
    private final NestedTree<MoleculeNode> tree;

    /**
     * Manages the selected node of a tree.
     */
    private final SelectableTreeContent<MoleculeNode> content;

    /**
     * A feedback panel.
     */
    private final FeedbackPanel feedbackPanel;

    /**
     * Creates a panel.
     *
     * @param tree    nested tree that is refreshed
     * @param content tree content helper
     */
    public MoleculeNodeEditPanel(NestedTree<MoleculeNode> tree, SelectableTreeContent<MoleculeNode> content) {
        super("moleculeNodeEditPanel");
        this.tree = tree;
        this.content = content;
        feedbackPanel = new FeedbackPanel();
        DropDownChoice<MoleculeClassifier> classifierChoice = MoleculeClassifierChoiceBuilder.build(null);
        TextField<String> differentiatorTextField = new TextField<>("differentiator");
        TextField<String> numberingTextField = new TextField<>("numbering");

        getForm().add(feedbackPanel);
        getForm().add(numberingTextField);
        getForm().add(classifierChoice);
        getForm().add(differentiatorTextField);
        getForm().add(new NumberingClassifierValidator(numberingTextField, classifierChoice));
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public String getTitleString() {
        MoleculeNode molecule = (MoleculeNode) getForm().getDefaultModelObject();
        String titleString;

        if (molecule == null) {
            titleString = getString("MoleculeNodeEditPanel.createTitle");
        } else {
            if (new MoleculeNodeService().isTransient(molecule)) {
                titleString = getString("MoleculeNodeEditPanel.createTitle");
            } else {
                titleString = getString("MoleculeNodeEditPanel.editTitle");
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
     * Persists or merges a molecule node.
     *
     * @param target target that produces an Ajax response
     */
    @Override
    @SuppressWarnings("unused")
    public void onConfirm(AjaxRequestTarget target, Form<?> form) {
        MoleculeNodeService moleculeNodeService = new MoleculeNodeService();
        MoleculeNode moleculeNode = (MoleculeNode) getForm().getDefaultModelObject();
        MoleculeNode selectedNode = content.getSelected().getObject();

        if (moleculeNodeService.isTransient(moleculeNode)) {
            moleculeNodeService.persist(moleculeNode);
            moleculeNodeService.addToParent(moleculeNode, selectedNode);
        } else {
            MoleculeNode mergedNode = moleculeNodeService.merge(moleculeNode);
            content.select(mergedNode, tree, Optional.of(target));
        }

        tree.expand(selectedNode);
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
    public void show(AjaxRequestTarget target, CompoundPropertyModel<MoleculeNode> model) {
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

    /**
     * Validates that a node has either numbering or a classifier.
     */
    private static class NumberingClassifierValidator extends AbstractFormValidator {
        private final FormComponent<?>[] components;

        /**
         * Creates a validator for text fields
         *
         * @param numberingTextField numbering field
         * @param classifierChoice   classifier choice
         */
        public NumberingClassifierValidator(TextField<String> numberingTextField,
                                            DropDownChoice<MoleculeClassifier> classifierChoice) {
            components = new FormComponent<?>[]{numberingTextField, classifierChoice};
        }

        /**
         * Returns an array of dependent form components.
         *
         * @return Form components.
         */
        @Override
        public FormComponent<?>[] getDependentFormComponents() {
            return components;
        }

        /**
         * Validates the form.
         *
         * @param form a form
         */
        @Override
        public void validate(Form<?> form) {
            final FormComponent<?> formComponent0 = components[0];
            final FormComponent<?> formComponent1 = components[1];

            if (formComponent0.getInput().isEmpty() && formComponent1.getInput().isEmpty()
                    || !formComponent0.getInput().isEmpty() && !formComponent1.getInput().isEmpty()) {
                ValidationError error = new ValidationError();

                error.addKey("MoleculeNodeEditPanel.numberingOrIdentifierRequired");
                formComponent0.error(error);
            }
        }
    }
}