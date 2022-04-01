package leiapp.entity.diaphasia;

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
 * An index page that lists all available diaphasia in a data table.
 */
@AuthorizeInstantiation({"SIGNED_IN"})
public class DiaphasiaIndexPage extends BasePage {
    /**
     * Creates a diaphasia index page.
     */
    public DiaphasiaIndexPage() {
        GenericDataProvider<Diaphasia> dataProvider = new GenericDataProvider<>(Diaphasia.class,
                new SortParam<>("firstName", true));
        GenericDataTable<Diaphasia> dataTable = new GenericDataTable<>("diaphasiaDataTable", getColumns(), dataProvider);

        WebMarkupContainer container = new WebMarkupContainer("container");
        NavigatorLabel navigatorLabel = new NavigatorLabel("navigatorLabel", dataTable);
        PagingNavigator pagingNavigator = new PagingNavigator("pagingNavigator", dataTable, container);
        PagingNavigatorFormPanel<Diaphasia> navigatorFormPanel = new PagingNavigatorFormPanel<>(dataTable, container);

        add(new DiaphasiaDeleteConfirmPanel(dataTable, container));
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
     * Called when a diaphasia index page is initialized.
     */
    @Override
    protected void onInitialize() {
        super.onInitialize();
        add(new TitleLabel(getString("DiaphasiaIndexPage.header")));
    }

    /**
     * Returns the list of columns of the data table.
     *
     * @return A list of columns.
     */
    private List<IColumn<Diaphasia, String>> getColumns() {
        List<IColumn<Diaphasia, String>> columns = new ArrayList<>();

        columns.add(new PropertyColumn<>(Model.of(getString("Diaphasia.name")), "name", "name"));
        columns.add(new PropertyColumn<>(Model.of(getString("Diaphasia.abbreviation")), "abbreviation",
                "abbreviation"));
        columns.add(new DiaphasiaActionPanelColumn(Model.of("")));

        return columns;
    }

    /**
     * A button which runs a diaphasia edit form to create new diaphasia.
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
            setResponsePage(new DiaphasiaEditPage(DiaphasiaIndexPage.class));
        }
    }

    /**
     * A button which runs a diaphasia edit form to create new diaphasia.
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
            setResponsePage(new DiaphasiaEditPage());
        }
    }
}
