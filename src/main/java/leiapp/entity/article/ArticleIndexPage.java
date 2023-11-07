package leiapp.entity.article;

import leiapp.data.SortableDataProvider;
import leiapp.ui.label.TitleLabel;
import leiapp.ui.page.BasePage;
import leiapp.ui.panel.FeedbackPanel;
import leiapp.ui.table.*;
import org.apache.wicket.ajax.AjaxRequestTarget;
import org.apache.wicket.ajax.markup.html.AjaxLink;
import org.apache.wicket.authroles.authorization.strategies.role.annotations.AuthorizeInstantiation;
import org.apache.wicket.extensions.markup.html.repeater.data.table.IColumn;
import org.apache.wicket.extensions.markup.html.repeater.data.table.NavigatorLabel;
import org.apache.wicket.extensions.markup.html.repeater.util.SortParam;
import org.apache.wicket.markup.html.WebMarkupContainer;
import org.apache.wicket.model.CompoundPropertyModel;
import org.apache.wicket.model.Model;
import org.apache.wicket.model.ResourceModel;

import java.util.ArrayList;
import java.util.List;

/**
 * An index page that lists all available articles in a data table.
 */
@AuthorizeInstantiation({"SIGNED_IN"})
public class ArticleIndexPage extends BasePage {
    /**
     * Creates an article index page.
     */
    public ArticleIndexPage() {
        SortableDataProvider<Article> dataProvider = new SortableDataProvider<>(Article.class,
                new SortParam<>("articleString", true));
        GenericDataTable<Article> dataTable = new GenericDataTable<>("articleDataTable", getColumns(), dataProvider);

        WebMarkupContainer container = new ControlsContainer(dataTable);
        NavigatorLabel navigatorLabel = new NavigatorLabel("navigatorLabel", dataTable);
        PagingNavigator pagingNavigator = new PagingNavigator("pagingNavigator", dataTable, container);
        PagingNavigatorFormPanel<Article> navigatorFormPanel = new PagingNavigatorFormPanel<>(dataTable, container);

        add(new ArticleCreatePanel(dataTable, container));
        add(new ArticleDeleteConfirmPanel(dataTable, container));
        add(new FilterPropertyChoicePanel<>(dataTable, container));
        add(new FeedbackPanel());
        add(new NewButton());
        container.add(navigatorFormPanel);
        container.add(navigatorLabel);
        container.add(pagingNavigator);
        add(container.setOutputMarkupId(true));
        add(dataTable);
    }

    /**
     * Called when an article index page is initialized.
     */
    @Override
    protected void onInitialize() {
        super.onInitialize();
        add(new TitleLabel(getString("ArticleIndexPage.header")));
    }

    /**
     * Returns the list of columns of the data table.
     *
     * @return A list of columns.
     */
    private List<IColumn<Article, String>> getColumns() {
        List<IColumn<Article, String>> columns = new ArrayList<>();

        columns.add(new ArticleStringPropertyColumn(new ResourceModel("Article.articleString"), "articleString",
                "articleString"));
        columns.add(new ArticleActionPanelColumn(Model.of("")));

        return columns;
    }

    /**
     * A button which runs an article form panel to create a new article.
     */
    private static class NewButton extends AjaxLink<Void> {
        /**
         * Creates a button.
         */
        public NewButton() {
            super("new");
        }

        /**
         * Called on button click.
         *
         * @param target target that produces an Ajax response
         */
        @Override
        public void onClick(AjaxRequestTarget target) {
            ArticleCreatePanel articleCreatePanel = (ArticleCreatePanel) getPage().get("articleCreatePanel");
            Article article = new Article();
            CompoundPropertyModel<Article> model = new CompoundPropertyModel<>(article);

            articleCreatePanel.show(target, model);
        }
    }
}
