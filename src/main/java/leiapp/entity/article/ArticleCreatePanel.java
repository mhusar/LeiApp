package leiapp.entity.article;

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
 * A panel containing a modal window dialog to create an article.
 */
@AuthorizeAction(action = Action.RENDER, roles = {"SIGNED_IN"})
public class ArticleCreatePanel extends ModalFormPanel<Article> {
    /**
     * A data table.
     */
    private final GenericDataTable<Article> dataTable;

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
    public ArticleCreatePanel(GenericDataTable<Article> dataTable, WebMarkupContainer container) {
        super("articleCreatePanel");
        this.dataTable = dataTable;
        this.container = container;
        TextField<String> articleStringTextField = new RequiredTextField<>("articleString");
        feedbackPanel = new FeedbackPanel();

        getForm().add(feedbackPanel);
        getForm().add(articleStringTextField);
        articleStringTextField.add(new ArticleStringValidator());
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public String getTitleString() {
        return getString("ArticleCreatePanel.createTitle");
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
     * Persists an article.
     *
     * @param target target that produces an Ajax response
     */
    @Override
    @SuppressWarnings("unused")
    public void onConfirm(AjaxRequestTarget target, Form<?> form) {
        ArticleService articleService = new ArticleService();
        Article article = (Article) getForm().getDefaultModelObject();

        articleService.persist(article);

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
     * Validates if an article string is unique.
     */
    private static class ArticleStringValidator implements IValidator<String> {
        /**
         * Validates a validatable form component.
         *
         * @param validatable a validatable form component.
         */
        @Override
        public void validate(IValidatable<String> validatable) {
            String articleString = validatable.getValue();
            ArticleService articleService = new ArticleService();
            List<Article> articles = articleService.findByArticleString(articleString);

            if (articles.size() > 0) {
                ValidationError error = new ValidationError();

                error.addKey("ArticleCreatePanel.article-string-is-non-unique");
                validatable.error(error);
            }
        }
    }
}
