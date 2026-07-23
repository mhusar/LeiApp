package leiapp.entity.bibliography;

import leiapp.entity.dating.Dating;
import leiapp.entity.dating.SingleDating;
import leiapp.entity.geography.LangGeo;
import leiapp.ui.panel.ModalMessagePanel;
import leiapp.ui.panel.OffCanvasPanel;
import org.apache.wicket.MarkupContainer;
import org.apache.wicket.ajax.AjaxRequestTarget;
import org.apache.wicket.ajax.markup.html.AjaxLink;
import org.apache.wicket.authorization.Action;
import org.apache.wicket.authroles.authorization.strategies.role.annotations.AuthorizeAction;
import org.apache.wicket.markup.html.WebMarkupContainer;
import org.apache.wicket.markup.html.basic.Label;
import org.apache.wicket.markup.html.list.ListItem;
import org.apache.wicket.markup.html.list.ListView;
import org.apache.wicket.markup.repeater.Item;
import org.apache.wicket.markup.repeater.data.DataView;
import org.apache.wicket.markup.repeater.data.IDataProvider;
import org.apache.wicket.model.CompoundPropertyModel;
import org.apache.wicket.model.IModel;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/**
 * A panel displaying dating mappings of a bibliography datum.
 */
@AuthorizeAction(action = Action.RENDER, roles = {"ADMIN"})
public class DatingMappingIndexPanel extends OffCanvasPanel<BibliographyDatum> {
    /**
     * A model of the bibliography entity.
     */
    private IModel<Bibliography> bibliographyModel;

    /**
     * Creates a panel.
     */
    public DatingMappingIndexPanel() {
        super("datingMappingIndexPanel", Dimension.W_25, Orientation.END, Size.NONE);

        MarkupContainer container = new WebMarkupContainer("container");
        DataView<DatingMapping> dataView = new DatingMappingDataView();

        getBody().add(new DatingMappingAddButton());
        getBody().add(container.setOutputMarkupId(true));
        container.add(dataView);
    }

    public void setBibliographyModel(IModel<Bibliography> bibliographyModel) {
        this.bibliographyModel = bibliographyModel;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void show(AjaxRequestTarget target, CompoundPropertyModel<BibliographyDatum> model) {
        super.show(target, model);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public String getTitleString() {
        return getString("DatingMappingIndexPanel.editTitle");
    }

    /**
     * {@inheritDoc}
     */
    @Override
    protected void updateContent() {
    }

    /**
     * A data provider for dating mappings.
     */
    private class DatingMappingDataProvider implements IDataProvider<DatingMapping> {
        /**
         * Returns an iterator for a subset of total data.
         *
         * @param first first row of data
         * @param count minimum number of rows retrieved
         * @return Iterator capable of iterating over row data.
         */
        @Override
        public Iterator<? extends DatingMapping> iterator(long first, long count) {
            BibliographyDatum bibliographyDatum = (BibliographyDatum) DatingMappingIndexPanel.this
                    .getDefaultModelObject();

            if (bibliographyDatum == null) {
                throw new IllegalStateException();
            } else {
                List<DatingMapping> datingMappings = new BibliographyDatumService().getDatingMappings(bibliographyDatum);
                return datingMappings.subList((int) first, (int) (first + count)).iterator();
            }
        }

        /**
         * Returns the total number of items in the collection represented by the DataProvider.
         *
         * @return Total number of items.
         */
        @Override
        public long size() {
            BibliographyDatum bibliographyDatum = (BibliographyDatum) DatingMappingIndexPanel.this
                    .getDefaultModelObject();

            if (bibliographyDatum == null) {
                return 0L;
            } else {
                return new BibliographyDatumService().getDatingMappings(bibliographyDatum).size();
            }
        }

        /**
         * Wraps objects retrieved from an iterator as models.
         *
         * @param datingMapping object that needs to be wrapped
         * @return The model representation of an object.
         */
        @Override
        public IModel<DatingMapping> model(DatingMapping datingMapping) {
            return () -> datingMapping;
        }
    }

    /**
     * Creates a link which opens a DatingMappingEditPanel.
     */
    private class DatingMappingAddButton extends AjaxLink<DatingMapping> {
        /**
         * Creates a link.
         */
        public DatingMappingAddButton() {
            super("datingMappingAddButton");
        }

        /**
         * Called on click.
         *
         * @param target target that produces an Ajax response
         */
        @Override
        public void onClick(AjaxRequestTarget target) {
            DatingMappingEditPanel datingMappingEditPanel = (DatingMappingEditPanel) DatingMappingIndexPanel.this
                    .getPage().get("datingMappingEditPanel");
            DatingMapping datingMapping = new DatingMapping();
            datingMapping.setLangGeos(new ArrayList<>());
            Dating dating = new Dating();

            dating.setIsUncertain(false);
            dating.setStart1(new SingleDating());
            dating.setStart2(new SingleDating());
            dating.setEnd1(new SingleDating());
            dating.setEnd2(new SingleDating());
            datingMapping.setDating(dating);
            datingMappingEditPanel.show(target, new CompoundPropertyModel<>(datingMapping));
        }
    }

    /**
     * A data view for dating mappings.
     */
    private class DatingMappingDataView extends DataView<DatingMapping> {
        /**
         * Creates a data view.
         */
        protected DatingMappingDataView() {
            super("datingMappingDataView", new DatingMappingDataProvider());
        }

        /**
         * Populates data view items.
         *
         * @param item a data view item
         */
        @Override
        protected void populateItem(Item<DatingMapping> item) {
            DatingMapping datingMapping = item.getModelObject();
            Dating dating = datingMapping.getDating();
            List<LangGeo> langGeos = datingMapping.getLangGeos();
            MarkupContainer datingCell = new WebMarkupContainer("datingCell");
            MarkupContainer langGeoCell = new WebMarkupContainer("langGeoCell");
            Label datingLabel = new Label("datingLabel", (dating != null) ? dating.getDatingString() : "∅");
            DatingMappingEditButton datingMappingEditButton = new DatingMappingEditButton(item.getModel());
            DatingMappingRemoveButton datingMappingRemoveButton = new DatingMappingRemoveButton(item.getModel());

            item.add(datingCell);
            item.add(langGeoCell);
            item.add(datingMappingEditButton);
            item.add(datingMappingRemoveButton);
            datingCell.add(datingLabel);
            langGeoCell.add(new LangGeoListView(langGeos));
        }
    }

    /**
     * Creates a link which opens a DatingMappingEditPanel.
     */
    private class DatingMappingEditButton extends AjaxLink<DatingMapping> {
        /**
         * Creates a link.
         *
         * @param model a dating mapping model
         */
        public DatingMappingEditButton(IModel<DatingMapping> model) {
            super("datingMappingEditButton", model);
        }

        /**
         * Called on click.
         *
         * @param target target that produces an Ajax response
         */
        @Override
        public void onClick(AjaxRequestTarget target) {
            DatingMappingEditPanel datingMappingEditPanel = (DatingMappingEditPanel) DatingMappingIndexPanel.this
                    .getPage().get("datingMappingEditPanel");

            datingMappingEditPanel.setBibliographyModel(bibliographyModel);
            datingMappingEditPanel.show(target, new CompoundPropertyModel<>(getModel()));
        }
    }

    /**
     * Creates a link which removes a dating mapping.
     */
    private static class DatingMappingRemoveButton extends AjaxLink<DatingMapping> {
        /**
         * Creates a link.
         *
         * @param model a dating mapping model
         */
        public DatingMappingRemoveButton(IModel<DatingMapping> model) {
            super("datingMappingRemoveButton", model);
        }

        /**
         * Called on click.
         *
         * @param target target that produces an Ajax response
         */
        @Override
        public void onClick(AjaxRequestTarget target) {
            ModalMessagePanel datingMappingDeleteConfirmPanel = (ModalMessagePanel) getPage()
                    .get("datingMappingDeleteConfirmPanel");

            datingMappingDeleteConfirmPanel.show(target, getDefaultModel());
        }
    }

    /**
     * A list view displaying language geography objects of a dating mapping.
     */
    private static class LangGeoListView extends ListView<LangGeo> {
        /**
         * Creates a list view.
         *
         * @param langGeos a list of language geography objects
         */
        public LangGeoListView(List<LangGeo> langGeos) {
            super("langGeoListView", langGeos);
        }

        /**
         * Populates a list item.
         *
         * @param listItem a list item
         */
        @Override
        protected void populateItem(ListItem listItem) {
            LangGeo langGeo = (LangGeo) listItem.getModelObject();
            Label langGeoLabel = new Label("langGeoLabel", langGeo.getLangGeoString());

            listItem.add(langGeoLabel);
        }
    }
}