package leiapp.entity.moleculeplaceholder;

import leiapp.entity.article.ArticlePlaceholder;
import leiapp.ui.table.*;
import leiapp.ui.table.column.CssPropertyColumn;
import leiapp.ui.table.multisort.MultiSortableDataTable;
import org.apache.wicket.ajax.AjaxRequestTarget;
import org.apache.wicket.ajax.markup.html.AjaxLink;
import org.apache.wicket.authorization.Action;
import org.apache.wicket.authroles.authorization.strategies.role.annotations.AuthorizeAction;
import org.apache.wicket.extensions.markup.html.repeater.data.table.IColumn;
import org.apache.wicket.extensions.markup.html.repeater.data.table.NavigatorLabel;
import org.apache.wicket.extensions.markup.html.repeater.data.table.PropertyColumn;
import org.apache.wicket.extensions.markup.html.repeater.util.SortParam;
import org.apache.wicket.markup.ComponentTag;
import org.apache.wicket.markup.html.WebMarkupContainer;
import org.apache.wicket.markup.html.panel.Panel;
import org.apache.wicket.model.CompoundPropertyModel;
import org.apache.wicket.model.IModel;
import org.apache.wicket.model.Model;
import org.apache.wicket.model.ResourceModel;

import java.util.ArrayList;
import java.util.List;

/**
 * An index panel that lists molecule placeholders of an article in a data table.
 */
@AuthorizeAction(action = Action.RENDER, roles = {"SIGNED_IN"})
public class MoleculePlaceholderIndexPanel extends Panel {
    /**
     * Model of an article.
     */
    private final IModel<ArticlePlaceholder> model;

    /**
     * Creates a molecule placeholder index panel.
     *
     * @param id ID of the panel
     * @param model model of an article
     */
    public MoleculePlaceholderIndexPanel(String id, IModel<ArticlePlaceholder> model) {
        super(id);
        this.model = model;
        List<SortParam<String>> sortParams = new ArrayList<>();
        sortParams.add(new SortParam<>("identifier", true));
        MoleculePlaceholderDataProviderForArticles dataProvider = new MoleculePlaceholderDataProviderForArticles(model,
                sortParams);
        MultiSortableDataTable<MoleculePlaceholder> dataTable = new MultiSortableDataTable<>(
                "moleculePlaceholderDataTable", getColumns(), dataProvider);

        WebMarkupContainer container = new ControlsContainer(dataTable);
        NavigatorLabel navigatorLabel = new NavigatorLabel("navigatorLabel", dataTable);
        PagingNavigator pagingNavigator = new PagingNavigator("pagingNavigator", dataTable, container);
        PagingNavigatorFormPanel<MoleculePlaceholder> navigatorFormPanel = new PagingNavigatorFormPanel<>(dataTable,
                container);

        add(new MoleculePlaceholderDeleteConfirmPanel(dataTable, container));
        add(new MoleculePlaceholderEditPanel(dataTable, container));
        add(new FilterPropertyChoicePanel<>(dataTable, container));
        add(new NewButton());
        container.add(navigatorFormPanel);
        container.add(navigatorLabel);
        container.add(pagingNavigator);
        add(container.setOutputMarkupId(true));
        add(dataTable.setOutputMarkupId(true));
    }

    /**
     * Called on component tag.
     *
     * @param tag component tag.
     */
    @Override
    protected void onComponentTag(ComponentTag tag) {
        super.onComponentTag(tag);
        tag.put("class", "overflow-x-clip overflow-y-auto fill-available");
    }

    /**
     * Returns the list of columns of the data table.
     *
     * @return A list of columns.
     */
    private List<IColumn<MoleculePlaceholder, String>> getColumns() {
        List<IColumn<MoleculePlaceholder, String>> columns = new ArrayList<>();

        columns.add(new CssPropertyColumn<>(new ResourceModel("Molecule.identifier"), "identifier",
                "identifier", "shrinkable"));
        columns.add(new PropertyColumn<>(new ResourceModel("Molecule.grammCat"), "grammCat",
                "grammCat"));
        columns.add(new CssPropertyColumn<>(new ResourceModel("Molecule.definition"), "definition",
                "definition", "shrinkable"));
        columns.add(new PropertyColumn<>(new ResourceModel("Molecule.code"), "code",
                "code"));
        columns.add(new PropertyColumn<>(new ResourceModel("Molecule.dating"), "dating",
                "dating"));
        columns.add(new MoleculePlaceholderActionPanelColumn(Model.of("")));

        return columns;
    }

    /**
     * A button which runs a molecule placeholder edit form to create a new molecule placeholder.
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
            MoleculePlaceholder moleculePlaceholder = new MoleculePlaceholder();
            moleculePlaceholder.setArticle(MoleculePlaceholderIndexPanel.this.model.getObject());

            CompoundPropertyModel<MoleculePlaceholder> model = new CompoundPropertyModel<>(moleculePlaceholder);
            MoleculePlaceholderEditPanel moleculePlaceholderEditPanel = (MoleculePlaceholderEditPanel)
                    MoleculePlaceholderIndexPanel.this.get("moleculePlaceholderEditPanel");
            moleculePlaceholderEditPanel.show(target, model);
        }
    }
}
