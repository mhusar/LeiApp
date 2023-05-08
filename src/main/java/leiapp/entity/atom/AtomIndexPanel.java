package leiapp.entity.atom;

import leiapp.entity.article.Article;
import leiapp.entity.bibliography.composite.BibliographySearchPanel;
import leiapp.entity.card.Card;
import leiapp.ui.table.ControlsContainer;
import leiapp.ui.table.FilterPropertyChoicePanel;
import leiapp.ui.table.PagingNavigator;
import leiapp.ui.table.PagingNavigatorFormPanel;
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
 * An index panel that lists atoms of an article in a data table.
 */
@AuthorizeAction(action = Action.RENDER, roles = {"SIGNED_IN"})
public class AtomIndexPanel extends Panel {
    /**
     * Model of an article.
     */
    private final IModel<Article> model;

    /**
     * Creates an atom index panel.
     *
     * @param id ID of the panel
     * @param model model of an article
     */
    public AtomIndexPanel(String id, IModel<Article> model) {
        super(id);
        this.model = model;
        List<SortParam<String>> sortParams = new ArrayList<>();
        sortParams.add(new SortParam<>("form", true));
        sortParams.add(new SortParam<>("bibliography.langGeoCode", true));
        sortParams.add(new SortParam<>("bibliography.dating", true));

        AtomDataProviderForArticles dataProvider = new AtomDataProviderForArticles(model, sortParams);
        MultiSortableDataTable<Atom> dataTable = new MultiSortableDataTable<>("atomDataTable", getColumns(),
                dataProvider);

        WebMarkupContainer container = new ControlsContainer(dataTable);
        NavigatorLabel navigatorLabel = new NavigatorLabel("navigatorLabel", dataTable);
        PagingNavigator pagingNavigator = new PagingNavigator("pagingNavigator", dataTable, container);
        PagingNavigatorFormPanel<Atom> navigatorFormPanel = new PagingNavigatorFormPanel<>(dataTable, container);
        AtomEditPanel atomEditPanel = new AtomEditPanel(dataTable, container);
        BibliographySearchPanel bibliographySearchPanel = new BibliographySearchPanel(atomEditPanel);

        add(new AtomDeleteConfirmPanel(dataTable, container));
        add(atomEditPanel);
        add(bibliographySearchPanel);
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
    private List<IColumn<Atom, String>> getColumns() {
        List<IColumn<Atom, String>> columns = new ArrayList<>();

        columns.add(new PropertyColumn<>(new ResourceModel("Card.etymon"), "card.etymon.name", "card.etymon.name"));
        columns.add(new PropertyColumn<>(new ResourceModel("Atom.form"), "form", "form"));
        columns.add(new PropertyColumn<>(new ResourceModel("Atom.grammCat"), "grammCat.abbreviation",
                "grammCat.abbreviation"));
        columns.add(new CssPropertyColumn<>(new ResourceModel("Atom.definition"), "definition", "definition",
                "shrinkable"));
        columns.add(new PropertyColumn<>(new ResourceModel("Atom.siglum"), "bibliography.leiSiglum", "bibliography.leiSiglum"));
        columns.add(new PropertyColumn<>(new ResourceModel("Bibliography.langGeoCode"), "bibliography.langGeoCode",
                "bibliography.langGeoCode"));
        columns.add(new PropertyColumn<>(new ResourceModel("Bibliography.dating"), "bibliography.dating", "bibliography.dating"));
        columns.add(new AtomActionPanelColumn(Model.of("")));

        return columns;
    }

    /**
     * A button which runs an atom edit form to create a new atom.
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
            Atom atom = new Atom();
            Card card = new Card();

            atom.setArticle(AtomIndexPanel.this.model.getObject());
            atom.setCard(card);

            CompoundPropertyModel<Atom> model = new CompoundPropertyModel<>(atom);
            AtomEditPanel atomEditPanel = (AtomEditPanel) AtomIndexPanel.this.get("atomEditPanel");

            atomEditPanel.show(target, model);
        }
    }
}
