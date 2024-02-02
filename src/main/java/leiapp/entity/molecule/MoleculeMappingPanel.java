package leiapp.entity.molecule;

import leiapp.entity.article.Article;
import leiapp.entity.article.ArticleService;
import leiapp.entity.atom.SelectedStatePropertyColumn;
import leiapp.entity.atom.*;
import leiapp.ui.table.ControlsContainer;
import leiapp.ui.table.PagingNavigator;
import leiapp.ui.table.column.CssPropertyColumn;
import org.apache.wicket.Component;
import org.apache.wicket.MarkupContainer;
import org.apache.wicket.ajax.AjaxRequestTarget;
import org.apache.wicket.ajax.markup.html.AjaxLink;
import org.apache.wicket.ajax.markup.html.form.AjaxCheckBox;
import org.apache.wicket.authorization.Action;
import org.apache.wicket.authroles.authorization.strategies.role.annotations.AuthorizeAction;
import org.apache.wicket.extensions.markup.html.repeater.data.table.IColumn;
import org.apache.wicket.extensions.markup.html.repeater.data.table.NavigatorLabel;
import org.apache.wicket.extensions.markup.html.repeater.data.table.PropertyColumn;
import org.apache.wicket.extensions.markup.html.repeater.util.SortParam;
import org.apache.wicket.markup.ComponentTag;
import org.apache.wicket.markup.html.WebMarkupContainer;
import org.apache.wicket.markup.html.basic.Label;
import org.apache.wicket.markup.html.form.Form;
import org.apache.wicket.markup.html.panel.Panel;
import org.apache.wicket.markup.repeater.Item;
import org.apache.wicket.markup.repeater.data.DataView;
import org.apache.wicket.markup.repeater.data.IDataProvider;
import org.apache.wicket.model.*;

import java.util.ArrayList;
import java.util.List;

/**
 * A panel used to map atoms to molecules.
 */
@AuthorizeAction(action = Action.RENDER, roles = {"SIGNED_IN"})
public class MoleculeMappingPanel extends Panel {
    /**
     * Model of parent article.
     */
    private final IModel<Article> model;

    /**
     * A data view for molecules.
     */
    private final MoleculeDataView moleculeDataView;

    /**
     * An edit panel for molecules.
     */
    private final MoleculeEditPanel moleculeEditPanel;

    /**
     * A data table for atoms of a molecule.
     */
    private final AtomDataTable atomDataTable;

    /**
     * Container of data table controls.
     */
    private final WebMarkupContainer atomContainer;

    /**
     * A container for a molecule data view.
     */
    private final WebMarkupContainer moleculeDataViewContainer;

    /**
     * Creates a molecule node mapping panel.
     *
     * @param id    ID of the panel
     * @param model model of an article
     */
    public MoleculeMappingPanel(String id, IModel<Article> model) {
        super(id);
        this.model = model;

        Molecule defaultMolecule = new ArticleService().getDefaultMolecule(model.getObject());
        List<SortParam<String>> moleculeSortParams = new ArrayList<>();
        moleculeSortParams.add(new SortParam<>("definition", true));
        MoleculeDataProviderForArticles moleculeDataProvider = new MoleculeDataProviderForArticles(model,
                moleculeSortParams);
        moleculeDataView = new MoleculeDataView(moleculeDataProvider);
        this.moleculeDataViewContainer = new WebMarkupContainer("moleculeDataViewContainer");
        Form<Molecule> moleculeForm = new Form<>("moleculeForm");
        moleculeEditPanel = new MoleculeEditPanel(moleculeDataViewContainer, null);

        List<SortParam<String>> atomSortParams = new ArrayList<>();
        atomSortParams.add(new SortParam<>("form", true));
        atomSortParams.add(new SortParam<>("langGeo.code", true));
        atomSortParams.add(new SortParam<>("dating.orderString", true));
        AtomDataProviderForMolecules atomDataProvider = new AtomDataProviderForMolecules(Model.of(defaultMolecule),
                atomSortParams);
        atomDataTable = new AtomDataTable(getColumns(), atomDataProvider);
        atomContainer = new ControlsContainer(atomDataTable);
        NavigatorLabel navigatorLabel = new NavigatorLabel("navigatorLabel", atomDataTable);
        PagingNavigator pagingNavigator = new PagingNavigator("pagingNavigator", atomDataTable, atomContainer);
        Form<Atom> atomForm = new Form<>("atomForm");

        add(moleculeEditPanel);
        moleculeDataViewContainer.add(new DefaultMoleculeRow(Model.of(defaultMolecule)));
        moleculeDataViewContainer.add(moleculeDataView);
        moleculeForm.add(moleculeDataViewContainer.setOutputMarkupId(true));
        add(moleculeForm);
        add(new CreateButton());
        add(new EditButton().setEnabled(false));
        add(new DeleteButton().setEnabled(false));

        atomContainer.add(navigatorLabel);
        atomContainer.add(pagingNavigator);
        atomContainer.setOutputMarkupId(true);
        atomForm.add(new AtomMoveDragHandle());
        atomForm.add(atomContainer);
        atomForm.add(atomDataTable.setOutputMarkupId(true));
        add(atomForm);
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
        columns.add(new PropertyColumn<>(new ResourceModel("Atom.grammCat"), "grammCat.abbreviation",
                "grammCat.abbreviation"));
        columns.add(new CssPropertyColumn<>(new ResourceModel("Atom.definition"), "molecule.shortDefinition",
                "molecule.shortDefinition", "shrinkable"));
        columns.add(new PropertyColumn<>(new ResourceModel("Bibliography.langGeoCode"), "langGeo.code",
                "langGeo.langGeoString"));
        columns.add(new PropertyColumn<>(new ResourceModel("Bibliography.dating"), "dating.orderString",
                "dating.datingString"));
        columns.add(new SelectedStatePropertyColumn());

        return columns;
    }

    /**
     * Called on select to change button states.
     *
     * @param componentClass a component class
     * @param target target that produces an Ajax response
     */
    private void onSelect(Class<? extends Component> componentClass, AjaxRequestTarget target) {
        DeleteButton deleteButton = (DeleteButton) get("deleteButton");
        EditButton editButton = (EditButton) get("editButton");

        if (componentClass.equals(DefaultMoleculeRow.class)) {
            deleteButton.setEnabled(false);
            editButton.setEnabled(false);
        } else if (componentClass.equals(MoleculeDataView.class)) {
            deleteButton.setEnabled(true);
            editButton.setEnabled(true);
        }

        target.add(deleteButton);
        target.add(editButton);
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

    /**
     * A single table row for the default molecule of an article.
     */
    public class DefaultMoleculeRow extends WebMarkupContainer {
        /**
         * Creates a table row.
         *
         * @param model default molecule model
         */
        public DefaultMoleculeRow(IModel<Molecule> model) {
            super("defaultMoleculeRow", model);

            model.getObject().setSelected(true);
            add(new AjaxCheckBox("selected", new PropertyModel<>(model, "selected")) {
                @Override
                protected void onUpdate(AjaxRequestTarget target) {
                    AtomDataProviderForMolecules dataProvider = (AtomDataProviderForMolecules) atomDataTable
                            .getDataProvider();

                    if (getModelObject()) {
                        dataProvider.setModel(model);
                        target.add(atomDataTable);
                        MoleculeMappingPanel.this.onSelect(DefaultMoleculeRow.class, target);
                    }
                }
            });
            add(new TableRowDropBehavior(moleculeDataViewContainer, atomDataTable, atomContainer));
        }

        /**
         * Called on component tag.
         *
         * @param tag a component tag
         */
        @Override
        protected void onComponentTag(ComponentTag tag) {
            super.onComponentTag(tag);
            tag.put("data-droppable", "true");
            tag.put("ondragover", "event.preventDefault()");
            tag.put("ondrop", "event.preventDefault();");
            tag.put("class", "table-info");
        }
    }

    /**
     * A data view listing molecules of an article.
     */
    public class MoleculeDataView extends DataView<Molecule> {
        /**
         * The selected model of the data view.
         */
        private IModel<Molecule> selectedModel;

        /**
         * Creates a data view.
         *
         * @param dataProvider a data provider
         */
        protected MoleculeDataView(IDataProvider<Molecule> dataProvider) {
            super("moleculeDataView", dataProvider);
        }

        /**
         * Returns the selected model of the data view.
         *
         * @return A model or null.
         */
        public IModel<Molecule> getSelectedModel() {
            return selectedModel;
        }

        /**
         * Sets the selected model of the data view.
         *
         * @param selectedModel the selected model
         * @param target target that produces an Ajax response
         */
        public void setSelectedModel(IModel<Molecule> selectedModel, AjaxRequestTarget target) {
            this.selectedModel = selectedModel;

            MoleculeMappingPanel.this.onSelect(MoleculeDataView.class, target);
        }

        /**
         * Creates a new item.
         *
         * @param id    ID of the item
         * @param index index of the item
         * @param model model of the item
         * @return An item.
         */
        @Override
        protected Item<Molecule> newItem(String id, int index, IModel<Molecule> model) {
            return new Item<>(id, index, model) {
                @Override
                protected void onComponentTag(ComponentTag tag) {
                    super.onComponentTag(tag);
                    tag.put("data-droppable", "true");
                    tag.put("ondragover", "event.preventDefault()");
                    tag.put("ondrop", "event.preventDefault();");
                }
            };
        }

        /**
         * Populates a row of the data view.
         *
         * @param item row item of the data view
         */
        @Override
        protected void populateItem(Item<Molecule> item) {
            item.add(new Label("shortDefinition", item.getModelObject().getShortDefinition()));
            item.add(new AjaxCheckBox("selected", new PropertyModel<>(item.getModel(), "selected")) {
                @Override
                protected void onUpdate(AjaxRequestTarget target) {
                    AtomDataProviderForMolecules dataProvider = (AtomDataProviderForMolecules) atomDataTable
                            .getDataProvider();

                    if (getModelObject().equals(Boolean.TRUE)) {
                        setSelectedModel(item.getModel(), target);

                        dataProvider.setModel(item.getModel());
                        target.add(atomDataTable);
                    } else if (item.getModel().equals(getSelectedModel())) {
                        selectedModel = null;
                    }
                }
            });

            item.add(new TableRowDropBehavior(moleculeDataViewContainer, atomDataTable, atomContainer));
        }
    }

    /**
     * A button which runs a molecule edit form to create a new molecule.
     */
    private class CreateButton extends AjaxLink<Void> {
        /**
         * Creates a button.
         */
        public CreateButton() {
            super("createButton");
        }

        /**
         * Called on button click.
         *
         * @param target target that produces an Ajax response
         */
        @Override
        public void onClick(AjaxRequestTarget target) {
            Molecule molecule = new Molecule();

            molecule.setArticle(model.getObject());
            molecule.setType(Molecule.Type.NORMAL);
            moleculeEditPanel.show(target, new CompoundPropertyModel<>(molecule));
        }
    }

    /**
     * A button which deletes a molecule.
     */
    private class DeleteButton extends AjaxLink<Void> {
        /**
         * Creates a button.
         */
        public DeleteButton() {
            super("deleteButton");
        }

        /**
         * Called on button click.
         *
         * @param target target that produces an Ajax response
         */
        @Override
        public void onClick(AjaxRequestTarget target) {
            MoleculeDataProviderForArticles moleculeDataProvider = (MoleculeDataProviderForArticles) moleculeDataView
                    .getDataProvider();
            AtomDataProviderForMolecules atomDataProvider = (AtomDataProviderForMolecules) atomDataTable
                    .getDataProvider();
            IModel<Molecule> selectedModel = moleculeDataView.getSelectedModel();
            Molecule defaultMolecule = new ArticleService().getDefaultMolecule(model.getObject());

            if (selectedModel != null) {
                IModel<Molecule> newSelectedModel = moleculeDataProvider.model(defaultMolecule);

                new MoleculeService().remove(selectedModel.getObject());
                moleculeDataView.setSelectedModel(newSelectedModel, target);
                atomDataProvider.setModel(newSelectedModel);
                target.add(atomDataTable);
                target.add(moleculeDataView.getParent());
            }
        }
    }

    /**
     * A button which runs a molecule edit form to edit a molecule.
     */
    private class EditButton extends AjaxLink<Void> {
        /**
         * Creates a button.
         */
        public EditButton() {
            super("editButton");
        }

        /**
         * Called on button click.
         *
         * @param target target that produces an Ajax response
         */
        @Override
        public void onClick(AjaxRequestTarget target) {
            moleculeEditPanel.show(target, new CompoundPropertyModel<>(moleculeDataView.getSelectedModel()));
        }
    }
}
