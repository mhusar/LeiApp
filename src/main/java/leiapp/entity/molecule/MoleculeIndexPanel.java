package leiapp.entity.molecule;

import leiapp.entity.article.Article;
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
 * An index panel that lists molecules of an article in a data table.
 */
@AuthorizeAction(action = Action.RENDER, roles = {"SIGNED_IN"})
public class MoleculeIndexPanel extends Panel {
    /**
     * Model of an article.
     */
    private final IModel<Article> model;

    /**
     * Creates a molecule index panel.
     *
     * @param id ID of the panel
     * @param model model of an article
     */
    public MoleculeIndexPanel(String id, IModel<Article> model) {
        super(id);
        this.model = model;
        List<SortParam<String>> sortParams = new ArrayList<>();
        sortParams.add(new SortParam<>("baseAtom.form", true));
        sortParams.add(new SortParam<>("baseAtom.langGeo.code", true));
        sortParams.add(new SortParam<>("baseAtom.bibliography.dating.orderString", true));
        sortParams.add(new SortParam<>("definition", true));

        MoleculeDataProviderForArticles dataProvider = new MoleculeDataProviderForArticles(model, sortParams);
        MultiSortableDataTable<Molecule> dataTable = new MultiSortableDataTable<>("moleculeDataTable", getColumns(),
                dataProvider);

        WebMarkupContainer container = new ControlsContainer(dataTable);
        NavigatorLabel navigatorLabel = new NavigatorLabel("navigatorLabel", dataTable);
        PagingNavigator pagingNavigator = new PagingNavigator("pagingNavigator", dataTable, container);
        PagingNavigatorFormPanel<Molecule> navigatorFormPanel = new PagingNavigatorFormPanel<>(dataTable, container);

        add(new MoleculeDeleteConfirmPanel(dataTable, container));
        add(new MoleculeEditPanel(dataTable, container));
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
    private List<IColumn<Molecule, String>> getColumns() {
        List<IColumn<Molecule, String>> columns = new ArrayList<>();

        columns.add(new CssPropertyColumn<>(new ResourceModel("Atom.form"), "baseAtom.form", "baseAtom.form",
                "shrinkable"));
        columns.add(new PropertyColumn<>(new ResourceModel("Atom.grammCat"), "baseAtom.grammCat.abbreviation",
                "baseAtom.grammCat.abbreviation"));
        columns.add(new CssPropertyColumn<>(new ResourceModel("Molecule.definition"), "definition", "definition",
                "shrinkable"));
        columns.add(new PropertyColumn<>(new ResourceModel("Bibliography.langGeoCode"), "baseAtom.langGeo.code",
                "baseAtom.langGeo.code"));
        columns.add(new PropertyColumn<>(new ResourceModel("Bibliography.dating"), "baseAtom.bibliography.dating.orderString",
                "baseAtom.bibliography.dating.datingString"));
        columns.add(new MoleculeActionPanelColumn(Model.of("")));

        return columns;
    }

    /**
     * A button which runs a molecule edit form to create a new molecule.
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
            Molecule molecule = new Molecule();
            molecule.setArticle(MoleculeIndexPanel.this.model.getObject());

            CompoundPropertyModel<Molecule> model = new CompoundPropertyModel<>(molecule);
            MoleculeEditPanel moleculeEditPanel = (MoleculeEditPanel) MoleculeIndexPanel.this.get("moleculeEditPanel");

            moleculeEditPanel.show(target, model);
        }
    }
}
