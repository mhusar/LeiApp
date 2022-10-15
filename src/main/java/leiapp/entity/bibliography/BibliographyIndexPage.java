package leiapp.entity.bibliography;

import leiapp.data.SortableDataProvider;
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
import org.apache.wicket.model.ResourceModel;
import org.apache.wicket.model.util.ListModel;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * An index page that lists all available bibliography entries in a data table.
 */
@AuthorizeInstantiation({"SIGNED_IN"})
public class BibliographyIndexPage extends BasePage {
    /**
     * Creates a bibliography index page.
     */
    public BibliographyIndexPage() {
        SortableDataProvider<Bibliography> dataProvider = new SortableDataProvider<>(Bibliography.class,
                new SortParam<>("rowId", true));
        GenericDataTable<Bibliography> dataTable = new GenericDataTable<>("bibliographyTable", getColumns(),
                dataProvider);

        WebMarkupContainer container = new ControlsContainer(dataTable);
        NavigatorLabel navigatorLabel = new NavigatorLabel("navigatorLabel", dataTable);
        PagingNavigator pagingNavigator = new PagingNavigator("pagingNavigator", dataTable, container);
        PagingNavigatorFormPanel<Bibliography> navigatorFormPanel = new PagingNavigatorFormPanel<>(dataTable,
                container);
        FilterPanel<Bibliography> filterPanel = new FilterPanel<>(dataTable, dataProvider, container);

        add(new FeedbackPanel());
        add(new BibliographyInformationMessagePanel());
        container.add(navigatorFormPanel);
        container.add(navigatorLabel);
        container.add(pagingNavigator);
        add(filterPanel);
        add(container.setOutputMarkupId(true));
        add(dataTable);
    }

    /**
     * Called when a bibliography index page is initialized.
     */
    @Override
    protected void onInitialize() {
        super.onInitialize();
        add(new TitleLabel(getString("BibliographyIndexPage.header")));
    }

    /**
     * Returns the list of columns of the data table.
     *
     * @return A list of columns.
     */
    private List<IColumn<Bibliography, String>> getColumns() {
        List<IColumn<Bibliography, String>> columns = new ArrayList<>();
        List<BibliographyType.Type> dataTypes = new ArrayList<>(Arrays.asList(BibliographyType.Type.values()));

        columns.add(new CssEnumFilterPropertyColumn<>(new ResourceModel("Bibliography.type"), "type", "type",
                new ListModel<>(dataTypes), Model.of(BibliographyType.Type.NONE), "w-7-5"));
        columns.add(new CssPropertyColumn<>(new ResourceModel("Bibliography.rowId"), "rowId", "rowId", "w-5"));
        columns.add(new CssPropertyColumn<>(new ResourceModel("Bibliography.siglumInSource"), "siglumInSource",
                "siglumInSource", "w-7-5"));
        columns.add(new CssPropertyColumn<>(new ResourceModel("Bibliography.siglumInSourceStart"),
                "siglumInSourceStart", "siglumInSourceStart", "w-5"));
        columns.add(new CssPropertyColumn<>(new ResourceModel("Bibliography.siglumInSourceEnd"), "siglumInSourceEnd",
                "siglumInSourceEnd", "w-5"));
        columns.add(new CssPropertyColumn<>(new ResourceModel("Bibliography.leiSiglum"), "leiSiglum", "leiSiglum",
                "w-10"));
        columns.add(new CssPropertyColumn<>(new ResourceModel("Bibliography.dating"), "dating", "dating", "w-7-5"));
        columns.add(new CssPropertyColumn<>(new ResourceModel("Bibliography.langGeoArea"), "langGeoArea",
                "langGeoArea", "w-7-5"));
        columns.add(new CssPropertyColumn<>(new ResourceModel("Bibliography.langGeoPoint"), "langGeoPoint",
                "langGeoPoint", "w-7-5"));
        columns.add(new BibliographyHyperlinkColumn(new ResourceModel("Bibliography.hyperlink")));
        columns.add(new BibliographyInformationColumn(new ResourceModel("Bibliography.information")));

        return columns;
    }
}
