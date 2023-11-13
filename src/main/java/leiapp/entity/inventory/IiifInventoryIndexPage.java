package leiapp.entity.inventory;

import leiapp.data.SortableDataProvider;
import leiapp.ui.label.TitleLabel;
import leiapp.ui.page.BasePage;
import leiapp.ui.panel.FeedbackPanel;
import leiapp.ui.table.*;
import org.apache.wicket.ajax.AjaxRequestTarget;
import org.apache.wicket.authroles.authorization.strategies.role.annotations.AuthorizeInstantiation;
import org.apache.wicket.extensions.ajax.markup.html.IndicatingAjaxButton;
import org.apache.wicket.extensions.markup.html.repeater.data.table.IColumn;
import org.apache.wicket.extensions.markup.html.repeater.data.table.NavigatorLabel;
import org.apache.wicket.extensions.markup.html.repeater.data.table.PropertyColumn;
import org.apache.wicket.extensions.markup.html.repeater.util.SortParam;
import org.apache.wicket.markup.html.WebMarkupContainer;
import org.apache.wicket.markup.html.form.Form;
import org.apache.wicket.model.Model;
import org.apache.wicket.model.ResourceModel;

import java.util.ArrayList;
import java.util.List;

/**
 * An index page that lists all available inventories in a data table.
 */
@AuthorizeInstantiation({"SIGNED_IN"})
public class IiifInventoryIndexPage extends BasePage {
    /**
     * Creates an inventory index page.
     */
    public IiifInventoryIndexPage() {
        SortableDataProvider<IiifInventory> dataProvider = new SortableDataProvider<>(IiifInventory.class,
                new SortParam<>("name", true));
        GenericDataTable<IiifInventory> dataTable = new GenericDataTable<>("iiifInventoryDataTable", getColumns(),
                dataProvider);
        WebMarkupContainer container = new ControlsContainer(dataTable);
        NavigatorLabel navigatorLabel = new NavigatorLabel("navigatorLabel", dataTable);
        PagingNavigator pagingNavigator = new PagingNavigator("pagingNavigator", dataTable, container);
        PagingNavigatorFormPanel<IiifInventory> navigatorFormPanel = new PagingNavigatorFormPanel<>(dataTable,
                container);
        Form<Void> synchronizationForm = new Form<>("synchronizationForm");

        synchronizationForm.add(new SynchronizationButton(synchronizationForm));
        add(synchronizationForm);
        add(new FilterPropertyChoicePanel<>(dataTable, container));
        add(new FeedbackPanel());
        container.add(navigatorFormPanel);
        container.add(navigatorLabel);
        container.add(pagingNavigator);
        add(container.setOutputMarkupId(true));
        add(dataTable);
    }

    /**
     * Called when an inventory index page is initialized.
     */
    @Override
    protected void onInitialize() {
        super.onInitialize();
        add(new TitleLabel(getString("IiifInventoryIndexPage.header")));
    }

    /**
     * Returns the list of columns of the data table.
     *
     * @return A list of columns.
     */
    private List<IColumn<IiifInventory, String>> getColumns() {
        List<IColumn<IiifInventory, String>> columns = new ArrayList<>();

        columns.add(new PropertyColumn<>(new ResourceModel("IiifInventory.sector"), "sector.abbreviation",
                "sector.abbreviation"));
        columns.add(new PropertyColumn<>(new ResourceModel("IiifInventory.langGeo"), "langGeo.langGeoString",
                "langGeo.langGeoString"));
        columns.add(new IiifInventoryNamePropertyColumn());
        columns.add(new PropertyColumn<>(new ResourceModel("IiifInventory.numberOfImages"), "numberOfImages",
                "numberOfImages"));
        columns.add(new IiifInventoryPathPropertyColumn());
        columns.add(new IiifInventoryActionPanelColumn(Model.of("")));

        return columns;
    }

    /**
     * Synchronizes unsynced inventories automatically.
     */
    private static class SynchronizationButton extends IndicatingAjaxButton {
        /**
         * Creates a synchronization button.
         *
         * @param form a form
         */
        public SynchronizationButton(Form<?> form) {
            super("synchronizationButton", form);
        }

        /**
         * Submits a form.
         *
         * @param target target that produces an Ajax response
         */
        @Override
        protected void onSubmit(AjaxRequestTarget target) {
            super.onSubmit(target);
            new IiifInventoryService().synchronizeInventories();
        }
    }
}
