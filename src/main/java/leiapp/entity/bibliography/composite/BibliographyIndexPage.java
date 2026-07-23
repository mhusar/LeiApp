package leiapp.entity.bibliography.composite;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import leiapp.data.ExceptionHandler;
import leiapp.entity.bibliography.*;
import leiapp.ui.label.TitleLabel;
import leiapp.ui.page.BasePage;
import leiapp.ui.page.EmptyBasePage;
import leiapp.ui.panel.FeedbackPanel;
import leiapp.ui.table.PagingNavigator;
import org.apache.wicket.ajax.AjaxRequestTarget;
import org.apache.wicket.ajax.markup.html.AjaxLink;
import org.apache.wicket.authorization.Action;
import org.apache.wicket.authroles.authorization.strategies.role.annotations.AuthorizeAction;
import org.apache.wicket.authroles.authorization.strategies.role.annotations.AuthorizeInstantiation;
import org.apache.wicket.behavior.Behavior;
import org.apache.wicket.extensions.ajax.markup.html.IndicatingAjaxLink;
import org.apache.wicket.extensions.markup.html.repeater.data.table.NavigatorLabel;
import org.apache.wicket.extensions.markup.html.repeater.util.SortParam;
import org.apache.wicket.markup.ComponentTag;
import org.apache.wicket.markup.head.IHeaderResponse;
import org.apache.wicket.markup.head.OnDomReadyHeaderItem;
import org.apache.wicket.markup.html.WebMarkupContainer;
import org.apache.wicket.markup.html.form.DropDownChoice;
import org.apache.wicket.markup.html.form.EnumChoiceRenderer;
import org.apache.wicket.markup.html.form.Form;
import org.apache.wicket.markup.html.form.TextField;
import org.apache.wicket.markup.html.link.Link;
import org.apache.wicket.markup.repeater.Item;
import org.apache.wicket.markup.repeater.data.IDataProvider;
import org.apache.wicket.model.CompoundPropertyModel;
import org.apache.wicket.model.IModel;
import org.apache.wicket.model.Model;
import org.apache.wicket.model.StringResourceModel;
import org.apache.wicket.model.util.ListModel;
import org.apache.wicket.request.cycle.RequestCycle;
import org.apache.wicket.request.resource.PackageResourceReference;
import org.apache.wicket.request.resource.ResourceReference;

import javax.persistence.EntityManager;
import javax.persistence.EntityTransaction;
import javax.persistence.Query;
import java.util.*;

/**
 * An index page that lists all available bibliography entries in a data table.
 */
@AuthorizeInstantiation({"SIGNED_IN"})
public class BibliographyIndexPage extends BasePage {
    /**
     * A guide link.
     */
    private final WebMarkupContainer guideLink;

    /**
     * A data provider.
     */
    private final BibliographyDataProvider dataProvider;

    /**
     * A form used for filtering the data table.
     */
    private final Form<CompositeBibliography> form;

    /**
     * A container for navigation elements.
     */
    private final WebMarkupContainer navigationContainer;

    /**
     * All text fields used to filter bibliography objects.
     */
    private final List<TextField<String>> filterTextFields = new ArrayList<>();

    /**
     * A button which selects all bibliography objects.
     */
    private final SelectAllButton selectAllButton = new SelectAllButton();

    /**
     * Creates a bibliography index page.
     */
    public BibliographyIndexPage() {
        List<BibliographyOrigin.Origin> origins = new ArrayList<>(Arrays.asList(BibliographyOrigin.Origin.values()));
        DropDownChoice<BibliographyOrigin.Origin> originDropDownChoice = new DropDownChoice<>("origin",
                Model.of(BibliographyOrigin.Origin.NONE), new ListModel<>(origins), new EnumChoiceRenderer<>());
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

        sortParams.add(new SortParam<>("origin", true));
        sortParams.add(new SortParam<>("siglum", true));
        sortParams.add(new SortParam<>("sourceSiglum", true));
        sortParams.add(new SortParam<>("startPage", true));
        sortParams.add(new SortParam<>("endPage", true));
        sortParams.add(new SortParam<>("datingOrderString", true));
        sortParams.add(new SortParam<>("langGeoString", true));
        sortParams.add(new SortParam<>("stampText", true));

        dataProvider = new BibliographyDataProvider(sortParams);
        BibliographyDataView dataView = new EditButtonBibliographyDataView(dataProvider, 12);
        WebMarkupContainer container = new WebMarkupContainer("container");
        form = new Form<>("form");
        navigationContainer = new WebMarkupContainer("navigationContainer");
        NavigatorLabel navigatorLabel = new NavigatorLabel("navigatorLabel", dataView);
        PagingNavigator pagingNavigator = new PagingNavigator("pagingNavigator", dataView, navigationContainer);
        guideLink = new GuideLink();
        WebMarkupContainer refreshLink = new RefreshLink();

        add(guideLink.setOutputMarkupId(true));
        add(refreshLink.setOutputMarkupId(true));
        add(new FeedbackPanel());
        add(new NewButton());
        navigationContainer.add(pagingNavigator);
        navigationContainer.add(navigatorLabel);
        add(navigationContainer.setOutputMarkupId(true));
        form.add(originDropDownChoice.add(new CompositeFilterUpdatingBehavior(dataView)));
        form.add(siglumTextField.add(new CompositeFilterUpdatingBehavior(dataView)));
        form.add(sourceSiglumTextField.add(new CompositeFilterUpdatingBehavior(dataView)));
        form.add(pageNumbersTextField.add(new CompositeFilterUpdatingBehavior(dataView)));
        form.add(datingStringTextField.add(new CompositeFilterUpdatingBehavior(dataView)));
        form.add(langGeoStringTextField.add(new CompositeFilterUpdatingBehavior(dataView)));
        form.add(stampTextTextField.add(new CompositeFilterUpdatingBehavior(dataView)));
        form.add(selectAllButton);
        form.add(new ClearAllButton());
        add(form);
        container.add(dataView);
        container.add(new DescriptionOffCanvasPanel());
        container.add(new InformationOffCanvasPanel());
        form.add(container.setOutputMarkupId(true));
    }

    /**
     * Called when a bibliography index page is configured.
     */
    @Override
    protected void onConfigure() {
        super.onConfigure();
        form.setDefaultModel(new CompoundPropertyModel<>(new CompositeBibliography()));
        Map<String, Object> filter = dataProvider.getFilter();

        filter.clear();
        dataProvider.setFilter(filter);
    }

    /**
     * Called when a bibliography index page is initialized.
     */
    @Override
    protected void onInitialize() {
        super.onInitialize();
        add(new TitleLabel(getString("BibliographyIndexPage.header")));
    }

    /**
     * Renders items in the head.
     *
     * @param response a response
     */
    @Override
    public void renderHead(IHeaderResponse response) {
        super.renderHead(response);

        String guideLinkId = guideLink.getMarkupId();
        String javaScriptString = String.format("const guideLink = document.getElementById('%s')\n" +
                        "const guidePopover = new bootstrap.Popover(guideLink, {html: true})",
                guideLinkId);

        response.render(OnDomReadyHeaderItem.forScript(javaScriptString));
    }

    /**
     * Creates a clipboard text from a composite bibliography object.
     *
     * @param bibliography a composite bibliography object
     * @return A string.
     */
    private String createClipboardText(CompositeBibliography bibliography) throws JsonProcessingException {
        Integer bibliographyDatumId = bibliography.getBibliographyDatumId();
        BibliographyDatum bibliographyDatum = new BibliographyDatumService().find(bibliographyDatumId);
        Map<String, Object> bibliographyDatumMap = new HashMap<>();
        String siglumString = "";
        String combinedCode = null;

        bibliographyDatumMap.put("endPage", bibliographyDatum.getEndPage());
        bibliographyDatumMap.put("siglumDated", bibliographyDatum.getSiglumDated());
        bibliographyDatumMap.put("siglumLocation", bibliographyDatum.getSiglumLocation());
        bibliographyDatumMap.put("sourceSiglum", bibliographyDatum.getSourceSiglumTagged());
        bibliographyDatumMap.put("startPage", bibliographyDatum.getStartPage());

        if (bibliography.getSiglum() != null) {
            if (bibliography.getSiglumDated()) {
                siglumString = Objects.toString(bibliography.getDatingString(), "…") + ", "
                        + bibliography.getSiglum();
            } else {
                siglumString = bibliography.getSiglum();
            }
        }

        if (bibliography.getLangGeoCode1() != null) {
            if (bibliography.getLangGeoCode2() != null) {
                combinedCode = String.format("%s.%s", bibliography.getLangGeoCode1(), bibliography.getLangGeoCode2());
            } else {
                combinedCode = String.format("%s", bibliography.getLangGeoCode1());
            }
        }

        StringJoiner stringJoiner = new StringJoiner("\t", "", "")
                .add(bibliography.getOrigin().toString())
                .add(new ObjectMapper().writeValueAsString(bibliographyDatumMap))
                .add(Objects.toString(bibliographyDatum.getSourceSiglum(), ""))
                .add(siglumString)
                .add("")
                .add(Objects.toString(bibliography.getDatingStartYear(), ""))
                .add(Objects.toString(combinedCode, ""))
                .add(Objects.toString(bibliography.getLangGeoArea(), ""))
                .add(Objects.toString(bibliography.getLangGeoPoint(), ""));

        return stringJoiner.toString().replace("'", "\\'").replace("\n", "\\n");
    }

    /**
     * Called when a model is selected.
     *
     * @param target target that produces an Ajax response
     * @param model  the selected model
     */
    protected void onSelect(AjaxRequestTarget target, BibliographyDataView.SelectButton button,
                            IModel<CompositeBibliography> model) {
        CompositeBibliography bibliography = model.getObject();
        String buttonMarkupId = button.getMarkupId();

        try {
            String clipboardText = createClipboardText(bibliography);

            target.appendJavaScript(String.format("copyToClipboard('%s', '%s');", buttonMarkupId, clipboardText));
        } catch (JsonProcessingException e) {
            e.printStackTrace();
        }
    }

    /**
     * Called when all models are selected.
     *
     * @param target target that produces an Ajax response
     */
    protected void onSelectAll(AjaxRequestTarget target, SelectAllButton button) {
        String buttonMarkupId = button.getMarkupId();
        long size = dataProvider.size();
        Iterator<CompositeBibliography> iterator = dataProvider.iterator(0, size);
        StringJoiner stringJoiner = new StringJoiner("\\r\\n", "", "");

        try {
            while (iterator.hasNext()) {
                CompositeBibliography bibliography = iterator.next();
                String clipboardText = createClipboardText(bibliography);

                stringJoiner.add(clipboardText);
            }

            target.appendJavaScript(String.format("copyToClipboard('%s', '%s');", buttonMarkupId, stringJoiner));
        } catch (JsonProcessingException e) {
            e.printStackTrace();
        }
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

            selectAllButton.setEnabled(dataProvider.size() < 1000);
            target.add(selectAllButton);
        }
    }

    /**
     * An edit button for composite bibliography objects.
     */
    @AuthorizeAction(action = Action.RENDER, roles = {"ADMIN"})
    private static class EditButton extends AjaxLink<CompositeBibliography> {
        /**
         * Creates a button.
         *
         * @param model model of row
         */
        public EditButton(IModel<CompositeBibliography> model) {
            super("editButton", model);
        }

        /**
         * Called on click.
         *
         * @param target target that produces an Ajax response
         */
        @Override
        public void onClick(AjaxRequestTarget target) {
            CompositeBibliography modelObject = (CompositeBibliography) getDefaultModelObject();
            Integer bibliographyId = modelObject.getBibliographyId();
            Bibliography bibliography = new BibliographyService().find(bibliographyId);

            setResponsePage(new BibliographyEditPage(Model.of(bibliography)));
        }
    }

    /**
     * A bibliography data view with an edit button.
     */
    private class EditButtonBibliographyDataView extends BibliographyDataView {
        /**
         * Creates a data view.
         *
         * @param dataProvider a data provider
         * @param itemsPerPage items per page
         */
        protected EditButtonBibliographyDataView(IDataProvider<CompositeBibliography> dataProvider, long itemsPerPage) {
            super(dataProvider, itemsPerPage);
        }

        /**
         * Called on select.
         *
         * @param target target that produces an Ajax response
         * @param button a select button
         * @param model  the selected model
         */
        @Override
        protected void onSelect(AjaxRequestTarget target, SelectButton button, IModel<CompositeBibliography> model) {
            BibliographyIndexPage.this.onSelect(target, button, model);
        }

        /**
         * Populates a row of the data view.
         *
         * @param item row item of the data view
         */
        @Override
        protected void populateItem(Item<CompositeBibliography> item) {
            super.populateItem(item);
            item.add(new EditButton(item.getModel()));
        }
    }

    /**
     * A guide link.
     */
    private class GuideLink extends WebMarkupContainer {
        /**
         * Create a guide link.
         */
        public GuideLink() {
            super("guideLink");
        }

        /**
         * Called on component tag.
         *
         * @param tag component tag
         */
        @Override
        protected void onComponentTag(ComponentTag tag) {
            super.onComponentTag(tag);

            ResourceReference guideResourceReference = new PackageResourceReference(EmptyBasePage.class, "assets/guide.pdf");
            CharSequence urlCharSequence = RequestCycle.get().urlFor(guideResourceReference, null);
            String contentString = new StringResourceModel("guidePopoverContent", BibliographyIndexPage.this)
                    .setParameters(new Object[]{urlCharSequence.toString()}).getString();
            tag.put("data-bs-content", contentString);
        }
    }

    /**
     * A button which runs a bibliography edit page to create a new bibliography object.
     */
    private static class NewButton extends Link<Void> {
        /**
         * Creates a button.
         */
        public NewButton() {
            super("new");
        }

        /**
         * Called on button click.
         */
        @Override
        public void onClick() {
            Bibliography bibliography = new Bibliography();
            BibliographyDatum bibliographyDatum = new BibliographyDatum();

            bibliographyDatum.setBibliography(bibliography);
            bibliographyDatum.setPageNumberNeeded(false);
            bibliographyDatum.setSiglumDated(false);
            bibliography.getBibliographyData().add(bibliographyDatum);
            setResponsePage(new BibliographyEditPage(Model.of(bibliography)));
        }
    }

    /**
     * A link which refreshes the composite bibliography table on click.
     */
    private static class RefreshLink extends IndicatingAjaxLink<Void> {
        /**
         * Creates a refresh button.
         */
        public RefreshLink() {
            super("refreshLink");
        }

        /**
         * Called on click.
         *
         * @param target target that produces an Ajax response
         */
        @Override
        public void onClick(AjaxRequestTarget target) {
            BibliographyService bibliographyService = new BibliographyService();
            EntityManager entityManager = bibliographyService.getEntityManager();
            EntityTransaction transaction = null;

            try {
                transaction = entityManager.getTransaction();
                transaction.begin();

                String queryString = "REFRESH MATERIALIZED VIEW CONCURRENTLY composite_bibliography";
                Query query = entityManager.createNativeQuery(queryString);

                query.executeUpdate();
                transaction.commit();
            } catch (RuntimeException e) {
                ExceptionHandler.logException(e);

                if (transaction != null && transaction.isActive()) {
                    transaction.rollback();
                }

                ExceptionHandler.handleException(e);
                throw e;
            }
        }
    }

    /**
     * A select button for all bibliography data entries.
     */
    private class SelectAllButton extends AjaxLink<CompositeBibliography> {
        /**
         * Creates a button.
         */
        public SelectAllButton() {
            super("selectAllButton");
            setEnabled(false);
            setOutputMarkupId(true);
        }

        /**
         * Called on click.
         *
         * @param target target that produces an Ajax response
         */
        @Override
        public void onClick(AjaxRequestTarget target) {
            BibliographyIndexPage.this.onSelectAll(target, this);
        }
    }
}
