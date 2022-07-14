package leiapp.entity.molecule;

import leiapp.entity.article.Article;
import leiapp.entity.article.ArticleService;
import leiapp.entity.atom.Atom;
import leiapp.entity.atom.AtomDataProviderForMolecules;
import leiapp.entity.atom.AtomDataTable;
import leiapp.entity.atom.AtomDragColumn;
import leiapp.entity.atom.SelectedStatePropertyColumn;
import leiapp.ui.table.ControlsContainer;
import leiapp.ui.table.PagingNavigator;
import leiapp.ui.table.column.CssPropertyColumn;
import org.apache.wicket.MarkupContainer;
import org.apache.wicket.authorization.Action;
import org.apache.wicket.authroles.authorization.strategies.role.annotations.AuthorizeAction;
import org.apache.wicket.extensions.markup.html.repeater.data.table.IColumn;
import org.apache.wicket.extensions.markup.html.repeater.data.table.NavigatorLabel;
import org.apache.wicket.extensions.markup.html.repeater.data.table.PropertyColumn;
import org.apache.wicket.extensions.markup.html.repeater.util.SortParam;
import org.apache.wicket.markup.html.WebMarkupContainer;
import org.apache.wicket.markup.html.form.Form;
import org.apache.wicket.markup.html.panel.Panel;
import org.apache.wicket.model.IModel;
import org.apache.wicket.model.Model;
import org.apache.wicket.model.ResourceModel;

import java.util.ArrayList;
import java.util.List;

/**
 * A panel used to map atoms to molecules.
 */
@AuthorizeAction(action = Action.RENDER, roles = {"SIGNED_IN"})
public class MoleculeMappingPanel extends Panel {
    /**
     * Model of an article.
     */
    private final IModel<Article> model;

    /**
     * A data table for atoms of a molecule.
     */
    private final AtomDataTable atomDataTable;

    /**
     * Container of data table controls.
     */
    private final WebMarkupContainer container;

    /**
     * Creates a molecule node mapping panel.
     *
     * @param id    ID of the panel
     * @param model model of an article
     */
    public MoleculeMappingPanel(String id, IModel<Article> model) {
        super(id);
        this.model = model;
        List<SortParam<String>> sortParams = new ArrayList<>();
        sortParams.add(new SortParam<>("form", true));
        sortParams.add(new SortParam<>("langGeo.code", true));
        sortParams.add(new SortParam<>("dating", true));

        Molecule defaultMolecule = new ArticleService().getDefaultMolecule(model.getObject());
        AtomDataProviderForMolecules dataProvider = new AtomDataProviderForMolecules(Model.of(defaultMolecule),
                sortParams);
        atomDataTable = new AtomDataTable(getColumns(), dataProvider);
        container = new ControlsContainer(atomDataTable);
        NavigatorLabel navigatorLabel = new NavigatorLabel("navigatorLabel", atomDataTable);
        PagingNavigator pagingNavigator = new PagingNavigator("pagingNavigator", atomDataTable, container);
        Form<Molecule> form = new Form<>("form");

        container.add(navigatorLabel);
        container.add(pagingNavigator);
        container.setOutputMarkupId(true);
        form.add(new AtomMoveDragHandle());
        form.add(container);
        form.add(atomDataTable.setOutputMarkupId(true));
        add(form);
    }

    /**
     * Returns the list of columns of the data table.
     *
     * @return A list of columns.
     */
    private List<IColumn<Atom, String>> getColumns() {
        List<IColumn<Atom, String>> columns = new ArrayList<>();

        columns.add(new AtomDragColumn());
        columns.add(new PropertyColumn<>(new ResourceModel("Atom.form"), "form", "form"));
        columns.add(new PropertyColumn<>(new ResourceModel("Atom.grammCat"), "grammCatString", "grammCatString"));
        columns.add(new CssPropertyColumn<>(new ResourceModel("Atom.definition"), "definition", "definition",
                "shrinkable"));
        columns.add(new PropertyColumn<>(new ResourceModel("Atom.langGeoCode"), "langGeo.code", "langGeo.code"));
        columns.add(new PropertyColumn<>(new ResourceModel("Atom.dating"), "dating", "dating"));
        columns.add(new SelectedStatePropertyColumn());

        return columns;
    }

    /**
     * A drag handle which moves atoms to molecules.
     */
    private static class AtomMoveDragHandle extends MarkupContainer {
        /**
         * Creates a drag handle.
         */
        public AtomMoveDragHandle() {
            super("atomMoveDragHandle");
        }
    }
}
