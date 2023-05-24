package leiapp.entity.bibliography.composite;

import leiapp.entity.atom.Atom;
import leiapp.entity.atom.AtomEditPanel;
import leiapp.entity.bibliography.BibliographyDatum;
import leiapp.entity.bibliography.BibliographyDatumService;
import leiapp.entity.bibliography.BibliographyType;
import leiapp.entity.geography.LangGeo;
import leiapp.entity.geography.LangGeoService;
import leiapp.ui.panel.ModalFormPanel;
import leiapp.ui.table.PagingNavigator;
import org.apache.wicket.Component;
import org.apache.wicket.ajax.AjaxRequestTarget;
import org.apache.wicket.ajax.markup.html.AjaxLink;
import org.apache.wicket.authorization.Action;
import org.apache.wicket.authroles.authorization.strategies.role.annotations.AuthorizeAction;
import org.apache.wicket.behavior.Behavior;
import org.apache.wicket.extensions.markup.html.repeater.data.table.NavigatorLabel;
import org.apache.wicket.extensions.markup.html.repeater.util.SortParam;
import org.apache.wicket.markup.html.WebMarkupContainer;
import org.apache.wicket.markup.html.form.DropDownChoice;
import org.apache.wicket.markup.html.form.EnumChoiceRenderer;
import org.apache.wicket.markup.html.form.Form;
import org.apache.wicket.markup.html.form.TextField;
import org.apache.wicket.model.IModel;
import org.apache.wicket.model.Model;
import org.apache.wicket.model.util.ListModel;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;

/**
 * A panel containing a modal window dialog to search bibliography data entries. This is called from another modal form panel.
 */
@AuthorizeAction(action = Action.RENDER, roles = {"SIGNED_IN"})
public class BibliographySearchPanel extends ModalFormPanel<CompositeBibliography> {
    /**
     * Another modal form panel.
     */
    private final AtomEditPanel atomEditPanel;

    /**
     * A data provider.
     */
    private final BibliographyDataProvider dataProvider;

    /**
     * A container for navigation elements.
     */
    private final WebMarkupContainer navigationContainer;

    /**
     * All text fields used to filter bibliography objects.
     */
    private final List<TextField<String>> filterTextFields = new ArrayList<>();

    /**
     * Creates a modal window with a form.
     */
    public BibliographySearchPanel(AtomEditPanel atomEditPanel) {
        super("bibliographySearchPanel", DialogType.CANCEL);

        this.atomEditPanel = atomEditPanel;
        List<BibliographyType.Type> types = new ArrayList<>(Arrays.asList(BibliographyType.Type.values()));
        DropDownChoice<BibliographyType.Type> typeDropDownChoice = new DropDownChoice<>("type",
                Model.of(BibliographyType.Type.NONE), new ListModel<>(types), new EnumChoiceRenderer<>());
        TextField<String> siglumTextField = new TextField<>("siglum");
        TextField<String> sourceSiglumTextField = new TextField<>("sourceSiglum");
        TextField<String> pageNumbersTextField = new TextField<>("pageNumbers");
        TextField<String> datingStringTextField = new TextField<>("datingString");
        TextField<String> langGeoStringTextField = new TextField<>("langGeoString");
        TextField<String> stampTextTextField = new TextField<>("stampText");
        List<SortParam<String>> sortParams = new ArrayList<>();

        filterTextFields.add(siglumTextField);
        filterTextFields.add(sourceSiglumTextField);
        filterTextFields.add(pageNumbersTextField);
        filterTextFields.add(datingStringTextField);
        filterTextFields.add(langGeoStringTextField);
        filterTextFields.add(stampTextTextField);

        sortParams.add(new SortParam<>("type", true));
        sortParams.add(new SortParam<>("siglum", true));
        sortParams.add(new SortParam<>("sourceSiglum", true));
        sortParams.add(new SortParam<>("startPage", true));
        sortParams.add(new SortParam<>("endPage", true));
        sortParams.add(new SortParam<>("datingOrderString", true));
        sortParams.add(new SortParam<>("langGeoString", true));
        sortParams.add(new SortParam<>("stampText", true));

        dataProvider = new BibliographyDataProvider(sortParams);
        BibliographyDataView dataView = new BibliographyDataView(dataProvider, 12) {
            @Override
            protected void onSelect(AjaxRequestTarget target, SelectButton button,
                                    IModel<CompositeBibliography> model) {
                BibliographySearchPanel.this.onSelect(target, button, model);
            }
        };
        WebMarkupContainer container = new WebMarkupContainer("container");
        navigationContainer = new WebMarkupContainer("navigationContainer");
        NavigatorLabel navigatorLabel = new NavigatorLabel("navigatorLabel", dataView);
        PagingNavigator pagingNavigator = new PagingNavigator("pagingNavigator", dataView, navigationContainer);

        getForm().add(typeDropDownChoice.add(new CompositeFilterUpdatingBehavior(dataView)));
        getForm().add(sourceSiglumTextField.add(new CompositeFilterUpdatingBehavior(dataView)));
        getForm().add(pageNumbersTextField.add(new CompositeFilterUpdatingBehavior(dataView)));
        getForm().add(siglumTextField.add(new CompositeFilterUpdatingBehavior(dataView)));
        getForm().add(datingStringTextField.add(new CompositeFilterUpdatingBehavior(dataView)));
        getForm().add(langGeoStringTextField.add(new CompositeFilterUpdatingBehavior(dataView)));
        getForm().add(stampTextTextField.add(new CompositeFilterUpdatingBehavior(dataView)));
        getForm().add(new ClearAllButton());
        navigationContainer.add(pagingNavigator);
        navigationContainer.add(navigatorLabel);
        getForm().add(navigationContainer.setOutputMarkupId(true));
        container.add(dataView);
        container.add(new DescriptionOffCanvasPanel());
        container.add(new InformationOffCanvasPanel());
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
     * {@inheritDoc}
     */
    @Override
    protected void onError(AjaxRequestTarget target, Form<?> form) {
    }

    /**
     * Called when a model is selected.
     *
     * @param target target that produces an Ajax response
     * @param model the selected model
     */
    @SuppressWarnings("unchecked")
    protected void onSelect(AjaxRequestTarget target, BibliographyDataView.SelectButton button,
                            IModel<CompositeBibliography> model) {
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
     * A button clearing all form fields.
     */
    private class ClearAllButton extends AjaxLink<Void> {
        /**
         * Creates a clear-all button.
         */
        public ClearAllButton() {
            super("clearAllButton");
        }

        /**
         * Called on click.
         *
         * @param target target that produces an Ajax response
         */
        @Override
        public void onClick(AjaxRequestTarget target) {
            for (TextField<String> filterTextField : filterTextFields) {
                filterTextField.setModelObject(null);
                target.add(filterTextField);

                for (Behavior behavior : filterTextField.getBehaviors()) {
                    if (behavior instanceof FilterUpdatingBehavior) {
                        ((FilterUpdatingBehavior) behavior).onUpdate(target);
                    }
                }
            }
        }
    }

    /**
     * A filter updating behavior for form components.
     */
    private class CompositeFilterUpdatingBehavior extends FilterUpdatingBehavior {
        /**
         * Creates a behavior.
         *
         * @param dataView a data view
         */
        public CompositeFilterUpdatingBehavior(BibliographyDataView dataView) {
            super(dataView);
        }

        /**
         * Called on update. Overridden in external class.
         *
         * @param target target that produces an Ajax response
         */
        @Override
        protected void onUpdateExternal(AjaxRequestTarget target) {
            target.add(navigationContainer);
        }
    }
}
