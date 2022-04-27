package leiapp.entity.big;

import leiapp.data.GenericDataProvider;
import leiapp.ui.label.TitleLabel;
import leiapp.ui.page.BasePage;
import leiapp.ui.panel.FeedbackPanel;
import leiapp.ui.table.*;
import leiapp.ui.table.column.CssEnumFilterPropertyColumn;
import leiapp.ui.table.column.CssPropertyColumn;
import org.apache.wicket.authroles.authorization.strategies.role.annotations.AuthorizeInstantiation;
import org.apache.wicket.extensions.markup.html.repeater.data.table.IColumn;
import org.apache.wicket.extensions.markup.html.repeater.data.table.NavigatorLabel;
import org.apache.wicket.extensions.markup.html.repeater.util.SortParam;
import org.apache.wicket.markup.html.WebMarkupContainer;
import org.apache.wicket.model.Model;
import org.apache.wicket.model.util.ListModel;

import java.util.ArrayList;
import java.util.Arrays;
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
                new SortParam<>("rowId", true));
        GenericDataTable<BigData> dataTable = new GenericDataTable<>("bigDataTable", getColumns(), dataProvider);

        WebMarkupContainer container = new ControlsContainer(dataTable);
        NavigatorLabel navigatorLabel = new NavigatorLabel("navigatorLabel", dataTable);
        PagingNavigator pagingNavigator = new PagingNavigator("pagingNavigator", dataTable, container);
        PagingNavigatorFormPanel<BigData> navigatorFormPanel = new PagingNavigatorFormPanel<>(dataTable, container);
        FilterPanel<BigData> filterPanel = new FilterPanel<>(dataTable, dataProvider, container);

        add(new FeedbackPanel());
        add(new BigDataBibliographyMessagePanel());
        add(new BigDataInformationMessagePanel());
        container.add(navigatorFormPanel);
        container.add(navigatorLabel);
        container.add(pagingNavigator);
        add(filterPanel);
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
        List<DataType.Type> dataTypes = new ArrayList<>(Arrays.asList(DataType.Type.values()));

        columns.add(new BigDataTextCopyColumn(Model.of("")));
        columns.add(new CssEnumFilterPropertyColumn<>(Model.of(getString("BigData.type")), "type", "type",
                new ListModel<>(dataTypes), Model.of(DataType.Type.NONE), "w-7-5"));
        columns.add(new CssPropertyColumn<>(Model.of(getString("BigData.rowId")), "rowId", "rowId", "w-5"));
        columns.add(new CssPropertyColumn<>(Model.of(getString("BigData.siglumOnPaper")), "siglumOnPaper", "siglumOnPaper",
                "w-7-5"));
        columns.add(new CssPropertyColumn<>(Model.of(getString("BigData.siglumInSource")), "siglumInSource", "siglumInSource",
                "w-7-5"));
        columns.add(new CssPropertyColumn<>(Model.of(getString("BigData.siglumInSourceStart")), "siglumInSourceStart",
                "siglumInSourceStart", "w-5"));
        columns.add(new CssPropertyColumn<>(Model.of(getString("BigData.siglumInSourceEnd")), "siglumInSourceEnd",
                "siglumInSourceEnd", "w-5"));
        columns.add(new CssPropertyColumn<>(Model.of(getString("BigData.leiSiglum")), "leiSiglum", "leiSiglum",
                "w-10"));
        columns.add(new CssPropertyColumn<>(Model.of(getString("BigData.dating")), "dating", "dating", "w-7-5"));
        columns.add(new CssPropertyColumn<>(Model.of(getString("BigData.langGeoCode")), "langGeoCode", "langGeoCode",
                "w-7-5"));
        columns.add(new CssPropertyColumn<>(Model.of(getString("BigData.langGeoArea")), "langGeoArea", "langGeoArea",
                "w-7-5"));
        columns.add(new CssPropertyColumn<>(Model.of(getString("BigData.langGeoPoint")), "langGeoPoint", "langGeoPoint",
                "w-7-5"));
        columns.add(new BigDataHyperlinkColumn(Model.of(getString("BigData.hyperlink"))));
        columns.add(new BigDataInformationColumn(Model.of(getString("BigData.information"))));
        columns.add(new BigDataBibliographyColumn(Model.of(getString("BigData.bibliography"))));

        return columns;
    }
}
