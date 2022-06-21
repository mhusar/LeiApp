package leiapp.entity.molecule;

import leiapp.auth.WebSession;
import leiapp.ui.panel.FeedbackPanel;
import leiapp.ui.panel.ModalFormPanel;
import leiapp.ui.table.GenericDataTable;
import org.apache.wicket.ajax.AjaxRequestTarget;
import org.apache.wicket.authorization.Action;
import org.apache.wicket.authroles.authorization.strategies.role.annotations.AuthorizeAction;
import org.apache.wicket.markup.html.WebMarkupContainer;
import org.apache.wicket.markup.html.form.Form;
import org.apache.wicket.markup.html.form.RequiredTextField;
import org.apache.wicket.markup.html.form.TextField;
import org.apache.wicket.validation.IValidatable;
import org.apache.wicket.validation.IValidator;
import org.apache.wicket.validation.ValidationError;

import java.util.List;

/**
 * A panel containing a modal window dialog to edit a molecule placeholder.
 */
@AuthorizeAction(action = Action.RENDER, roles = {"SIGNED_IN"})
public class MoleculePlaceholderEditPanel extends ModalFormPanel<MoleculePlaceholder> {
    /**
     * A data table.
     */
    private final GenericDataTable<MoleculePlaceholder> dataTable;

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
    public MoleculePlaceholderEditPanel(GenericDataTable<MoleculePlaceholder> dataTable, WebMarkupContainer container) {
        super("moleculePlaceholderEditPanel");
        this.dataTable = dataTable;
        this.container = container;
        this.feedbackPanel = new FeedbackPanel();
        TextField<String> identifierTextField = new RequiredTextField<>("identifier");

        identifierTextField.add(new IdentifierValidator(getForm()));
        getForm().add(feedbackPanel);
        getForm().add(identifierTextField);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public String getTitleString() {
        MoleculePlaceholder moleculePlaceholder = (MoleculePlaceholder) getForm().getDefaultModelObject();
        String titleString;

        if (moleculePlaceholder == null) {
            titleString = getString("MoleculePlaceholderEditPanel.createTitle");
        } else {
            if (new MoleculePlaceholderService().isTransient(moleculePlaceholder)) {
                titleString = getString("MoleculePlaceholderEditPanel.createTitle");
            } else {
                titleString = getString("MoleculePlaceholderEditPanel.editTitle");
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
     * Persists or merges a molecule placeholder.
     *
     * @param target target that produces an Ajax response
     */
    @Override
    @SuppressWarnings("unused")
    public void onConfirm(AjaxRequestTarget target, Form<?> form) {
        MoleculePlaceholderService moleculePlaceholderService = new MoleculePlaceholderService();
        MoleculePlaceholder moleculePlaceholder = (MoleculePlaceholder) getForm().getDefaultModelObject();

        if (moleculePlaceholderService.isTransient(moleculePlaceholder)) {
            moleculePlaceholder.setType(MoleculePlaceholder.Type.NORMAL);
            moleculePlaceholderService.persist(moleculePlaceholder);
        } else {
            moleculePlaceholderService.merge(moleculePlaceholder);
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
     * Validates if an molecule identifier is unique per article.
     */
    private static class IdentifierValidator implements IValidator<String> {
        /**
         * The form of the validated text field.
         */
        private final Form<?> form;

        /**
         * Creates an identifier validator.
         *
         * @param form form
         */
        public IdentifierValidator(Form<?> form) {
            this.form = form;
        }

        /**
         * Validates value of a form component.
         *
         * @param validatable IValidatable instance that is validated
         */
        @Override
        public void validate(IValidatable<String> validatable) {
            String identifier = validatable.getValue();
            MoleculePlaceholderService moleculePlaceholderService = new MoleculePlaceholderService();
            MoleculePlaceholder moleculePlaceholder = (MoleculePlaceholder) form.getDefaultModelObject();
            List<MoleculePlaceholder> foundMoleculePlaceholders = moleculePlaceholderService
                    .findByArticleAndIdentifier(moleculePlaceholder.getArticle(), identifier);

            for (MoleculePlaceholder foundMoleculePlaceholder : foundMoleculePlaceholders) {
                if (foundMoleculePlaceholder != null && !moleculePlaceholder.equals(foundMoleculePlaceholder)) {
                    ValidationError error = new ValidationError();

                    error.addKey("MoleculePlaceholderEditPanel.identifier-is-non-unique");
                    validatable.error(error);
                    break;
                }
            }
        }
    }
}