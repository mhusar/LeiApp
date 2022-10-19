package leiapp.entity.atom;

import leiapp.data.MultiSortableDataProvider;
import leiapp.entity.bibliography.Bibliography;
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
        TextField<String> siglumInSourceTextField = new TextField<>("siglumInSource");
        TextField<String> siglumInSourceStartTextField = new TextField<>("siglumInSourceStart");
        TextField<String> siglumInSourceEndTextField = new TextField<>("siglumInSourceEnd");
        TextField<String> leiSiglumTextField = new TextField<>("leiSiglum");
        TextField<String> datingTextField = new TextField<>("dating");
        TextField<String> langGeoAreaTextField = new TextField<>("langGeoArea");
        TextField<String> langGeoPointTextField = new TextField<>("langGeoPoint");
        List<SortParam<String>> sortParams = new ArrayList<>();

        sortParams.add(new SortParam<>("bibliography.siglumInSource", true));
        sortParams.add(new SortParam<>("bibliography.siglumInSourceStart", true));
        sortParams.add(new SortParam<>("bibliography.siglumInSourceEnd", true));
        sortParams.add(new SortParam<>("bibliography.leiSiglum", true));
        sortParams.add(new SortParam<>("bibliography.dating.datingString", true));
        sortParams.add(new SortParam<>("langGeo.area", true));
        sortParams.add(new SortParam<>("langGeo.point", true));

        dataProvider = new CompositeBibliographyDataProvider(sortParams);
        BibliographyDataView dataView = new BibliographyDataView(dataProvider);
        WebMarkupContainer container = new WebMarkupContainer("container");

        getForm().add(siglumInSourceTextField.add(new FilterUpdatingBehavior(dataView)));
        getForm().add(siglumInSourceStartTextField.add(new FilterUpdatingBehavior(dataView)));
        getForm().add(siglumInSourceEndTextField.add(new FilterUpdatingBehavior(dataView)));
        getForm().add(leiSiglumTextField.add(new FilterUpdatingBehavior(dataView)));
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
        Component bibliographyTextField = atomEditPanel.getForm().get("bibliography");

        atomModel.getObject().setBibliography(model.getObject().getBibliography());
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
        String siglumInSource;
        String siglumInSourceStart;
        String siglumInSourceEnd;
        String leiSiglum;
        String dating;
        String langGeoArea;
        String langGeoPoint;

        static String toCompositeBibliographyProperty(String property) {
            switch (property) {
                case "siglumInSource":
                    return "bibliography.siglumInSource";
                case "siglumInSourceStart":
                    return "bibliography.siglumInSourceStart";
                case "siglumInSourceEnd":
                    return "bibliography.siglumInSourceEnd";
                case "leiSiglum":
                    return "bibliography.leiSiglum";
                case "dating":
                    return "bibliography.dating.datingString";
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
     * A data view listing found bibliography data entries.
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
            Dating dating = item.getModelObject().getBibliography().getDating();
            LangGeo langGeo = item.getModelObject().getLangGeo();
            String datingString  = (dating != null) ? dating.getDatingString() : null;
            String areaString = (langGeo != null) ? langGeo.getArea() : null;
            String pointString = (langGeo != null) ? langGeo.getPoint() : null;

            item.add(new SelectButton(item.getModel()));
            item.add(new Label("siglumInSource", bibliography.getSiglumInSource()));
            item.add(new Label("siglumInSourceStart", bibliography.getSiglumInSourceStart()));
            item.add(new Label("siglumInSourceEnd", bibliography.getSiglumInSourceEnd()));
            item.add(new Label("leiSiglum", bibliography.getLeiSiglum()));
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
