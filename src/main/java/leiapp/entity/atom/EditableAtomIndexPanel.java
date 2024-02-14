package leiapp.entity.atom;

import leiapp.entity.article.Article;
import leiapp.entity.bibliography.BibliographyDatum;
import leiapp.entity.bibliography.BibliographyDatumPropertyColumn;
import leiapp.entity.bibliography.BibliographyDatumService;
import leiapp.entity.bibliography.composite.BibliographySearchPanel;
import leiapp.entity.bibliography.composite.BibliographySearchPanel2;
import leiapp.entity.dating.Dating;
import leiapp.entity.dating.DatingEditPanel;
import leiapp.entity.dating.DatingEditPropertyColumn;
import leiapp.entity.geography.LangGeo;
import leiapp.entity.grammcat.GrammCat;
import leiapp.entity.grammcat.GrammCatService;
import leiapp.ui.table.*;
import leiapp.ui.table.column.DropDownChoicePropertyColumn;
import leiapp.ui.table.multisort.MultiSortableDataTable;
import org.apache.wicket.ajax.AjaxRequestTarget;
import org.apache.wicket.ajax.markup.html.AjaxLink;
import org.apache.wicket.authorization.Action;
import org.apache.wicket.authroles.authorization.strategies.role.annotations.AuthorizeAction;
import org.apache.wicket.extensions.markup.html.repeater.data.table.IColumn;
import org.apache.wicket.extensions.markup.html.repeater.data.table.NavigatorLabel;
import org.apache.wicket.extensions.markup.html.repeater.util.SortParam;
import org.apache.wicket.markup.ComponentTag;
import org.apache.wicket.markup.html.WebMarkupContainer;
import org.apache.wicket.markup.html.form.IChoiceRenderer;
import org.apache.wicket.markup.html.panel.Panel;
import org.apache.wicket.model.CompoundPropertyModel;
import org.apache.wicket.model.IModel;
import org.apache.wicket.model.Model;
import org.apache.wicket.model.ResourceModel;

import java.util.*;

/**
 * An index panel that lists atoms of an article in a data table.
 */
@AuthorizeAction(action = Action.RENDER, roles = {"SIGNED_IN"})
public class EditableAtomIndexPanel extends Panel {
    /**
     * Model of an article.
     */
    private final IModel<Article> model;

    /**
     * An atom service for data access.
     */
    private static AtomService atomService;

    /**
     * A data table.
     */
    private static MultiSortableDataTable<Atom> dataTable;

    /**
     * A data provider for atoms of articles.
     */
    protected static AtomDataProviderForArticles dataProvider;

    /**
     * Creates an atom index panel.
     *
     * @param id    ID of the panel
     * @param model model of an article
     */
    public EditableAtomIndexPanel(String id, IModel<Article> model) {
        super(id);
        this.model = model;
        List<SortParam<String>> sortParams = new ArrayList<>();
        sortParams.add(new SortParam<>("form", true));
        sortParams.add(new SortParam<>("langGeo.code", true));
        sortParams.add(new SortParam<>("dating.orderString", true));

        dataProvider = new AtomDataProviderForArticles(model, sortParams);
        dataTable = new MultiSortableDataTable<>("atomDataTable", getColumns(), dataProvider);
        atomService = new AtomService();

        WebMarkupContainer container = new ControlsContainer(dataTable);
        PropertyVisibilityChoicePanel<Atom> propertyVisibilityChoicePanel = new PropertyVisibilityChoicePanel<>(
                dataTable, container);
        NavigatorLabel navigatorLabel = new NavigatorLabel("navigatorLabel", dataTable);
        PagingNavigator pagingNavigator = new PagingNavigator("pagingNavigator", dataTable, container);
        PagingNavigatorFormPanel<Atom> navigatorFormPanel = new PagingNavigatorFormPanel<>(dataTable, container);
        AtomEditPanel atomEditPanel = new AtomEditPanel(dataTable, container);
        DatingEditPanel datingEditPanel = new DatingEditPanel(dataTable, container);
        BibliographySearchPanel bibliographySearchPanel = new BibliographySearchPanel(atomEditPanel);
        BibliographySearchPanel2 bibliographySearchPanel2 = new BibliographySearchPanel2(dataTable, container);

        add(new AtomDeleteConfirmPanel(dataTable, container));
        add(atomEditPanel);
        add(datingEditPanel);
        add(bibliographySearchPanel);
        add(bibliographySearchPanel2);
        add(new FilterPropertyChoicePanel<>(dataTable, container));
        add(new NewButton());
        container.add(navigatorFormPanel);
        container.add(navigatorLabel);
        container.add(pagingNavigator);
        add(propertyVisibilityChoicePanel);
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

        columns.add(new TextFieldPropertyColumn(new ResourceModel("Atom.form"), "form", "form"));
        columns.add(new GrammCatPropertyColumn(new ResourceModel("Atom.grammCat"), "grammCat.abbreviation",
                "grammCat"));
        columns.add(new TextFieldPropertyColumn(new ResourceModel("Atom.definition"),
                "molecule.shortDefinition", "molecule.shortDefinition"));
        columns.add(new BibliographyDatumPropertyColumn(new ResourceModel("Atom.siglum"),
                "bibliographyDatum.bibliography.siglum", "bibliographyDatum"));
        columns.add(new LangGeoPropertyColumn(new ResourceModel("Bibliography.langGeoCode"), "langGeo.code",
                "langGeo"));
        columns.add(new DatingPropertyColumn(new ResourceModel("Atom.dating"), "dating.orderString",
                "dating"));
        columns.add(new DatingEditPropertyColumn(new ResourceModel("Atom.dating2"),
                "alternativeDating.orderString", "alternativeDating.datingString"));
        columns.add(new AtomActionPanelColumn(Model.of("")));

        return columns;
    }

    /**
     * A checkbox property column for atoms.
     */
    private static class CheckBoxPropertyColumn extends leiapp.ui.table.column.CheckBoxPropertyColumn<Atom> {
        /**
         * Creates a CheckBoxPropertyColumn.
         *
         * @param displayModel       display model
         * @param sortProperty       sort property
         * @param propertyExpression property expression
         */
        public CheckBoxPropertyColumn(IModel<String> displayModel, String sortProperty, String propertyExpression) {
            super(displayModel, sortProperty, propertyExpression);
        }

        /**
         * Called on update
         *
         * @param target   request target
         * @param rowModel row model
         */
        @Override
        protected void onUpdate(AjaxRequestTarget target, IModel<Atom> rowModel) {
            atomService.merge(rowModel.getObject());
            target.add(dataTable);
        }
    }

    /**
     * A drop-down choice property column for dating objects.
     */
    private static class DatingPropertyColumn extends DropDownChoicePropertyColumn<Atom, Dating> {
        /**
         * Creates a DropDownChoicePropertyColumn.
         *
         * @param displayModel       display model
         * @param sortProperty       sort property
         * @param propertyExpression property expression
         */
        public DatingPropertyColumn(IModel<String> displayModel, String sortProperty, String propertyExpression) {
            super(displayModel, sortProperty, propertyExpression);
        }

        /**
         * Returns a list of choices.
         *
         * @return List of choices.
         */
        protected List<Dating> getChoices() {
            BibliographyDatum bibliographyDatum = getRowModel().getObject().getBibliographyDatum();
            return new BibliographyDatumService().getDatings(bibliographyDatum);
        }

        /**
         * Returns a renderer for choices.
         *
         * @return A renderer.
         */
        protected IChoiceRenderer<Dating> getRenderer() {
            return Dating::getDatingString;
        }

        /**
         * Called on update.
         *
         * @param target   request target
         * @param rowModel row model
         */
        @Override
        protected void onUpdate(AjaxRequestTarget target, IModel<Atom> rowModel) {
            atomService.merge(rowModel.getObject());
            target.add(dataTable);
        }
    }

    /**
     * A drop-down choice property column for grammatical categories.
     */
    private static class GrammCatPropertyColumn extends DropDownChoicePropertyColumn<Atom, GrammCat> {
        /**
         * Creates a DropDownChoicePropertyColumn.
         *
         * @param displayModel       display model
         * @param sortProperty       sort property
         * @param propertyExpression property expression
         */
        public GrammCatPropertyColumn(IModel<String> displayModel, String sortProperty, String propertyExpression) {
            super(displayModel, sortProperty, propertyExpression);
        }

        /**
         * Returns a list of choices.
         *
         * @return List of choices.
         */
        protected List<GrammCat> getChoices() {
            return new GrammCatService().getAll();
        }

        /**
         * Returns a renderer for choices.
         *
         * @return A renderer.
         */
        protected IChoiceRenderer<GrammCat> getRenderer() {
            return GrammCat::getAbbreviation;
        }

        /**
         * Called on update.
         *
         * @param target   request target
         * @param rowModel row model
         */
        @Override
        protected void onUpdate(AjaxRequestTarget target, IModel<Atom> rowModel) {
            atomService.merge(rowModel.getObject());
            target.add(dataTable);
        }
    }

    /**
     * A drop-down choice property column for language geography objects.
     */
    private static class LangGeoPropertyColumn extends DropDownChoicePropertyColumn<Atom, LangGeo> {
        /**
         * Creates a DropDownChoicePropertyColumn.
         *
         * @param displayModel       display model
         * @param sortProperty       sort property
         * @param propertyExpression property expression
         */
        public LangGeoPropertyColumn(IModel<String> displayModel, String sortProperty, String propertyExpression) {
            super(displayModel, sortProperty, propertyExpression);
        }

        /**
         * Returns a list of choices.
         *
         * @return List of choices.
         */
        protected List<LangGeo> getChoices() {
            BibliographyDatum bibliographyDatum = getRowModel().getObject().getBibliographyDatum();
            return new BibliographyDatumService().getLangGeos(bibliographyDatum);
        }

        /**
         * Returns a renderer for choices.
         *
         * @return A renderer.
         */
        protected IChoiceRenderer<LangGeo> getRenderer() {
            return LangGeo::getLangGeoString;
        }

        /**
         * Called on update.
         *
         * @param target   request target
         * @param rowModel row model
         */
        @Override
        protected void onUpdate(AjaxRequestTarget target, IModel<Atom> rowModel) {
            atomService.merge(rowModel.getObject());
            target.add(dataTable);
        }
    }

    /**
     * A property column with a text field for atoms.
     */
    private static class TextFieldPropertyColumn extends leiapp.ui.table.column.TextFieldPropertyColumn<Atom> {
        /**
         * Creates a TextFieldPropertyColumn.
         *
         * @param displayModel       display model
         * @param sortProperty       sort property
         * @param propertyExpression property expression
         */
        public TextFieldPropertyColumn(IModel<String> displayModel, String sortProperty, String propertyExpression) {
            super(displayModel, sortProperty, propertyExpression);
        }

        /**
         * Called on update.
         *
         * @param target   request target
         * @param rowModel row model
         */
        @Override
        protected void onUpdate(AjaxRequestTarget target, IModel<Atom> rowModel) {
            atomService.merge(rowModel.getObject());
            target.add(dataTable);
        }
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

            atom.setArticle(EditableAtomIndexPanel.this.model.getObject());

            CompoundPropertyModel<Atom> model = new CompoundPropertyModel<>(atom);
            AtomEditPanel atomEditPanel = (AtomEditPanel) EditableAtomIndexPanel.this.get("atomEditPanel");

            atomEditPanel.show(target, model);
        }
    }
}
