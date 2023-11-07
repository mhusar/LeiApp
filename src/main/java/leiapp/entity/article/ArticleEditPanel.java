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
public class ArticleEditPanel extends Panel {
    /**
     * Creates panel to edit articles.
     *
     * @param id ID of the panel
     * @param model model of an article
     */
    public ArticleEditPanel(String id, IModel<Article> model) {
        super(id);
        Form<Article> form = new Form<>("form", new CompoundPropertyModel<>(model));
        TextField<String> articleStringTextField = new RequiredTextField<>("articleString");

        articleStringTextField.add(new ArticleStringValidator(form));
        form.add(articleStringTextField);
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
            Article article = (Article) getForm().getDefaultModelObject();
            Article mergedArticle = new ArticleService().merge(article);
            IModel<Article> mergedModel = Model.of(mergedArticle);

            getForm().modelChanging();
            getForm().setDefaultModel(new CompoundPropertyModel<>(mergedModel));
            getForm().modelChanged();

            ArticleEditPage articleEditPage = (ArticleEditPage) getPage();
            FeedbackPanel feedbackPanel = (FeedbackPanel) getForm().get("feedbackPanel");
            Label headerLabel = (Label) articleEditPage.get("header");
            Label titleLabel = (Label) articleEditPage.get("title");

            articleEditPage.modelChanging();
            articleEditPage.setDefaultModel(mergedModel);
            articleEditPage.modelChanged();

            headerLabel.modelChanging();
            headerLabel.setDefaultModel(new PropertyModel<>(mergedModel, "articleString"));
            headerLabel.modelChanged();

            titleLabel.modelChanging();
            titleLabel.setDefaultModel(new PropertyModel<>(mergedModel, "articleString"));
            titleLabel.modelChanged();

            target.add(feedbackPanel);
            target.add(headerLabel);
            target.add(titleLabel);
        }
    }

    /**
     * Validates if an article string is unique.
     */
    private static class ArticleStringValidator implements IValidator<String> {
        /**
         * The form of the validated text field.
         */
        private final Form<Article> form;

        /**
         * Creates an article string validator.
         *
         * @param form form
         */
        public ArticleStringValidator(Form<Article> form) {
            this.form = form;
        }

        /**
         * Validates value of a form component.
         *
         * @param validatable IValidatable instance that is validated
         */
        @Override
        public void validate(IValidatable<String> validatable) {
            String articleString = validatable.getValue();
            ArticleService articleService = new ArticleService();
            Article article = (Article) form.getDefaultModelObject();
            List<Article> foundArticles = articleService.findByArticleString(articleString);

            for (Article foundArticle : foundArticles) {
                if (foundArticle != null && !article.equals(foundArticle)) {
                    ValidationError error = new ValidationError();

                    error.addKey("ArticleEditPanel.article-string-is-non-unique");
                    validatable.error(error);
                    break;
                }
            }
        }
    }
}
