package leiapp.entity.atom;

import leiapp.data.MultiSortableDataProvider;
import leiapp.entity.bibliography.BibliographyDatum;
import leiapp.entity.bibliography.BibliographyDatumService;
import leiapp.entity.bibliography.BibliographyType;
import leiapp.entity.bibliography.CompositeBibliography;
import leiapp.entity.geography.LangGeo;
import leiapp.entity.geography.LangGeoService;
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
import org.apache.wicket.markup.html.form.DropDownChoice;
import org.apache.wicket.markup.html.form.EnumChoiceRenderer;
import org.apache.wicket.markup.html.form.Form;
import org.apache.wicket.markup.html.form.TextField;
import org.apache.wicket.markup.repeater.Item;
import org.apache.wicket.markup.repeater.data.DataView;
import org.apache.wicket.markup.repeater.data.IDataProvider;
import org.apache.wicket.model.IModel;
import org.apache.wicket.model.Model;
import org.apache.wicket.model.ResourceModel;
import org.apache.wicket.model.util.ListModel;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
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
        List<BibliographyType.Type> types = new ArrayList<>(Arrays.asList(BibliographyType.Type.values()));
        DropDownChoice<BibliographyType.Type> typeDropDownChoice = new DropDownChoice<>("type",
                Model.of(BibliographyType.Type.NONE), new ListModel<>(types), new EnumChoiceRenderer<>());
        TextField<String> sourceSiglumTextField = new TextField<>("sourceSiglum");
        TextField<String> pageNumbersTextField = new TextField<>("pageNumbers");
        TextField<String> siglumTextField = new TextField<>("siglum");
        TextField<String> datingTextField = new TextField<>("datingString");
        TextField<String> langGeoStringTextField = new TextField<>("langGeoString");
        List<SortParam<String>> sortParams = new ArrayList<>();

        sortParams.add(new SortParam<>("sourceSiglum", true));
        sortParams.add(new SortParam<>("startPage", true));
        sortParams.add(new SortParam<>("endPage", true));
        sortParams.add(new SortParam<>("siglum", true));
        sortParams.add(new SortParam<>("datingOrderString", true));
        sortParams.add(new SortParam<>("langGeoString", true));

        dataProvider = new CompositeBibliographyDataProvider(sortParams);
        BibliographyDataView dataView = new BibliographyDataView(dataProvider, 12);
        WebMarkupContainer container = new WebMarkupContainer("container");
        navigationContainer = new WebMarkupContainer("navigationContainer");
        NavigatorLabel navigatorLabel = new NavigatorLabel("navigatorLabel", dataView);
        PagingNavigator pagingNavigator = new PagingNavigator("pagingNavigator", dataView, navigationContainer);

        getForm().add(typeDropDownChoice.add(new FilterUpdatingBehavior(dataView)));
        getForm().add(sourceSiglumTextField.add(new FilterUpdatingBehavior(dataView)));
        getForm().add(pageNumbersTextField.add(new FilterUpdatingBehavior(dataView)));
        getForm().add(siglumTextField.add(new FilterUpdatingBehavior(dataView)));
        getForm().add(datingTextField.add(new FilterUpdatingBehavior(dataView)));
        getForm().add(langGeoStringTextField.add(new FilterUpdatingBehavior(dataView)));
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
        Integer bibliographyDatumId = model.getObject().getBibliographyDatumId();
        Integer langGeoId = model.getObject().getLangGeoId();

        // TODO: set dating of atom

        if (bibliographyDatumId != null) {
            BibliographyDatum bibliographyDatum = new BibliographyDatumService().find(bibliographyDatumId);
            atomModel.getObject().setBibliographyDatum(bibliographyDatum);
        }

        if (langGeoId != null) {
            LangGeo langGeo = new LangGeoService().find(langGeoId);
            atomModel.getObject().setLangGeo(langGeo);
        }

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
        BibliographyType.Type type;
        String sourceSiglum;
        String pageNumbers;
        String siglum;
        String datingString;
        String langGeoString;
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
            CompositeBibliography compositeBibliography = item.getModelObject();
            String sourceSiglum = (compositeBibliography.getSourceSiglum() != null)
                    ? tagSourceSiglum(compositeBibliography.getSourceSiglum()) : null;
            String typeClassName = compositeBibliography.getType().getClass().getSimpleName();
            String typeString = compositeBibliography.getType().toString();

            item.add(new SelectButton(item.getModel()));
            item.add(new Label("type", new ResourceModel(String.format("%s.%s", typeClassName, typeString))));
            item.add(new Label("sourceSiglum", sourceSiglum).setEscapeModelStrings(false));
            item.add(new Label("pageNumbers", compositeBibliography.getPageNumbers()));
            item.add(new Label("siglum", compositeBibliography.getSiglum()));
            item.add(new Label("datingString", compositeBibliography.getDatingString()));
            item.add(new Label("langGeoString", compositeBibliography.getLangGeoString()));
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
            String property = getFormComponent().getId();
            String input = getFormComponent().getInput();

            filter.remove(property);

            if (input != null && input.length() > 0) {
                if (property.equals("type")) {
                    BibliographyType.Type type = BibliographyType.Type.valueOf(input);

                    if (type != BibliographyType.Type.NONE) {
                        filter.put(property, BibliographyType.Type.valueOf(input));
                    }
                } else {
                    filter.put(property, input);
                }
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
