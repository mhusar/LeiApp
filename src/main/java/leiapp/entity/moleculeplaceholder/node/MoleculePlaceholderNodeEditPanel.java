package leiapp.entity.moleculeplaceholder.node;

import leiapp.auth.WebSession;
import leiapp.entity.moleculeplaceholder.classifier.MoleculeClassifier;
import leiapp.entity.moleculeplaceholder.classifier.MoleculeClassifierService;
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
 * A panel containing a modal window dialog to edit a molecule placeholder nodes.
 */
@AuthorizeAction(action = Action.RENDER, roles = {"SIGNED_IN"})
public class MoleculePlaceholderNodeEditPanel extends ModalFormPanel<MoleculePlaceholderNode> {
    /**
     * A nested tree.
     */
    private final NestedTree<MoleculePlaceholderNode> tree;

    /**
     * Manages the selected node of a tree.
     */
    private final SelectableTreeContent<MoleculePlaceholderNode> content;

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
    public MoleculePlaceholderNodeEditPanel(NestedTree<MoleculePlaceholderNode> tree,
                                            SelectableTreeContent<MoleculePlaceholderNode> content) {
        super("moleculePlaceholderNodeEditPanel");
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
        MoleculePlaceholderNode selectedNode = content.getSelected().getObject();

        if (moleculePlaceholderNodeService.isTransient(moleculePlaceholderNode)) {
            moleculePlaceholderNodeService.persist(moleculePlaceholderNode);
            moleculePlaceholderNodeService.addToParent(moleculePlaceholderNode, selectedNode);
        } else {
            MoleculePlaceholderNode mergedNode = moleculePlaceholderNodeService.merge(moleculePlaceholderNode);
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

                error.addKey("MoleculePlaceholderNodeEditPanel.numberingOrIdentifierRequired");
                formComponent0.error(error);
            }
        }
    }
}