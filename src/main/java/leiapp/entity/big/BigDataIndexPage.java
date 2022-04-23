package leiapp.entity.big;

import leiapp.data.GenericDataProvider;
import leiapp.ui.label.TitleLabel;
import leiapp.ui.page.BasePage;
import leiapp.ui.panel.FeedbackPanel;
import leiapp.ui.table.*;
import org.apache.wicket.authroles.authorization.strategies.role.annotations.AuthorizeInstantiation;
import org.apache.wicket.extensions.markup.html.repeater.data.table.IColumn;
import org.apache.wicket.extensions.markup.html.repeater.data.table.NavigatorLabel;
import org.apache.wicket.extensions.markup.html.repeater.data.table.PropertyColumn;
import org.apache.wicket.extensions.markup.html.repeater.util.SortParam;
import org.apache.wicket.markup.html.WebMarkupContainer;
import org.apache.wicket.model.Model;

import java.util.ArrayList;
import java.util.List;

/**
 * An index page that lists all available Big data entities in a data table.
 */
@AuthorizeInstantiation({"SIGNED_IN"})
public class BigDataIndexPage extends BasePage {
    /**
     * Creates an BiG data index page.
     */
    public BigDataIndexPage() {
        GenericDataProvider<BigData> dataProvider = new GenericDataProvider<>(BigData.class,
                new SortParam<>("id", true));
        GenericDataTable<BigData> dataTable = new GenericDataTable<>("bigDataTable", getColumns(), dataProvider);

        WebMarkupContainer container = new ControlsContainer(dataTable);
        NavigatorLabel navigatorLabel = new NavigatorLabel("navigatorLabel", dataTable);
        PagingNavigator pagingNavigator = new PagingNavigator("pagingNavigator", dataTable, container);
        PagingNavigatorFormPanel<BigData> navigatorFormPanel = new PagingNavigatorFormPanel<>(dataTable, container);

        add(new FilterPropertyChoicePanel<>(dataTable, container));
        add(new FeedbackPanel());
        container.add(navigatorFormPanel);
        container.add(navigatorLabel);
        container.add(pagingNavigator);
        add(container.setOutputMarkupId(true));
        add(dataTable);
    }

    /**
     * Called when an BiG data index page is initialized.
     */
    @Override
    protected void onInitialize() {
        super.onInitialize();
        add(new TitleLabel(getString("BigDataIndexPage.header")));
    }

    /**
     * Returns the list of columns of the data table.
     *
     * @return A list of columns.
     */
    private List<IColumn<BigData, String>> getColumns() {
        List<IColumn<BigData, String>> columns = new ArrayList<>();

        columns.add(new BigDataTextCopyColumn(Model.of("")));
        columns.add(new PropertyColumn<>(Model.of(getString("BigData.rowId")), "rowId", "rowId"));
        columns.add(new PropertyColumn<>(Model.of(getString("BigData.stampId")), "stampId", "stampId"));
        columns.add(new PropertyColumn<>(Model.of(getString("BigData.type")), "type", "type"));
        columns.add(new PropertyColumn<>(Model.of(getString("BigData.leiSiglum")), "leiSiglum", "leiSiglum"));
        columns.add(new PropertyColumn<>(Model.of(getString("BigData.langGeoArea")), "langGeoArea", "langGeoArea"));
        columns.add(new PropertyColumn<>(Model.of(getString("BigData.langGeoPoint")), "langGeoPoint", "langGeoPoint"));
        columns.add(new PropertyColumn<>(Model.of(getString("BigData.dating")), "dating", "dating"));

        return columns;
    }
}
