package leiapp.entity.molecule.classifier;

import leiapp.auth.WebSession;
import leiapp.data.SortableDataProvider;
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
import org.apache.wicket.model.CompoundPropertyModel;
import org.apache.wicket.model.Model;
import org.apache.wicket.model.ResourceModel;

import java.util.ArrayList;
import java.util.List;

/**
 * An index page that lists all available molecule classifiers in a data table.
 */
@AuthorizeAction(action = Action.RENDER, roles = {"SIGNED_IN"})
public class MoleculeClassifierIndexPage extends BasePage {
    /**
     * Creates a molecule classifier index page.
     */
    public MoleculeClassifierIndexPage() {
        SortableDataProvider<MoleculeClassifier> dataProvider = new SortableDataProvider<>(MoleculeClassifier.class,
                new SortParam<>("identifier", true));
        GenericDataTable<MoleculeClassifier> dataTable = new GenericDataTable<>("moleculeClassifierDataTable",
                getColumns(), dataProvider);

        WebMarkupContainer container = new ControlsContainer(dataTable);
        NavigatorLabel navigatorLabel = new NavigatorLabel("navigatorLabel", dataTable);
        PagingNavigator pagingNavigator = new PagingNavigator("pagingNavigator", dataTable, container);
        PagingNavigatorFormPanel<MoleculeClassifier> navigatorFormPanel = new PagingNavigatorFormPanel<>(dataTable, container);

        add(new MoleculeClassifierDeleteConfirmPanel(dataTable, container));
        add(new MoleculeClassifierEditPanel(dataTable, container));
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
    private List<IColumn<MoleculeClassifier, String>> getColumns() {
        List<IColumn<MoleculeClassifier, String>> columns = new ArrayList<>();

        columns.add(new PropertyColumn<>(new ResourceModel("MoleculeClassifier.identifier"), "identifier",
                "identifier"));
        columns.add(new PropertyColumn<>(new ResourceModel("MoleculeClassifier.shortDescription"), "shortDescription",
                "shortDescription"));
        columns.add(new PropertyColumn<>(new ResourceModel("MoleculeClassifier.description"), "description",
                "description"));
        columns.add(new MoleculeClassifierActionPanelColumn(Model.of("")));

        return columns;
    }

    /**
     * Called when a molecule classifier index page is initialized.
     */
    @Override
    protected void onInitialize() {
        super.onInitialize();
        add(new TitleLabel(getString("MoleculeClassifierIndexPage.header")));
        add(new Label("header", getString("MoleculeClassifierIndexPage.header")));
    }

    /**
     * A button which runs a molecule classifier edit form to create a new molecule classifier.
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
         */
        @Override
        public void onClick(AjaxRequestTarget target) {
            MoleculeClassifier moleculeClassifier = new MoleculeClassifier();

            CompoundPropertyModel<MoleculeClassifier> model = new CompoundPropertyModel<>(moleculeClassifier);
            MoleculeClassifierEditPanel moleculeClassifierEditPanel = (MoleculeClassifierEditPanel) getPage()
                    .get("moleculeClassifierEditPanel");
            moleculeClassifierEditPanel.show(target, model);
        }

        /**
         * Returns whether this component and any children are visible.
         *
         * @return A boolean value.
         */
        @Override
        public boolean isVisible() {
            return WebSession.get().getRoles().hasRole("ADMIN");
        }
    }
}
