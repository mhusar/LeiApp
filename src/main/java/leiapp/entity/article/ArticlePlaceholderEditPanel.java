package leiapp.entity.article;

import leiapp.ui.panel.FeedbackPanel;
import org.apache.wicket.ajax.AjaxRequestTarget;
import org.apache.wicket.ajax.markup.html.form.AjaxButton;
import org.apache.wicket.authorization.Action;
import org.apache.wicket.authroles.authorization.strategies.role.annotations.AuthorizeAction;
import org.apache.wicket.markup.html.basic.Label;
import org.apache.wicket.markup.html.form.Form;
import org.apache.wicket.markup.html.form.RequiredTextField;
import org.apache.wicket.markup.html.form.TextField;
import org.apache.wicket.markup.html.panel.Panel;
import org.apache.wicket.model.CompoundPropertyModel;
import org.apache.wicket.model.IModel;
import org.apache.wicket.model.Model;
import org.apache.wicket.model.PropertyModel;
import org.apache.wicket.validation.IValidatable;
import org.apache.wicket.validation.IValidator;
import org.apache.wicket.validation.ValidationError;

import java.util.List;

/**
 * A panel used to edit articles.
 */
@AuthorizeAction(action = Action.RENDER, roles = {"SIGNED_IN"})
public class ArticlePlaceholderEditPanel extends Panel {
    /**
     * Creates panel to edit articles.
     *
     * @param id ID of the panel
     * @param model model of an article
     */
    public ArticlePlaceholderEditPanel(String id, IModel<ArticlePlaceholder> model) {
        super(id);
        Form<ArticlePlaceholder> form = new Form<>("form", new CompoundPropertyModel<>(model));
        TextField<String> identifierTextField = new RequiredTextField<>("identifier");

        identifierTextField.add(new IdentifierValidator(form));
        form.add(identifierTextField);
        form.add(new FeedbackPanel());
        add(new SubmitButton(form));
        add(form);
    }

    /**
     * Submits the form when clicked.
     */
    private static class SubmitButton extends AjaxButton {
        /**
         * Creates a button.
         *
         * @param form a form
         */
        public SubmitButton(Form<?> form) {
            super("submitButton", form);
        }

        /**
         * Called on error
         *
         * @param target request target
         */
        @Override
        protected void onError(AjaxRequestTarget target) {
            target.add(getForm().get("feedbackPanel"));
        }

        /**
         * Called when the button is clicked.
         *
         * @param target target that produces an Ajax response
         */
        @Override
        public void onSubmit(AjaxRequestTarget target) {
            ArticlePlaceholder article = (ArticlePlaceholder) getForm().getDefaultModelObject();
            ArticlePlaceholder mergedArticle = new ArticlePlaceholderService().merge(article);
            IModel<ArticlePlaceholder> mergedModel = Model.of(mergedArticle);

            getForm().modelChanging();
            getForm().setDefaultModel(new CompoundPropertyModel<>(mergedModel));
            getForm().modelChanged();

            ArticlePlaceholderEditPage articlePlaceholderEditPage = (ArticlePlaceholderEditPage) getPage();
            FeedbackPanel feedbackPanel = (FeedbackPanel) getForm().get("feedbackPanel");
            Label headerLabel = (Label) articlePlaceholderEditPage.get("header");
            Label titleLabel = (Label) articlePlaceholderEditPage.get("title");

            articlePlaceholderEditPage.modelChanging();
            articlePlaceholderEditPage.setDefaultModel(mergedModel);
            articlePlaceholderEditPage.modelChanged();

            headerLabel.modelChanging();
            headerLabel.setDefaultModel(new PropertyModel<>(mergedModel, "identifier"));
            headerLabel.modelChanged();

            titleLabel.modelChanging();
            titleLabel.setDefaultModel(new PropertyModel<>(mergedModel, "identifier"));
            titleLabel.modelChanged();

            target.add(feedbackPanel);
            target.add(headerLabel);
            target.add(titleLabel);
        }
    }

    /**
     * Validates if an article identifier is unique.
     */
    private static class IdentifierValidator implements IValidator<String> {
        /**
         * The form of the validated text field.
         */
        private final Form<ArticlePlaceholder> form;

        /**
         * Creates an identifier validator.
         *
         * @param form form
         */
        public IdentifierValidator(Form<ArticlePlaceholder> form) {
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
            ArticlePlaceholderService articlePlaceholderService = new ArticlePlaceholderService();
            ArticlePlaceholder articlePlaceholder = (ArticlePlaceholder) form.getDefaultModelObject();
            List<ArticlePlaceholder> foundArticlePlaceholders = articlePlaceholderService.findByIdentifier(identifier);

            for (ArticlePlaceholder foundArticlePlaceholder : foundArticlePlaceholders) {
                if (foundArticlePlaceholder != null && !articlePlaceholder.equals(foundArticlePlaceholder)) {
                    ValidationError error = new ValidationError();

                    error.addKey("ArticlePlaceholderEditPanel.identifier-is-non-unique");
                    validatable.error(error);
                    break;
                }
            }
        }
    }
}
