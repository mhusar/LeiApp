package leiapp.entity.geography;

import leiapp.data.SortableDataProvider;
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
import org.apache.wicket.markup.html.link.Link;
import org.apache.wicket.model.Model;
import org.apache.wicket.model.ResourceModel;

import java.util.ArrayList;
import java.util.List;

/**
 * An index page that lists all available language geography entities in a data table.
 */
@AuthorizeInstantiation({"SIGNED_IN"})
public class LangGeoIndexPage extends BasePage {
    /**
     * Creates a language geography index page.
     */
    public LangGeoIndexPage() {
        SortableDataProvider<LangGeo> dataProvider = new SortableDataProvider<>(LangGeo.class,
                new SortParam<>("languageName", true));
        GenericDataTable<LangGeo> dataTable = new GenericDataTable<>("langGeoDataTable", getColumns(), dataProvider);

        WebMarkupContainer container = new ControlsContainer(dataTable);
        NavigatorLabel navigatorLabel = new NavigatorLabel("navigatorLabel", dataTable);
        PagingNavigator pagingNavigator = new PagingNavigator("pagingNavigator", dataTable, container);
        PagingNavigatorFormPanel<LangGeo> navigatorFormPanel = new PagingNavigatorFormPanel<>(dataTable, container);

        add(new LangGeoDeleteConfirmPanel(dataTable, container));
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
     * Called when a language geography index page is initialized.
     */
    @Override
    protected void onInitialize() {
        super.onInitialize();
        add(new TitleLabel(getString("LangGeoIndexPage.header")));
    }

    /**
     * Returns the list of columns of the data table.
     *
     * @return A list of columns.
     */
    private List<IColumn<LangGeo, String>> getColumns() {
        List<IColumn<LangGeo, String>> columns = new ArrayList<>();

        columns.add(new PropertyColumn<>(new ResourceModel("LangGeo.languageName"), "languageName", "languageName"));
        columns.add(new PropertyColumn<>(new ResourceModel("LangGeo.area"), "area", "area"));
        columns.add(new PropertyColumn<>(new ResourceModel("LangGeo.point"), "point", "point"));
        columns.add(new PropertyColumn<>(new ResourceModel("LangGeo.originalCode"), "originalCode", "originalCode"));
        columns.add(new PropertyColumn<>(new ResourceModel("LangGeo.primaryCode"), "code1", "code1"));
        columns.add(new PropertyColumn<>(new ResourceModel("LangGeo.secondaryCode"), "code2", "code2"));
        columns.add(new LangGeoActionPanelColumn(Model.of("")));

        return columns;
    }

    /**
     * A button which runs a language geography edit form to create a new language geography object.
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
            setResponsePage(new LangGeoEditPage(LangGeoIndexPage.class));
        }
    }

    /**
     * A button which runs a language geography edit form to create new language geography object.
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
            setResponsePage(new LangGeoEditPage());
        }
    }
}
