package leiapp.entity.atom;

import leiapp.data.MultiSortableDataProvider;
import leiapp.entity.big.BigData;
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

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/**
 * A panel containing a modal window dialog to search big data entries. This is called from another modal form panel.
 */
@AuthorizeAction(action = Action.RENDER, roles = {"SIGNED_IN"})
public class BigDataSearchPanel extends ModalFormPanel<BigData> {
    /**
     * Another modal form panel.
     */
    private final AtomEditPanel atomEditPanel;

    /**
     * A data provider.
     */
    private final BigDataDataProvider dataProvider;

    /**
     * Creates a modal window with a form.
     */
    public BigDataSearchPanel(AtomEditPanel atomEditPanel) {
        super("bigDataSearchPanel", DialogType.CANCEL);

        this.atomEditPanel = atomEditPanel;
        TextField<String> siglumInSourceTextField = new TextField<>("siglumInSource");
        TextField<String> siglumInSourceStartTextField = new TextField<>("siglumInSourceStart");
        TextField<String> siglumInSourceEndTextField = new TextField<>("siglumInSourceEnd");
        TextField<String> leiSiglumTextField = new TextField<>("leiSiglum");
        TextField<String> datingTextField = new TextField<>("dating");
        TextField<String> langGeoAreaTextField = new TextField<>("langGeoArea");
        TextField<String> langGeoPointTextField = new TextField<>("langGeoPoint");
        List<SortParam<String>> sortParams = new ArrayList<>();

        sortParams.add(new SortParam<>("siglumInSource", true));
        sortParams.add(new SortParam<>("siglumInSourceStart", true));
        sortParams.add(new SortParam<>("siglumInSourceEnd", true));
        sortParams.add(new SortParam<>("leiSiglum", true));
        sortParams.add(new SortParam<>("dating", true));
        sortParams.add(new SortParam<>("langGeoArea", true));
        sortParams.add(new SortParam<>("langGeoPoint", true));

        dataProvider = new BigDataDataProvider(sortParams);
        BigDataDataView dataView = new BigDataDataView(dataProvider);
        WebMarkupContainer container = new WebMarkupContainer("container");

        container.add(siglumInSourceTextField.add(new FilterUpdatingBehavior(dataView)));
        container.add(siglumInSourceStartTextField.add(new FilterUpdatingBehavior(dataView)));
        container.add(siglumInSourceEndTextField.add(new FilterUpdatingBehavior(dataView)));
        container.add(leiSiglumTextField.add(new FilterUpdatingBehavior(dataView)));
        container.add(datingTextField.add(new FilterUpdatingBehavior(dataView)));
        container.add(langGeoAreaTextField.add(new FilterUpdatingBehavior(dataView)));
        container.add(langGeoPointTextField.add(new FilterUpdatingBehavior(dataView)));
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
        return getString("BigDataSearchPanel.title");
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
    protected void onSelect(AjaxRequestTarget target, IModel<BigData> model) {
        IModel<Atom> atomModel = (IModel<Atom>) atomEditPanel.getForm().getDefaultModel();
        Component bigDataTextField = atomEditPanel.getForm().get("bigData");

        atomModel.getObject().setBigData(model.getObject());
        hide(target);
        target.add(bigDataTextField);
        atomEditPanel.show(target);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    protected void onError(AjaxRequestTarget target, Form<?> form) {
    }

    /**
     * A data provider which delivers a maximum size of results.
     */
    private static class BigDataDataProvider extends MultiSortableDataProvider<BigData> {
        /**
         * Creates a data provider.
         *
         * @param defaultSortParams default sort params.
         */
        public BigDataDataProvider(List<SortParam<String>> defaultSortParams) {
            super(BigData.class, defaultSortParams);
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
     * A data view listing found big data entries.
     */
    private class BigDataDataView extends DataView<BigData> {
        /**
         * Creates a data view.
         *
         * @param dataProvider a data provider
         */
        protected BigDataDataView(IDataProvider<BigData> dataProvider) {
            super("bigDataDataView", dataProvider);
        }

        /**
         * Populates a row of the data view.
         *
         * @param item row item of the data view
         */
        @Override
        protected void populateItem(Item<BigData> item) {
            item.add(new SelectButton(item.getModel()));
            item.add(new Label("siglumInSource", item.getModelObject().getSiglumInSource()));
            item.add(new Label("siglumInSourceStart", item.getModelObject().getSiglumInSourceStart()));
            item.add(new Label("siglumInSourceEnd", item.getModelObject().getSiglumInSourceEnd()));
            item.add(new Label("leiSiglum", item.getModelObject().getLeiSiglum()));
            item.add(new Label("dating", item.getModelObject().getDating()));
            item.add(new Label("langGeoArea", item.getModelObject().getLangGeoArea()));
            item.add(new Label("langGeoPoint", item.getModelObject().getLangGeoPoint()));
        }
    }

    /**
     * A filter updating behavior for form components.
     */
    private static class FilterUpdatingBehavior extends AjaxFormComponentUpdatingBehavior {
        /**
         * The data view which is updated.
         */
        private final BigDataDataView dataView;

        /**
         * Creates a behavior.
         *
         * @param dataView a data view
         */
        public FilterUpdatingBehavior(BigDataDataView dataView) {
            super("change");
            this.dataView = dataView;
        }

        /**
         * Called on update.
         *
         * @param target target that produces an Ajax response
         */
        @Override
        protected void onUpdate(AjaxRequestTarget target) {
            MultiSortableDataProvider<BigData> dataProvider = (MultiSortableDataProvider<BigData>) dataView
                    .getDataProvider();
            Map<String, Object> filter = dataProvider.getFilter();
            String property = getFormComponent().getId();
            String input = getFormComponent().getInput();

            filter.remove(property);

            if (input != null) {
                filter.put(property, input);
            }

            dataProvider.setFilter(filter);
            target.add(dataView.getParent());
        }
    }

    /**
     * A select button for big data entries.
     */
    private class SelectButton extends AjaxLink<BigData> {
        /**
         * Creates a button.
         *
         * @param model model of selected row
         */
        public SelectButton(IModel<BigData> model) {
            super("selectButton", model);
        }

        /**
         * Called on click.
         *
         * @param target target that produces an Ajax response
         */
        @Override
        public void onClick(AjaxRequestTarget target) {
            BigDataSearchPanel.this.onSelect(target, getModel());
        }
    }
}
