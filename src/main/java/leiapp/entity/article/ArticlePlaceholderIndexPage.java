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
import org.apache.wicket.extensions.markup.html.repeater.data.table.PropertyColumn;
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
public class ArticlePlaceholderIndexPage extends BasePage {
    /**
     * Creates an article index page.
     */
    public ArticlePlaceholderIndexPage() {
        SortableDataProvider<ArticlePlaceholder> dataProvider = new SortableDataProvider<>(ArticlePlaceholder.class,
                new SortParam<>("identifier", true));
        GenericDataTable<ArticlePlaceholder> dataTable = new GenericDataTable<>("articlePlaceholderDataTable",
                getColumns(), dataProvider);

        WebMarkupContainer container = new ControlsContainer(dataTable);
        NavigatorLabel navigatorLabel = new NavigatorLabel("navigatorLabel", dataTable);
        PagingNavigator pagingNavigator = new PagingNavigator("pagingNavigator", dataTable, container);
        PagingNavigatorFormPanel<ArticlePlaceholder> navigatorFormPanel = new PagingNavigatorFormPanel<>(dataTable, container);

        add(new ArticlePlaceholderCreatePanel(dataTable, container));
        add(new ArticlePlaceholderDeleteConfirmPanel(dataTable, container));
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
        add(new TitleLabel(getString("ArticlePlaceholderIndexPage.header")));
    }

    /**
     * Returns the list of columns of the data table.
     *
     * @return A list of columns.
     */
    private List<IColumn<ArticlePlaceholder, String>> getColumns() {
        List<IColumn<ArticlePlaceholder, String>> columns = new ArrayList<>();

        columns.add(new IdentifierPropertyColumn(new ResourceModel("Article.identifier"), "identifier", "identifier"));
        columns.add(new ArticlePlaceholderActionPanelColumn(Model.of("")));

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
            ArticlePlaceholderCreatePanel articlePlaceholderCreatePanel = (ArticlePlaceholderCreatePanel) getPage()
                    .get("articlePlaceholderCreatePanel");
            ArticlePlaceholder articlePlaceholder = new ArticlePlaceholder();
            CompoundPropertyModel<ArticlePlaceholder> model = new CompoundPropertyModel<>(articlePlaceholder);

            articlePlaceholderCreatePanel.show(target, model);
        }
    }
}
