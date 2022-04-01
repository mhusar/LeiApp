package leiapp.entity.grammcat;

import leiapp.data.GenericDataProvider;
import leiapp.ui.label.TitleLabel;
import leiapp.ui.page.BasePage;
import leiapp.ui.panel.FeedbackPanel;
import leiapp.ui.table.FilterPropertyChoicePanel;
import leiapp.ui.table.GenericDataTable;
import leiapp.ui.table.PagingNavigator;
import leiapp.ui.table.PagingNavigatorFormPanel;
import org.apache.wicket.authroles.authorization.strategies.role.annotations.AuthorizeInstantiation;
import org.apache.wicket.extensions.markup.html.repeater.data.table.IColumn;
import org.apache.wicket.extensions.markup.html.repeater.data.table.NavigatorLabel;
import org.apache.wicket.extensions.markup.html.repeater.data.table.PropertyColumn;
import org.apache.wicket.extensions.markup.html.repeater.util.SortParam;
import org.apache.wicket.markup.html.WebMarkupContainer;
import org.apache.wicket.markup.html.link.Link;
import org.apache.wicket.model.Model;

import java.util.ArrayList;
import java.util.List;

/**
 * An index page that lists all available grammatical categories in a data table.
 */
@AuthorizeInstantiation({"SIGNED_IN"})
public class GrammCatIndexPage extends BasePage {
    /**
     * Creates a grammatical category index page.
     */
    public GrammCatIndexPage() {
        GenericDataProvider<GrammCat> dataProvider = new GenericDataProvider<>(GrammCat.class,
                new SortParam<>("firstName", true));
        GenericDataTable<GrammCat> dataTable = new GenericDataTable<>("grammCatDataTable", getColumns(), dataProvider);

        WebMarkupContainer container = new WebMarkupContainer("container");
        NavigatorLabel navigatorLabel = new NavigatorLabel("navigatorLabel", dataTable);
        PagingNavigator pagingNavigator = new PagingNavigator("pagingNavigator", dataTable, container);
        PagingNavigatorFormPanel<GrammCat> navigatorFormPanel = new PagingNavigatorFormPanel<>(dataTable, container);

        add(new GrammCatDeleteConfirmPanel(dataTable, container));
        add(new FilterPropertyChoicePanel<>(dataTable, container));
        add(new FeedbackPanel());
        add(new NewButton());
        add(new BatchProcessingButton());
        container.add(navigatorFormPanel);
        container.add(navigatorLabel);
        container.add(pagingNavigator);
        add(container.setOutputMarkupId(true));
        add(dataTable);
    }

    /**
     * Called when a grammatical category index page is initialized.
     */
    @Override
    protected void onInitialize() {
        super.onInitialize();
        add(new TitleLabel(getString("GrammCatIndexPage.header")));
    }

    /**
     * Returns the list of columns of the data table.
     *
     * @return A list of columns.
     */
    private List<IColumn<GrammCat, String>> getColumns() {
        List<IColumn<GrammCat, String>> columns = new ArrayList<>();

        columns.add(new PropertyColumn<>(Model.of(getString("GrammCat.name")), "name", "name"));
        columns.add(new PropertyColumn<>(Model.of(getString("GrammCat.abbreviation")), "abbreviation", "abbreviation"));
        columns.add(new GrammCatActionPanelColumn(Model.of("")));

        return columns;
    }

    /**
     * A button which runs a grammatical category edit form to create a new grammatical category.
     */
    private static class NewButton extends Link<Void> {
        /**
         * Creates a button.
         */
        public NewButton() {
            super("new");
        }

        /**
         * Called on button click.
         */
        @Override
        public void onClick() {
            setResponsePage(new GrammCatEditPage(GrammCatIndexPage.class));
        }
    }

    /**
     * A button which runs a grammatical category edit form to create new grammatical categories.
     */
    private static class BatchProcessingButton extends Link<Void> {
        /**
         * Creates a batch processing button.
         */
        public BatchProcessingButton() {
            super("batchProcessing");
        }

        /**
         * Called on button click.
         */
        @Override
        public void onClick() {
            setResponsePage(new GrammCatEditPage());
        }
    }
}
