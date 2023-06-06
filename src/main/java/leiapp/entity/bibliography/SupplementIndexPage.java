package leiapp.entity.bibliography;

import leiapp.data.SortableDataProvider;
import leiapp.ui.label.TitleLabel;
import leiapp.ui.page.BasePage;
import leiapp.ui.panel.FeedbackPanel;
import leiapp.ui.table.*;
import leiapp.ui.table.column.CssPropertyColumn;
import org.apache.wicket.authroles.authorization.strategies.role.annotations.AuthorizeInstantiation;
import org.apache.wicket.extensions.markup.html.repeater.data.table.IColumn;
import org.apache.wicket.extensions.markup.html.repeater.data.table.NavigatorLabel;
import org.apache.wicket.extensions.markup.html.repeater.data.table.PropertyColumn;
import org.apache.wicket.extensions.markup.html.repeater.util.SortParam;
import org.apache.wicket.markup.html.WebMarkupContainer;
import org.apache.wicket.markup.html.link.Link;
import org.apache.wicket.model.Model;
import org.apache.wicket.model.ResourceModel;

import java.util.ArrayList;
import java.util.List;

/**
 * An index page that lists all available supplement entities in a data table.
 */
@AuthorizeInstantiation({"SIGNED_IN"})
public class SupplementIndexPage extends BasePage {
    /**
     * Creates a supplement index page.
     */
    public SupplementIndexPage() {
        SortableDataProvider<Supplement> dataProvider = new SortableDataProvider<>(Supplement.class,
                new SortParam<>("siglum", true));
        GenericDataTable<Supplement> dataTable = new GenericDataTable<>("supplementDataTable", getColumns(),
                dataProvider);

        WebMarkupContainer container = new ControlsContainer(dataTable);
        NavigatorLabel navigatorLabel = new NavigatorLabel("navigatorLabel", dataTable);
        PagingNavigator pagingNavigator = new PagingNavigator("pagingNavigator", dataTable, container);
        PagingNavigatorFormPanel<Supplement> navigatorFormPanel = new PagingNavigatorFormPanel<>(dataTable, container);

        add(new SupplementDeleteConfirmPanel(dataTable, container));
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
     * Called when a supplement index page is initialized.
     */
    @Override
    protected void onInitialize() {
        super.onInitialize();
        add(new TitleLabel(getString("SupplementIndexPage.header")));
    }

    /**
     * Returns the list of columns of the data table.
     *
     * @return A list of columns.
     */
    private List<IColumn<Supplement, String>> getColumns() {
        List<IColumn<Supplement, String>> columns = new ArrayList<>();

        columns.add(new CssPropertyColumn<>(new ResourceModel("Supplement.siglum"), "siglum", "siglum",
                "w-20"));
        columns.add(new CssPropertyColumn<>(new ResourceModel("Supplement.description"), "description", "description",
                "w-70"));
        columns.add(new SupplementActionPanelColumn(Model.of("")));

        return columns;
    }

    /**
     * A button which runs a supplement edit form to create a new supplement.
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
            setResponsePage(new SupplementEditPage(SupplementIndexPage.class));
        }
    }

    /**
     * A button which runs a supplement edit form to create a new supplement.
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
            setResponsePage(new SupplementEditPage());
        }
    }
}
