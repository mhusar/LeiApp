package leiapp.entity.atom;

import leiapp.data.MultiSortableDataProvider;
import leiapp.entity.bibliography.Bibliography;
import leiapp.entity.bibliography.BibliographyDatum;
import leiapp.entity.bibliography.CompositeBibliography;
import leiapp.entity.dating.Dating;
import leiapp.entity.geography.LangGeo;
import leiapp.ui.panel.ModalFormPanel;
import leiapp.ui.table.PagingNavigator;
import org.apache.wicket.Component;
import org.apache.wicket.ajax.AjaxRequestTarget;
import org.apache.wicket.ajax.form.AjaxFormComponentUpdatingBehavior;
import org.apache.wicket.ajax.markup.html.AjaxLink;
import org.apache.wicket.authorization.Action;
import org.apache.wicket.authroles.authorization.strategies.role.annotations.AuthorizeAction;
import org.apache.wicket.extensions.markup.html.repeater.data.table.NavigatorLabel;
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
     * A container for navigation elements.
     */
    private final WebMarkupContainer navigationContainer;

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
        TextField<String> langGeoNameTextField = new TextField<>("langGeoName");
        List<SortParam<String>> sortParams = new ArrayList<>();

        sortParams.add(new SortParam<>("bibliographyDatum.sourceSiglum", true));
        sortParams.add(new SortParam<>("bibliographyDatum.startPage", true));
        sortParams.add(new SortParam<>("bibliographyDatum.endPage", true));
        sortParams.add(new SortParam<>("bibliography.siglum", true));
        sortParams.add(new SortParam<>("dating.datingString", true));
        sortParams.add(new SortParam<>("langGeo.name", true));

        dataProvider = new CompositeBibliographyDataProvider(sortParams);
        BibliographyDataView dataView = new BibliographyDataView(dataProvider, 12);
        WebMarkupContainer container = new WebMarkupContainer("container");
        navigationContainer = new WebMarkupContainer("navigationContainer");
        NavigatorLabel navigatorLabel = new NavigatorLabel("navigatorLabel", dataView);
        PagingNavigator pagingNavigator = new PagingNavigator("pagingNavigator", dataView, navigationContainer);

        getForm().add(sourceSiglumTextField.add(new FilterUpdatingBehavior(dataView)));
        getForm().add(startPageTextField.add(new FilterUpdatingBehavior(dataView)));
        getForm().add(endPageTextField.add(new FilterUpdatingBehavior(dataView)));
        getForm().add(siglumTextField.add(new FilterUpdatingBehavior(dataView)));
        getForm().add(datingTextField.add(new FilterUpdatingBehavior(dataView)));
        getForm().add(langGeoNameTextField.add(new FilterUpdatingBehavior(dataView)));
        navigationContainer.add(pagingNavigator);
        navigationContainer.add(navigatorLabel);
        getForm().add(navigationContainer.setOutputMarkupId(true));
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
        String langGeoName;

        static String toCompositeBibliographyProperty(String property) {
            switch (property) {
                case "sourceSiglum":
                    return "bibliographyDatum.sourceSiglum";
                case "startPage":
                    return "bibliographyDatum.startPage";
                case "endPage":
                    return "bibliographyDatum.endPage";
                case "siglum":
                    return "bibliography.siglum";
                case "dating":
                    return "dating.datingString";
                case "langGeoName":
                    return "langGeo.name";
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
        protected BibliographyDataView(IDataProvider<CompositeBibliography> dataProvider, long itemsPerPage) {
            super("bibliographyDataView", dataProvider, itemsPerPage);
        }

        /**
         * Tags source siglum string.
         *
         * @param sourceSiglum a siglum string
         * @return A property tagged HTML string.
         */
        private String tagSourceSiglum(String sourceSiglum) {
            String pageTitle = getString("SourceSiglum.page");
            String stanzaTitle = getString("SourceSiglum.stanza");
            String varTitle = getString("SourceSiglum.var");
            String verseTitle = getString("SourceSiglum.verse");

            // replace “forbidden” characters
            sourceSiglum = sourceSiglum.replaceAll("&", "&amp;");
            sourceSiglum = sourceSiglum.replaceAll("<", "&lt;");
            sourceSiglum = sourceSiglum.replaceAll(">", "&gt;");

            sourceSiglum = sourceSiglum.replaceAll("&lt;page&gt;(.*?)&lt;/page&gt;",
                    String.format("<strong class=\"page text-primary\" title=\"%s\">$1</strong>", pageTitle));
            sourceSiglum = sourceSiglum.replaceAll("&lt;stanza&gt;(.*?)&lt;/stanza&gt;",
                    String.format("<strong class=\"stanza text-primary\" title=\"%s\">$1</strong>", stanzaTitle));
            sourceSiglum = sourceSiglum.replaceAll("&lt;var&gt;(.*?)&lt;/var&gt;",
                    String.format("<strong class=\"var text-primary\" title=\"%s\">$1</strong>", varTitle));
            sourceSiglum = sourceSiglum.replaceAll("&lt;verse&gt;(.*?)&lt;/verse&gt;",
                    String.format("<strong class=\"verse text-primary\" title=\"%s\">$1</strong>", verseTitle));

            return sourceSiglum;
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
            String sourceSiglum = bibliographyDatum.getSourceSiglum();
            Dating dating = item.getModelObject().getDating();
            LangGeo langGeo = item.getModelObject().getLangGeo();
            String sourceSiglumString = (sourceSiglum != null) ?
                    tagSourceSiglum(bibliographyDatum.getSourceSiglum()) : null;
            String datingString  = (dating != null) ? dating.getDatingString() : null;
            String langGeoNameString = (langGeo != null) ? langGeo.getName() : null;

            item.add(new SelectButton(item.getModel()));
            item.add(new Label("sourceSiglum", sourceSiglumString).setEscapeModelStrings(false));
            item.add(new Label("startPage", bibliographyDatum.getStartPage()));
            item.add(new Label("endPage", bibliographyDatum.getEndPage()));
            item.add(new Label("siglum", bibliography.getSiglum()));
            item.add(new Label("dating", datingString));
            item.add(new Label("langGeoName", langGeoNameString));
        }
    }

    /**
     * A filter updating behavior for form components.
     */
    private class FilterUpdatingBehavior extends AjaxFormComponentUpdatingBehavior {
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
            target.add(navigationContainer);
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
