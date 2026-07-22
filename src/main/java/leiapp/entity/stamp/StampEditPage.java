package leiapp.entity.stamp;

import leiapp.entity.bibliography.supplement.Supplement;
import leiapp.entity.bibliography.supplement.SupplementService;
import leiapp.ui.label.TitleLabel;
import leiapp.ui.page.BasePage;
import leiapp.ui.table.*;
import org.apache.wicket.ajax.AjaxRequestTarget;
import org.apache.wicket.ajax.markup.html.AjaxLink;
import org.apache.wicket.authorization.Action;
import org.apache.wicket.authroles.authorization.strategies.role.annotations.AuthorizeAction;
import org.apache.wicket.extensions.markup.html.repeater.data.table.IColumn;
import org.apache.wicket.extensions.markup.html.repeater.data.table.NavigatorLabel;
import org.apache.wicket.extensions.markup.html.repeater.data.table.PropertyColumn;
import org.apache.wicket.extensions.markup.html.repeater.util.SortParam;
import org.apache.wicket.markup.html.WebMarkupContainer;
import org.apache.wicket.markup.html.basic.Label;
import org.apache.wicket.model.*;

import java.util.ArrayList;
import java.util.List;

/**
 * An edit page for stamps.
 */
@AuthorizeAction(action = Action.RENDER, roles = {"SIGNED_IN"})
public class StampEditPage extends BasePage {
    /**
     * Model of parent supplement object.
     */
    private final IModel<Supplement> model;

    /**
     * Creates a stamp edit page.
     */
    private StampEditPage() {
        model = null;
    }

    /**
     * Creates a stamp edit page.
     *
     * @param model model of parent supplement object
     */
    public StampEditPage(IModel<Supplement> model) {
        this.model = model;
        StampDataProvider dataProvider = new StampDataProvider(model, new SortParam<>("text", true));
        GenericDataTable<Stamp> dataTable = new GenericDataTable<>("stampDataTable", getColumns(), dataProvider);

        WebMarkupContainer container = new ControlsContainer(dataTable);
        NavigatorLabel navigatorLabel = new NavigatorLabel("navigatorLabel", dataTable);
        PagingNavigator pagingNavigator = new PagingNavigator("pagingNavigator", dataTable, container);
        PagingNavigatorFormPanel<Stamp> navigatorFormPanel = new PagingNavigatorFormPanel<>(dataTable, container);
        String siglum = String.format("<b>%s</b>", model.getObject().getSiglum());

        add(new Label("header", new StringResourceModel("StampEditPage.header", this, model)
                .setParameters(siglum)).setEscapeModelStrings(false));
        add(new StampDeleteConfirmPanel(dataTable, container));
        add(new StampEditPanel(dataTable, container));
        add(new FilterPropertyChoicePanel<>(dataTable, container));
        add(new NewButton());
        container.add(navigatorFormPanel);
        container.add(navigatorLabel);
        container.add(pagingNavigator);
        add(container.setOutputMarkupId(true));
        add(dataTable);
    }

    /**
     * Returns the list of columns of the data table.
     *
     * @return A list of columns.
     */
    private List<IColumn<Stamp, String>> getColumns() {
        List<IColumn<Stamp, String>> columns = new ArrayList<>();

        columns.add(new PropertyColumn<>(new ResourceModel("Stamp.text"), "text", "text"));
        columns.add(new StampActionPanelColumn(Model.of(""), model));

        return columns;
    }

    /**
     * Called when a stamp edit page is initialized.
     */
    @Override
    protected void onInitialize() {
        super.onInitialize();
        add(new TitleLabel(getString("StampEditPage.header")));
    }

    /**
     * A button which runs a stamp edit form to create a new stamp.
     */
    private class NewButton extends AjaxLink<Void> {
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
            Supplement supplement = StampEditPage.this.model.getObject();
            Stamp stamp = new Stamp();

            Supplement initializedSupplement = new SupplementService().initialize(supplement.getId());
            initializedSupplement.getStamps().add(stamp);

            CompoundPropertyModel<Stamp> model = new CompoundPropertyModel<>(stamp) {
                @Override
                public IModel<?> getChainedModel() {
                    return StampEditPage.this.model;
                }
            };
            StampEditPanel stampEditPanel = (StampEditPanel) getPage().get("stampEditPanel");
            stampEditPanel.show(target, model);
        }
    }
}
