package leiapp.entity.moleculeplaceholder.classifier;

import leiapp.auth.WebSession;
import leiapp.ui.panel.FeedbackPanel;
import leiapp.ui.panel.ModalFormPanel;
import leiapp.ui.table.GenericDataTable;
import org.apache.wicket.ajax.AjaxRequestTarget;
import org.apache.wicket.authorization.Action;
import org.apache.wicket.authroles.authorization.strategies.role.annotations.AuthorizeAction;
import org.apache.wicket.markup.html.WebMarkupContainer;
import org.apache.wicket.markup.html.form.Form;
import org.apache.wicket.markup.html.form.NumberTextField;
import org.apache.wicket.markup.html.form.RequiredTextField;
import org.apache.wicket.markup.html.form.TextField;
import org.apache.wicket.validation.IValidatable;
import org.apache.wicket.validation.IValidator;
import org.apache.wicket.validation.ValidationError;

import java.util.List;

/**
 * A panel containing a modal window dialog to edit a molecule classifier.
 */
@AuthorizeAction(action = Action.RENDER, roles = {"SIGNED_IN"})
public class MoleculeClassifierEditPanel extends ModalFormPanel<MoleculeClassifier> {
    /**
     * A data table.
     */
    private final GenericDataTable<MoleculeClassifier> dataTable;

    /**
     * A container with data table controls.
     */
    private final WebMarkupContainer container;

    /**
     * A feedback panel.
     */
    private final FeedbackPanel feedbackPanel;

    /**
     * Creates a panel.
     *
     * @param dataTable data table that is refreshed
     * @param container a container with data table controls.
     */
    public MoleculeClassifierEditPanel(GenericDataTable<MoleculeClassifier> dataTable, WebMarkupContainer container) {
        super("moleculeClassifierEditPanel");
        this.dataTable = dataTable;
        this.container = container;
        NumberTextField<Integer> identifierTextField = new NumberTextField<>("identifier", Integer.class);
        TextField<String> shortDescriptionTextField = new RequiredTextField<>("shortDescription");
        TextField<String> descriptionTextField = new RequiredTextField<>("description");
        feedbackPanel = new FeedbackPanel();

        identifierTextField.setRequired(true);
        identifierTextField.add(new IdentifierValidator(form));
        shortDescriptionTextField.add(new ShortDescriptionValidator(form));
        descriptionTextField.add(new DescriptionValidator(form));
        getForm().add(feedbackPanel);
        getForm().add(identifierTextField);
        getForm().add(shortDescriptionTextField);
        getForm().add(descriptionTextField);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public String getTitleString() {
        MoleculeClassifier moleculeClassifier = (MoleculeClassifier) getForm().getDefaultModelObject();
        String titleString;

        if (moleculeClassifier == null) {
            titleString = getString("MoleculeClassifierEditPanel.createTitle");
        } else {
            if (new MoleculeClassifierService().isTransient(moleculeClassifier)) {
                titleString = getString("MoleculeClassifierEditPanel.createTitle");
            } else {
                titleString = getString("MoleculeClassifierEditPanel.editTitle");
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
     * Persists or merges a molecule classifier.
     *
     * @param target target that produces an Ajax response
     */
    @Override
    @SuppressWarnings("unused")
    public void onConfirm(AjaxRequestTarget target, Form<?> form) {
        MoleculeClassifierService moleculeClassifierService = new MoleculeClassifierService();
        MoleculeClassifier moleculeClassifier = (MoleculeClassifier) getForm().getDefaultModelObject();

        if (moleculeClassifierService.isTransient(moleculeClassifier)) {
            moleculeClassifierService.persist(moleculeClassifier);
        } else {
            moleculeClassifierService.merge(moleculeClassifier);
        }

        if (dataTable != null) {
            target.add(dataTable);
        }

        if (container != null) {
            target.add(container);
        }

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
     * Validates if an description is unique.
     */
    private static class DescriptionValidator implements IValidator<String> {
        /**
         * The form of the validated text field.
         */
        private final Form<MoleculeClassifier> form;

        /**
         * Creates an description validator.
         *
         * @param form form
         */
        public DescriptionValidator(Form<MoleculeClassifier> form) {
            this.form = form;
        }

        /**
         * Validates value of a form component.
         *
         * @param validatable IValidatable instance that is validated
         */
        @Override
        public void validate(IValidatable<String> validatable) {
            String description = validatable.getValue();
            MoleculeClassifierService moleculeClassifierService = new MoleculeClassifierService();
            MoleculeClassifier moleculeClassifier = (MoleculeClassifier) form.getDefaultModelObject();
            List<MoleculeClassifier> foundMoleculeClassifiers = moleculeClassifierService.findByDescription(description);

            for (MoleculeClassifier foundMoleculeClassifier : foundMoleculeClassifiers) {
                if (foundMoleculeClassifier != null && !moleculeClassifier.equals(foundMoleculeClassifier)) {
                    ValidationError error = new ValidationError();

                    error.addKey("MoleculeClassifierEditPanel.description-is-non-unique");
                    validatable.error(error);
                    break;
                }
            }
        }
    }

    /**
     * Validates if an identifier is unique.
     */
    private static class IdentifierValidator implements IValidator<Integer> {
        /**
         * The form of the validated text field.
         */
        private final Form<MoleculeClassifier> form;

        /**
         * Creates an identifier validator.
         *
         * @param form form
         */
        public IdentifierValidator(Form<MoleculeClassifier> form) {
            this.form = form;
        }

        /**
         * Validates value of a form component.
         *
         * @param validatable IValidatable instance that is validated
         */
        @Override
        public void validate(IValidatable<Integer> validatable) {
            Integer identifier = validatable.getValue();
            MoleculeClassifierService moleculeClassifierService = new MoleculeClassifierService();
            MoleculeClassifier moleculeClassifier = (MoleculeClassifier) form.getDefaultModelObject();
            List<MoleculeClassifier> foundMoleculeClassifiers = moleculeClassifierService.findByIdentifier(identifier);

            for (MoleculeClassifier foundMoleculeClassifier : foundMoleculeClassifiers) {
                if (foundMoleculeClassifier != null && !moleculeClassifier.equals(foundMoleculeClassifier)) {
                    ValidationError error = new ValidationError();

                    error.addKey("MoleculeClassifierEditPanel.identifier-is-non-unique");
                    validatable.error(error);
                    break;
                }
            }
        }
    }

    /**
     * Validates if a short description is unique.
     */
    private static class ShortDescriptionValidator implements IValidator<String> {
        /**
         * The form of the validated text field.
         */
        private final Form<MoleculeClassifier> form;

        /**
         * Creates a short description validator.
         *
         * @param form form
         */
        public ShortDescriptionValidator(Form<MoleculeClassifier> form) {
            this.form = form;
        }

        /**
         * Validates value of a form component.
         *
         * @param validatable IValidatable instance that is validated
         */
        @Override
        public void validate(IValidatable<String> validatable) {
            String shortDescription = validatable.getValue();
            MoleculeClassifierService moleculeClassifierService = new MoleculeClassifierService();
            MoleculeClassifier moleculeClassifier = (MoleculeClassifier) form.getDefaultModelObject();
            List<MoleculeClassifier> foundMoleculeClassifiers = moleculeClassifierService
                    .findByShortDescription(shortDescription);

            for (MoleculeClassifier foundMoleculeClassifier : foundMoleculeClassifiers) {
                if (foundMoleculeClassifier != null && !moleculeClassifier.equals(foundMoleculeClassifier)) {
                    ValidationError error = new ValidationError();

                    error.addKey("MoleculeClassifierEditPanel.short-description-is-non-unique");
                    validatable.error(error);
                    break;
                }
            }
        }
    }
}