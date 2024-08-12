package leiapp.entity.sector;

import leiapp.entity.geography.LangGeo;
import leiapp.ui.table.column.SelectedStatePropertyColumn;
import leiapp.ui.table.ControlsContainer;
import leiapp.ui.table.PagingNavigator;
import leiapp.ui.tree.ISelectableTreeProvider;
import leiapp.ui.tree.SelectableTreeContent;
import org.apache.wicket.MarkupContainer;
import org.apache.wicket.ajax.AjaxRequestTarget;
import org.apache.wicket.ajax.markup.html.AjaxLink;
import org.apache.wicket.authorization.Action;
import org.apache.wicket.authroles.authorization.strategies.role.annotations.AuthorizeAction;
import org.apache.wicket.extensions.markup.html.repeater.data.table.IColumn;
import org.apache.wicket.extensions.markup.html.repeater.data.table.NavigatorLabel;
import org.apache.wicket.extensions.markup.html.repeater.data.table.PropertyColumn;
import org.apache.wicket.extensions.markup.html.repeater.tree.ITreeProvider;
import org.apache.wicket.extensions.markup.html.repeater.util.SortParam;
import org.apache.wicket.markup.html.WebMarkupContainer;
import org.apache.wicket.markup.html.form.Form;
import org.apache.wicket.markup.html.panel.Panel;
import org.apache.wicket.model.CompoundPropertyModel;
import org.apache.wicket.model.IModel;
import org.apache.wicket.model.ResourceModel;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/**
 * A panel used to map language geography entities to sectors.
 */
@AuthorizeAction(action = Action.RENDER, roles = {"SIGNED_IN"})
public class SectorMappingPanel extends Panel {
    /**
     * An edit panel for sectors.
     */
    private final SectorEditPanel editPanel;

    /**
     * A selectable nested tree for sectors.
     */
    private final SectorTree tree;

    /**
     * Manages the selected sector of a tree.
     */
    private final SelectableTreeContent<Sector> contentContent;

    /**
     * A data table for language geography entities of a sector.
     */
    private final LangGeoDataTable langGeoDataTable;

    /**
     * Container of data table controls.
     */
    private final WebMarkupContainer container;

    /**
     * Creates a sector mapping panel.
     */
    public SectorMappingPanel() {
        super("sectorMappingPanel");
        List<SortParam<String>> sortParams = new ArrayList<>();
        sortParams.add(new SortParam<>("code1", true));
        sortParams.add(new SortParam<>("code2", true));

        ISelectableTreeProvider<Sector> treeProvider = new SectorTreeProvider();
        IModel<Sector> defaultSectorModel = treeProvider.getDefaultSelected();
        LangGeoDataProviderForSectors dataProvider = new LangGeoDataProviderForSectors(defaultSectorModel, sortParams);
        langGeoDataTable = new LangGeoDataTable(getColumns(), dataProvider);
        container = new ControlsContainer(langGeoDataTable);
        contentContent = getContent(treeProvider, dataProvider);
        NavigatorLabel navigatorLabel = new NavigatorLabel("navigatorLabel", langGeoDataTable);
        PagingNavigator pagingNavigator = new PagingNavigator("pagingNavigator", langGeoDataTable, container);
        tree = new SectorTree("tree", contentContent, treeProvider);
        editPanel = new SectorEditPanel(tree, contentContent);
        AjaxLink<Void> createButton = new CreateButton();
        AjaxLink<Void> deleteButton = new DeleteButton();
        AjaxLink<Void> editButton = new EditButton();
        Form<LangGeo> form = new Form<>("form");

        add(new ExpandAllLink());
        add(new CollapseAllLink());
        add(tree.setOutputMarkupId(true));
        add(editPanel);
        add(createButton.setOutputMarkupId(true));
        add(deleteButton.setOutputMarkupId(true));
        add(editButton.setOutputMarkupId(true));
        container.add(navigatorLabel);
        container.add(pagingNavigator);
        container.setOutputMarkupId(true);
        form.add(new LangGeoMoveDragHandle());
        form.add(container);
        form.add(langGeoDataTable.setOutputMarkupId(true));
        add(form);
    }

    /**
     * Called when the panel is initialized.
     *
     * @throws IllegalStateException throws an exception if root sector or default sector don’t exist
     */
    @Override
    protected void onInitialize() throws IllegalStateException {
        super.onInitialize();

        ISelectableTreeProvider<Sector> treeProvider = (ISelectableTreeProvider<Sector>) tree.getProvider();
        Iterator<? extends Sector> rootSectorIterator = treeProvider.getRoots();

        if (rootSectorIterator.hasNext()) {
            Sector rootNode = treeProvider.getRoots().next();

            setButtonState(treeProvider.getDefaultSelected());
            tree.expand(rootNode);
        } else {
            throw new IllegalStateException();
        }
    }

    /**
     * Returns the list of columns of the data table.
     *
     * @return A list of columns.
     */
    // TODO: Show a combined code.
    private List<IColumn<LangGeo, String>> getColumns() {
        List<IColumn<LangGeo, String>> columns = new ArrayList<>();

        columns.add(new LangGeoDragColumn());
        columns.add(new PropertyColumn<>(new ResourceModel("LangGeo.languageName"), "languageName", "languageName"));
        columns.add(new PropertyColumn<>(new ResourceModel("LangGeo.area"), "area", "area"));
        columns.add(new PropertyColumn<>(new ResourceModel("LangGeo.point"), "point", "point"));
        columns.add(new PropertyColumn<>(new ResourceModel("LangGeo.primaryCode"), "code1", "code1"));
        columns.add(new PropertyColumn<>(new ResourceModel("LangGeo.secondaryCode"), "code2", "code2"));
        columns.add(new SelectedStatePropertyColumn<>());

        return columns;
    }

    /**
     * Creates a manager for tree content.
     *
     * @param treeProvider a tree provider
     * @param dataProvider a data provider
     * @return A tree content manager.
     */
    private SectorTreeContent getContent(ISelectableTreeProvider<Sector> treeProvider,
                                         LangGeoDataProviderForSectors dataProvider) {
        return new SectorTreeContent(treeProvider, langGeoDataTable, container) {
            @Override
            public void onSelect(IModel<Sector> selectedSectorModel, AjaxRequestTarget target) {
                super.onSelect(selectedSectorModel, target);
                SectorMappingPanel.this.onSelect(selectedSectorModel, target);

                dataProvider.setModel(selectedSectorModel);
                target.add(langGeoDataTable);
                target.add(container);
            }
        };
    }

    /**
     * Changes the state of buttons depending on the selected node.
     *
     * @param selectedSectorModel model of the selected sector
     * @param target              target that produces an Ajax response
     */
    private void onSelect(IModel<Sector> selectedSectorModel, AjaxRequestTarget target) {
        CreateButton createButton = (CreateButton) get("createButton");
        DeleteButton deleteButton = (DeleteButton) get("deleteButton");
        EditButton editButton = (EditButton) get("editButton");

        setButtonState(selectedSectorModel);
        target.add(createButton);
        target.add(deleteButton);
        target.add(editButton);
    }

    /**
     * Changes the state of buttons depending on the selected sector.
     *
     * @param selectedSectorModel model of the selected sector
     */
    private void setButtonState(IModel<Sector> selectedSectorModel) {
        Sector selectedSector = selectedSectorModel.getObject();
        CreateButton createButton = (CreateButton) get("createButton");
        DeleteButton deleteButton = (DeleteButton) get("deleteButton");
        EditButton editButton = (EditButton) get("editButton");

        if (selectedSector.getType().equals(Sector.Type.DEFAULT)) {
            createButton.setEnabled(false);
            deleteButton.setEnabled(false);
            editButton.setEnabled(false);
        } else if (selectedSector.getType().equals(Sector.Type.ROOT)) {
            createButton.setEnabled(true);
            deleteButton.setEnabled(false);
            editButton.setEnabled(false);
        } else {
            createButton.setEnabled(true);
            deleteButton.setEnabled(true);
            editButton.setEnabled(true);
        }

        if (tree.getProvider().hasChildren(selectedSector)) {
            deleteButton.setEnabled(false);
        }
    }

    /**
     * A button which runs a sector edit form to create a new sector.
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
            Sector sector = new Sector();

            sector.setType(Sector.Type.NORMAL);
            editPanel.show(target, new CompoundPropertyModel<>(sector));
        }
    }

    /**
     * A button which deletes a sector.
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
            IModel<Sector> selectedSectorModel = contentContent.getSelected();
            Sector selectedSector = selectedSectorModel.getObject();

            boolean hasChildren = tree.getProvider().hasChildren(selectedSector);

            if (!hasChildren) {
                contentContent.resetSelected(target);
                new SectorService().remove(selectedSector);
                target.add(tree);
            }
        }
    }

    /**
     * A button which runs a sector edit form to edit a sector.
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
            editPanel.show(target, new CompoundPropertyModel<>(contentContent.getSelected()));
        }
    }

    /**
     * A link which collapses all nodes of the nested tree.
     */
    private class CollapseAllLink extends AjaxLink<Void> {
        /**
         * Creates a link.
         */
        public CollapseAllLink() {
            super("collapseAllLink");
        }

        /**
         * Called on link click.
         *
         * @param target target that produces an Ajax response
         */
        @Override
        public void onClick(AjaxRequestTarget target) {
            ITreeProvider<Sector> treeProvider = tree.getProvider();
            Iterator<? extends Sector> rootIterator = treeProvider.getRoots();

            while (rootIterator.hasNext()) {
                Sector rootSector = rootIterator.next();

                tree.collapse(rootSector);
                collapseChildren(rootSector);
            }
        }

        /**
         * Collapses children of a sector recursively.
         *
         * @param sector a sector
         */
        private void collapseChildren(Sector sector) {
            ITreeProvider<Sector> treeProvider = tree.getProvider();

            if (treeProvider.hasChildren(sector)) {
                Iterator<? extends Sector> childIterator = treeProvider.getChildren(sector);

                while (childIterator.hasNext()) {
                    Sector child = childIterator.next();
                    tree.collapse(child);
                    collapseChildren(child);
                }
            }
        }
    }

    /**
     * A link which expands all sectors of the nested tree.
     */
    private class ExpandAllLink extends AjaxLink<Void> {
        /**
         * Creates a link.
         */
        public ExpandAllLink() {
            super("expandAllLink");
        }

        /**
         * Called on link click.
         *
         * @param target target that produces an Ajax response
         */
        @Override
        public void onClick(AjaxRequestTarget target) {
            ITreeProvider<Sector> treeProvider = tree.getProvider();
            Iterator<? extends Sector> rootIterator = treeProvider.getRoots();

            while (rootIterator.hasNext()) {
                Sector rootNode = rootIterator.next();

                tree.expand(rootNode);
                expandChildren(rootNode);
            }
        }

        /**
         * Expand children of a sector recursively.
         *
         * @param sector a sector
         */
        private void expandChildren(Sector sector) {
            ITreeProvider<Sector> treeProvider = tree.getProvider();

            if (treeProvider.hasChildren(sector)) {
                Iterator<? extends Sector> childIterator = treeProvider.getChildren(sector);

                while (childIterator.hasNext()) {
                    Sector child = childIterator.next();
                    tree.expand(child);
                    expandChildren(child);
                }
            }
        }
    }

    /**
     * A drag handle which moves molecules to sectors.
     */
    private static class LangGeoMoveDragHandle extends MarkupContainer {
        /**
         * Creates a drag handle.
         */
        public LangGeoMoveDragHandle() {
            super("langGeoMoveDragHandle");
        }
    }
}
