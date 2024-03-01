package leiapp.entity.sense;

import leiapp.entity.article.Article;
import leiapp.entity.article.ArticleService;
import leiapp.entity.atom.*;
import leiapp.ui.table.ControlsContainer;
import leiapp.ui.table.PagingNavigator;
import leiapp.ui.table.column.CssPropertyColumn;
import leiapp.ui.table.column.SelectedStatePropertyColumn;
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
 * A panel used to map atoms to senses.
 */
@AuthorizeAction(action = Action.RENDER, roles = {"SIGNED_IN"})
public class SenseMappingPanel extends Panel {
    /**
     * Model of parent article.
     */
    private final IModel<Article> model;

    /**
     * A data view for senses.
     */
    private final SenseDataView senseDataView;

    /**
     * An edit panel for senses.
     */
    private final SenseEditPanel senseEditPanel;

    /**
     * A data table for atoms of a sense.
     */
    private final AtomDataTable atomDataTable;

    /**
     * Container of data table controls.
     */
    private final WebMarkupContainer atomContainer;

    /**
     * A container for a sense data view.
     */
    private final WebMarkupContainer senseDataViewContainer;

    /**
     * Creates a sense node mapping panel.
     *
     * @param id    ID of the panel
     * @param model model of an article
     */
    public SenseMappingPanel(String id, IModel<Article> model) {
        super(id);
        this.model = model;

        Sense defaultSense = new ArticleService().getDefaultSense(model.getObject());
        List<SortParam<String>> senseSortParams = new ArrayList<>();
        senseSortParams.add(new SortParam<>("definition", true));
        SenseDataProviderForArticles senseDataProvider = new SenseDataProviderForArticles(model, senseSortParams);
        senseDataView = new SenseDataView(senseDataProvider);
        senseDataViewContainer = new WebMarkupContainer("senseDataViewContainer");
        Form<Sense> senseForm = new Form<>("senseForm");
        senseEditPanel = new SenseEditPanel(senseDataViewContainer, null);

        List<SortParam<String>> atomSortParams = new ArrayList<>();
        atomSortParams.add(new SortParam<>("form", true));
        atomSortParams.add(new SortParam<>("langGeo.code", true));
        atomSortParams.add(new SortParam<>("dating.orderString", true));
        AtomDataProviderForSenses atomDataProvider = new AtomDataProviderForSenses(Model.of(defaultSense),
                atomSortParams);
        atomDataTable = new AtomDataTable(getColumns(), atomDataProvider);
        atomContainer = new ControlsContainer(atomDataTable);
        NavigatorLabel navigatorLabel = new NavigatorLabel("navigatorLabel", atomDataTable);
        PagingNavigator pagingNavigator = new PagingNavigator("pagingNavigator", atomDataTable, atomContainer);
        Form<Atom> atomForm = new Form<>("atomForm");

        add(senseEditPanel);
        senseDataViewContainer.add(new DefaultSenseRow(Model.of(defaultSense)));
        senseDataViewContainer.add(senseDataView);
        senseForm.add(senseDataViewContainer.setOutputMarkupId(true));
        add(senseForm);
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
        columns.add(new CssPropertyColumn<>(new ResourceModel("Atom.definition"), "sense.shortDefinition",
                "sense.shortDefinition", "shrinkable"));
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

        if (componentClass.equals(DefaultSenseRow.class)) {
            deleteButton.setEnabled(false);
            editButton.setEnabled(false);
        } else if (componentClass.equals(SenseDataView.class)) {
            deleteButton.setEnabled(true);
            editButton.setEnabled(true);
        }

        target.add(deleteButton);
        target.add(editButton);
    }

    /**
     * A drag handle which moves atoms to senses.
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
     * A single table row for the default sense of an article.
     */
    public class DefaultSenseRow extends WebMarkupContainer {
        /**
         * Creates a table row.
         *
         * @param model default sense model
         */
        public DefaultSenseRow(IModel<Sense> model) {
            super("defaultSenseRow", model);

            model.getObject().setSelected(true);
            add(new AjaxCheckBox("selected", new PropertyModel<>(model, "selected")) {
                @Override
                protected void onUpdate(AjaxRequestTarget target) {
                    AtomDataProviderForSenses dataProvider = (AtomDataProviderForSenses) atomDataTable
                            .getDataProvider();

                    if (getModelObject()) {
                        dataProvider.setModel(model);
                        target.add(atomDataTable);
                        SenseMappingPanel.this.onSelect(SenseMappingPanel.DefaultSenseRow.class, target);
                    }
                }
            });
            add(new TableRowDropBehavior(senseDataViewContainer, atomDataTable, atomContainer));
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
     * A data view listing senses of an article.
     */
    public class SenseDataView extends DataView<Sense> {
        /**
         * The selected model of the data view.
         */
        private IModel<Sense> selectedModel;

        /**
         * Creates a data view.
         *
         * @param dataProvider a data provider
         */
        protected SenseDataView(IDataProvider<Sense> dataProvider) {
            super("senseDataView", dataProvider);
        }

        /**
         * Returns the selected model of the data view.
         *
         * @return A model or null.
         */
        public IModel<Sense> getSelectedModel() {
            return selectedModel;
        }

        /**
         * Sets the selected model of the data view.
         *
         * @param selectedModel the selected model
         * @param target target that produces an Ajax response
         */
        public void setSelectedModel(IModel<Sense> selectedModel, AjaxRequestTarget target) {
            this.selectedModel = selectedModel;

            SenseMappingPanel.this.onSelect(SenseDataView.class, target);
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
        protected Item<Sense> newItem(String id, int index, IModel<Sense> model) {
            return new Item<>(id, index, model) {
                @Override
                protected void onComponentTag(ComponentTag tag) {
                    super.onComponentTag(tag);
                    tag.put("data-droppable", "true");
                    tag.put("ondragover", "event.preventDefault()");
                    tag.put("ondrop", "event.preventDefault();");
                    tag.put("title", model.getObject().getDefinition());
                }
            };
        }

        /**
         * Populates a row of the data view.
         *
         * @param item row item of the data view
         */
        @Override
        protected void populateItem(Item<Sense> item) {
            item.add(new Label("shortDefinition", item.getModelObject().getShortDefinition()));
            item.add(new AjaxCheckBox("selected", new PropertyModel<>(item.getModel(), "selected")) {
                @Override
                protected void onUpdate(AjaxRequestTarget target) {
                    AtomDataProviderForSenses dataProvider = (AtomDataProviderForSenses) atomDataTable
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

            item.add(new TableRowDropBehavior(senseDataViewContainer, atomDataTable, atomContainer));
        }
    }

    /**
     * A button which runs a sense edit form to create a new sense.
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
            Sense sense = new Sense();

            sense.setArticle(model.getObject());
            sense.setType(Sense.Type.NORMAL);
            senseEditPanel.show(target, new CompoundPropertyModel<>(sense));
        }
    }

    /**
     * A button which deletes a sense.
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
            SenseDataProviderForArticles senseDataProvider = (SenseDataProviderForArticles) senseDataView
                    .getDataProvider();
            AtomDataProviderForSenses atomDataProvider = (AtomDataProviderForSenses) atomDataTable
                    .getDataProvider();
            IModel<Sense> selectedModel = senseDataView.getSelectedModel();
            Sense defaultSense = new ArticleService().getDefaultSense(model.getObject());

            if (selectedModel != null) {
                IModel<Sense> newSelectedModel = senseDataProvider.model(defaultSense);

                new SenseService().remove(selectedModel.getObject());
                senseDataView.setSelectedModel(newSelectedModel, target);
                atomDataProvider.setModel(newSelectedModel);
                target.add(atomDataTable);
                target.add(senseDataView.getParent());
            }
        }
    }

    /**
     * A button which runs a sense edit form to edit a sense.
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
            senseEditPanel.show(target, new CompoundPropertyModel<>(senseDataView.getSelectedModel()));
        }
    }
}
