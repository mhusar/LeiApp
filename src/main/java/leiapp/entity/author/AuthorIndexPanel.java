package leiapp.entity.author;

import leiapp.entity.article.Article;
import leiapp.entity.article.ArticleService;
import leiapp.ui.table.RowSelectBehavior;
import org.apache.wicket.ajax.AjaxRequestTarget;
import org.apache.wicket.ajax.form.AjaxFormComponentUpdatingBehavior;
import org.apache.wicket.ajax.markup.html.form.AjaxButton;
import org.apache.wicket.ajax.markup.html.form.AjaxCheckBox;
import org.apache.wicket.authorization.Action;
import org.apache.wicket.authroles.authorization.strategies.role.annotations.AuthorizeAction;
import org.apache.wicket.markup.html.WebMarkupContainer;
import org.apache.wicket.markup.html.basic.Label;
import org.apache.wicket.markup.html.form.Form;
import org.apache.wicket.markup.html.form.TextField;
import org.apache.wicket.markup.html.panel.Panel;
import org.apache.wicket.markup.repeater.Item;
import org.apache.wicket.markup.repeater.data.DataView;
import org.apache.wicket.markup.repeater.data.IDataProvider;
import org.apache.wicket.markup.repeater.data.ListDataProvider;
import org.apache.wicket.model.IModel;
import org.apache.wicket.model.Model;
import org.apache.wicket.model.PropertyModel;

import java.util.List;

/**
 * An index panel that lists authors of an article in a data table.
 */
@AuthorizeAction(action = Action.RENDER, roles = {"SIGNED_IN"})
public class AuthorIndexPanel extends Panel {
    /**
     * Model of the parent article.
     */
    IModel<Article> model;

    /**
     * A data provider for article authors.
     */
    IDataProvider<Author> dataProvider;

    /**
     * An author auto-complete textfield used to select users.
     */
    private final LeiAuthorAutoCompleteTextField authorTextField;

    /**
     * The container of the data view for authors.
     */
    private final WebMarkupContainer authorDataViewContainer;

    /**
     * Creates an author index panel.
     *
     * @param id ID of the panel
     * @param model model of an article
     */
    public AuthorIndexPanel(String id, IModel<Article> model) {
        super(id);

        this.model = model;
        dataProvider = new ArticleAuthorDataProvider(model);
        AuthorDataView authorDataView = new AuthorDataView(dataProvider);
        authorDataViewContainer = new WebMarkupContainer("authorDataViewContainer");
        authorTextField = new LeiAuthorAutoCompleteTextField("author", new Model<>(null));
        Form<Author> form = new Form<>("form");

        authorDataViewContainer.add(authorDataView);
        add(authorDataViewContainer.setOutputMarkupId(true));
        form.add(authorTextField);
        form.add(new AddAuthorButton());
        add(form);
    }

    /**
     * A button which adds an author to authors of an article.
     */
    private final class AddAuthorButton extends AjaxButton {
        /**
         * Creates an add author button.
         */
        public AddAuthorButton() {
            super("addAuthorButton");
        }

        /**
         * Called on submit.
         *
         * @param target target that produces an Ajax response
         */
        @Override
        protected void onSubmit(AjaxRequestTarget target) {
            Author author = authorTextField.getModelObject();

            if (author != null) {
                modelChanging();
                model = Model.of(new ArticleService().addAuthor(model.getObject(), author));
                modelChanged();
            }

            target.add(authorDataViewContainer);
        }
    }

    /**
     * A data provider for article authors.
     */
    private static class ArticleAuthorDataProvider extends ListDataProvider<Author> {
        /**
         * Model of the parent article.
         */
        IModel<Article> model;

        /**
         * Creates a data provider.
         *
         * @param model model of parent article
         */
        public ArticleAuthorDataProvider(IModel<Article> model) {
            this.model = model;
        }

        /**
         * Lazy loads data for data provider.
         *
         * @return A list of authors.
         */
        @Override
        protected List<Author> getData() {
            return new AuthorService().getAuthorsOfArticle(model.getObject());
        }
    }

    /**
     * A data view for authors.
     */
    private class AuthorDataView extends DataView<Author> {
        /**
         * Creates a data view for authors.
         *
         * @param dataProvider a data provider
         */
        protected AuthorDataView(IDataProvider<Author> dataProvider) {
            super("authorDataView", dataProvider);
            add(new RowSelectBehavior());
        }

        /**
         * Populates data view items.
         *
         * @param item a data view item
         */
        @Override
        protected void populateItem(Item<Author> item) {
            IndexChangeBehavior behavior = new IndexChangeBehavior(item.getModelObject(), item.getIndex());

            item.add(new TextField<>("index", Model.of(item.getIndex())).add(behavior));
            item.add(new Label("label", item.getModelObject().getLabel()));
            item.add(new Label("dateOfBirth", item.getModelObject().getDateOfBirth()));
            item.add(new AjaxCheckBox("selected", new PropertyModel<>(item.getModelObject(), "selected")) {
                @Override
                protected void onUpdate(AjaxRequestTarget target) {
                }
            });
        }
    }

    /**
     * A change behavior for index text fields.
     */
    private class IndexChangeBehavior extends AjaxFormComponentUpdatingBehavior {
        /**
         * An author model.
         */
        private final Author author;

        /**
         * Index in the list of authors.
         */
        private final int index;

        /**
         * Creates a behavior.
         *
         * @param author an author object
         */
        public IndexChangeBehavior(Author author, int index) {
            super("change");
            this.author = author;
            this.index = index;
        }

        /**
         * Called on update.
         *
         * @param target target that produces an Ajax response
         */
        @Override
        protected void onUpdate(AjaxRequestTarget target) {
            String input = getFormComponent().getInput();
            AuthorService authorService = new AuthorService();
            List<Author> articleAuthors = authorService.getAuthorsOfArticle(model.getObject());

            try {
                int newIndex = Integer.parseInt(input);

                if (newIndex >= 0 && index != newIndex && newIndex < dataProvider.size()) {
                    articleAuthors.remove(author);
                    articleAuthors.add(newIndex, author);

                    authorService.setAuthorsOfArticle(model.getObject().getId(), articleAuthors);
                }
            } catch (NumberFormatException ignored) {
            } finally {
                target.add(authorDataViewContainer);
            }
        }
    }
}
