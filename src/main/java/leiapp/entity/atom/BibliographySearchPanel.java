package leiapp.entity.atom;

import leiapp.data.MultiSortableDataProvider;
import leiapp.entity.bibliography.Bibliography;
import leiapp.entity.bibliography.BibliographyDatum;
import leiapp.entity.bibliography.CompositeBibliography;
import leiapp.entity.dating.Dating;
import leiapp.entity.geography.LangGeo;
import leiapp.ui.panel.ModalFormPanel;
import org.apache.wicket.Component;
import org.apache.wicket.ajax.AjaxRequestTarget;
import org.apache.wicket.ajax.form.AjaxFormComponentUpdatingBehavior;
import org.apache.wicket.ajax.markup.html.AjaxLink;
import org.apache.wicket.authorization.Action;
import org.apache.wicket.authroles.authorization.strategies.role.annotations.AuthorizeAction;
import org.apache.wicket.extensions.markup.html.repeater.util.SortParam;
import org.apache.wicket.markup.html.WebMarkupContainer;
import org.apache.wicket.markup.html.basic.Label;
import org.apache.wicket.markup.html.form.Form;
import org.apache.wicket.markup.html.form.TextField;
import org.apache.wicket.markup.repeater.Item;
import org.apache.wicket.markup.repeater.data.DataView;
import org.apache.wicket.markup.repeater.data.IDataProvider;
import org.apache.wicket.model.IModel;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/**
 * A panel containing a modal window dialog to search bibliography data entries. This is called from another modal form panel.
 */
@AuthorizeAction(action = Action.RENDER, roles = {"SIGNED_IN"})
public class BibliographySearchPanel extends ModalFormPanel<BibliographySearchPanel.BibliographyFilter> {
    /**
     * Another modal form panel.
     */
    private final AtomEditPanel atomEditPanel;

    /**
     * A data provider.
     */
    private final CompositeBibliographyDataProvider dataProvider;

    /**
     * Creates a modal window with a form.
     */
    public BibliographySearchPanel(AtomEditPanel atomEditPanel) {
        super("bibliographySearchPanel", DialogType.CANCEL);

        this.atomEditPanel = atomEditPanel;
        TextField<String> sourceSiglumTextField = new TextField<>("sourceSiglum");
        TextField<String> startPageTextField = new TextField<>("startPage");
        TextField<String> endPageTextField = new TextField<>("endPage");
        TextField<String> siglumTextField = new TextField<>("siglum");
        TextField<String> datingTextField = new TextField<>("dating");
        TextField<String> langGeoAreaTextField = new TextField<>("langGeoArea");
        TextField<String> langGeoPointTextField = new TextField<>("langGeoPoint");
        List<SortParam<String>> sortParams = new ArrayList<>();

        sortParams.add(new SortParam<>("bibliographyDatum.sourceSiglum", true));
        sortParams.add(new SortParam<>("bibliographyDatum.startPage", true));
        sortParams.add(new SortParam<>("bibliographyDatum.endPage", true));
        sortParams.add(new SortParam<>("bibliography.siglum", true));
        sortParams.add(new SortParam<>("dating.datingString", true));
        sortParams.add(new SortParam<>("langGeo.area", true));
        sortParams.add(new SortParam<>("langGeo.subarea", true));
        sortParams.add(new SortParam<>("langGeo.point", true));

        dataProvider = new CompositeBibliographyDataProvider(sortParams);
        BibliographyDataView dataView = new BibliographyDataView(dataProvider);
        WebMarkupContainer container = new WebMarkupContainer("container");

        getForm().add(sourceSiglumTextField.add(new FilterUpdatingBehavior(dataView)));
        getForm().add(startPageTextField.add(new FilterUpdatingBehavior(dataView)));
        getForm().add(endPageTextField.add(new FilterUpdatingBehavior(dataView)));
        getForm().add(siglumTextField.add(new FilterUpdatingBehavior(dataView)));
        getForm().add(datingTextField.add(new FilterUpdatingBehavior(dataView)));
        getForm().add(langGeoAreaTextField.add(new FilterUpdatingBehavior(dataView)));
        getForm().add(langGeoPointTextField.add(new FilterUpdatingBehavior(dataView)));
        container.add(dataView);
        getForm().add(container.setOutputMarkupId(true));
    }

    /**
     * Called when a modal window panel is configured.
     */
    @Override
    protected void onConfigure() {
        super.onConfigure();
        Map<String, Object> filter = dataProvider.getFilter();

        filter.clear();
        dataProvider.setFilter(filter);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    protected String getTitleString() {
        return getString("BibliographySearchPanel.title");
    }

    /**
     * {@inheritDoc}
     */
    @Override
    protected String getConfirmationString() {
        return "";
    }

    /**
     * {@inheritDoc}
     */
    @Override
    protected void onCancel(AjaxRequestTarget target) {
        hide(target);
        atomEditPanel.show(target);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    protected void onConfirm(AjaxRequestTarget target, Form<?> form) {
    }

    /**
     * Called when a model is selected.
     *
     * @param target target that produces an Ajax response
     * @param model the selected model
     */
    @SuppressWarnings("unchecked")
    protected void onSelect(AjaxRequestTarget target, IModel<CompositeBibliography> model) {
        IModel<Atom> atomModel = (IModel<Atom>) atomEditPanel.getForm().getDefaultModel();
        Component bibliographyTextField = atomEditPanel.getForm().get("bibliographyDatum");

        atomModel.getObject().setBibliographyDatum(model.getObject().getBibliographyDatum());
        // TODO: set dating of atom
        atomModel.getObject().setLangGeo(model.getObject().getLangGeo());
        hide(target);
        target.add(bibliographyTextField);
        atomEditPanel.show(target);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    protected void onError(AjaxRequestTarget target, Form<?> form) {
    }

    /**
     * A filter class for bibliography object.
     */
    @SuppressWarnings("unused")
    static class BibliographyFilter implements Serializable {
        String sourceSiglum;
        String startPage;
        String endPage;
        String siglum;
        String dating;
        String langGeoArea;
        String langGeoPoint;

        static String toCompositeBibliographyProperty(String property) {
            switch (property) {
                case "sourceSiglum":
                    return "bibliographyDatum.sourceSiglum";
                case "startPage":
                    return "bibliographyDatum.startPage";
                case "endPage":
                    return "bibliographyDatum.endPage";
                case "leiSiglum":
                    return "bibliography.siglum";
                case "dating":
                    return "dating.datingString";
                case "langGeoArea":
                    return "langGeo.area";
                case "langGeoPoint":
                    return "langGeo.point";
            }

            throw new IllegalArgumentException();
        }
    }

    /**
     * A data provider which delivers a maximum size of results.
     */
    private static class CompositeBibliographyDataProvider extends MultiSortableDataProvider<CompositeBibliography> {
        /**
         * Creates a data provider.
         *
         * @param defaultSortParams default sort params.
         */
        public CompositeBibliographyDataProvider(List<SortParam<String>> defaultSortParams) {
            super(CompositeBibliography.class, defaultSortParams);
        }

        /**
         * Sets the maximum size to 10.
         *
         * @return The maximum size.
         */
        @Override
        public long size() {
            long size = super.size();
            return (size < 10) ? size : 10;
        }
    }

    /**
     * A data view listing found composite bibliography data entries.
     */
    private class BibliographyDataView extends DataView<CompositeBibliography> {
        /**
         * Creates a data view.
         *
         * @param dataProvider a data provider
         */
        protected BibliographyDataView(IDataProvider<CompositeBibliography> dataProvider) {
            super("bibliographyDataView", dataProvider);
        }

        /**
         * Populates a row of the data view.
         *
         * @param item row item of the data view
         */
        @Override
        protected void populateItem(Item<CompositeBibliography> item) {
            Bibliography bibliography = item.getModelObject().getBibliography();
            BibliographyDatum bibliographyDatum = item.getModelObject().getBibliographyDatum();
            Dating dating = item.getModelObject().getDating();
            LangGeo langGeo = item.getModelObject().getLangGeo();
            String datingString  = (dating != null) ? dating.getDatingString() : null;
            String areaString = (langGeo != null) ? langGeo.getArea() : null;
            String pointString = (langGeo != null) ? langGeo.getPoint() : null;

            item.add(new SelectButton(item.getModel()));
            item.add(new Label("sourceSiglum", bibliographyDatum.getSourceSiglum()));
            item.add(new Label("startPage", bibliographyDatum.getStartPage()));
            item.add(new Label("endPage", bibliographyDatum.getEndPage()));
            item.add(new Label("siglum", bibliography.getSiglum()));
            item.add(new Label("dating", datingString));
            item.add(new Label("langGeoArea", areaString));
            item.add(new Label("langGeoPoint", pointString));
        }
    }

    /**
     * A filter updating behavior for form components.
     */
    private static class FilterUpdatingBehavior extends AjaxFormComponentUpdatingBehavior {
        /**
         * The data view which is updated.
         */
        private final BibliographyDataView dataView;

        /**
         * Creates a behavior.
         *
         * @param dataView a data view
         */
        public FilterUpdatingBehavior(BibliographyDataView dataView) {
            super("input");
            this.dataView = dataView;
        }

        /**
         * Called on update.
         *
         * @param target target that produces an Ajax response
         */
        @Override
        protected void onUpdate(AjaxRequestTarget target) {
            MultiSortableDataProvider<CompositeBibliography> dataProvider =
                    (MultiSortableDataProvider<CompositeBibliography>) dataView.getDataProvider();
            Map<String, Object> filter = dataProvider.getFilter();
            String id = getFormComponent().getId();
            String property = BibliographyFilter.toCompositeBibliographyProperty(id);
            String input = getFormComponent().getInput();

            filter.remove(property);

            if (input != null && input.length() > 0) {
                filter.put(property, input);
            }

            dataProvider.setFilter(filter);
            target.add(dataView.getParent());
        }
    }

    /**
     * A select button for bibliography data entries.
     */
    private class SelectButton extends AjaxLink<CompositeBibliography> {
        /**
         * Creates a button.
         *
         * @param model model of selected row
         */
        public SelectButton(IModel<CompositeBibliography> model) {
            super("selectButton", model);
        }

        /**
         * Called on click.
         *
         * @param target target that produces an Ajax response
         */
        @Override
        public void onClick(AjaxRequestTarget target) {
            BibliographySearchPanel.this.onSelect(target, getModel());
        }
    }
}
