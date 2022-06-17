package leiapp.entity.geography;

import leiapp.ui.label.TitleLabel;
import leiapp.ui.page.BasePage;
import leiapp.ui.table.*;
import org.apache.wicket.ajax.AjaxRequestTarget;
import org.apache.wicket.ajax.markup.html.AjaxLink;
import org.apache.wicket.authorization.Action;
import org.apache.wicket.authroles.authorization.strategies.role.annotations.AuthorizeAction;
import org.apache.wicket.extensions.markup.html.repeater.data.table.IColumn;
import org.apache.wicket.extensions.markup.html.repeater.data.table.NavigatorLabel;
import org.apache.wicket.extensions.markup.html.repeater.data.table.PropertyColumn;
import org.apache.wicket.extensions.markup.html.repeater.util.SortParam;
import org.apache.wicket.markup.html.WebMarkupContainer;
import org.apache.wicket.markup.html.basic.Label;
import org.apache.wicket.model.CompoundPropertyModel;
import org.apache.wicket.model.IModel;
import org.apache.wicket.model.Model;
import org.apache.wicket.model.StringResourceModel;

import java.util.ArrayList;
import java.util.List;

/**
 * An edit page for Wikidata entities.
 */
@AuthorizeAction(action = Action.RENDER, roles = {"SIGNED_IN"})
public class WikidataEntityEditPage extends BasePage {
    /**
     * Model of parent language geography object.
     */
    private final IModel<LangGeo> model;

    /**
     * Creates a Wikidata entity edit page.
     */
    private WikidataEntityEditPage() {
        model = null;
    }

    /**
     * Creates a Wikidata entity edit page.
     *
     * @param model model of parent language geography object
     */
    public WikidataEntityEditPage(IModel<LangGeo> model) {
        this.model = model;
        WikidataEntityDataProvider dataProvider = new WikidataEntityDataProvider(model,
                new SortParam<>("qid", true));
        GenericDataTable<WikidataEntity> dataTable = new GenericDataTable<>("wikidataEntityDataTable", getColumns(),
                dataProvider);

        WebMarkupContainer container = new ControlsContainer(dataTable);
        NavigatorLabel navigatorLabel = new NavigatorLabel("navigatorLabel", dataTable);
        PagingNavigator pagingNavigator = new PagingNavigator("pagingNavigator", dataTable, container);
        PagingNavigatorFormPanel<WikidataEntity> navigatorFormPanel = new PagingNavigatorFormPanel<>(dataTable,
                container);
        String languageName = String.format("<b>%s</b>", model.getObject().getLanguageName());

        add(new Label("header", new StringResourceModel("WikidataEntityEditPage.header", this, model)
                .setParameters(languageName)).setEscapeModelStrings(false));
        add(new WikidataEntityDeleteConfirmPanel(dataTable, container));
        add(new WikidataEntityEditPanel(dataTable, container));
        add(new FilterPropertyChoicePanel<>(dataTable, container));
        add(new NewButton());
        container.add(navigatorFormPanel);
        container.add(navigatorLabel);
        container.add(pagingNavigator);
        add(container.setOutputMarkupId(true));
        add(dataTable);
    }

    /**
     * Returns the list of columns of the data table.
     *
     * @return A list of columns.
     */
    private List<IColumn<WikidataEntity, String>> getColumns() {
        List<IColumn<WikidataEntity, String>> columns = new ArrayList<>();

        columns.add(new PropertyColumn<>(Model.of(getString("WikidataEntity.qid")), "qid", "qid"));
        columns.add(new PropertyColumn<>(Model.of(getString("WikidataEntity.label")), "label", "label"));
        columns.add(new PropertyColumn<>(Model.of(getString("WikidataEntity.wikidataClass")), "wikidataClass",
                "wikidataClass"));
        columns.add(new WikidataEntityActionPanelColumn(Model.of("")));

        return columns;
    }

    /**
     * Called when a Wikidata entity edit page is initialized.
     */
    @Override
    protected void onInitialize() {
        super.onInitialize();
        add(new TitleLabel(getString("WikidataEntityEditPage.header")));
    }

    /**
     * A button which runs a Wikidata entity edit form to create a new Wikidata entity.
     */
    private class NewButton extends AjaxLink<Void> {
        /**
         * Creates a button.
         */
        public NewButton() {
            super("new");
        }

        /**
         * Called on button click.
         *
         * @param target target that produces an Ajax response
         */
        @Override
        public void onClick(AjaxRequestTarget target) {
            LangGeo langGeo = WikidataEntityEditPage.this.model.getObject();
            WikidataEntity wikidataEntity = new WikidataEntity();

            LangGeo initializedLangGeo = new LangGeoService().initialize(langGeo.getId());
            initializedLangGeo.getWikidataEntities().add(wikidataEntity);
            wikidataEntity.setLangGeo(initializedLangGeo);

            CompoundPropertyModel<WikidataEntity> model = new CompoundPropertyModel<>(wikidataEntity);
            WikidataEntityEditPanel wikidataEntityEditPanel = (WikidataEntityEditPanel) getPage()
                    .get("wikidataEntityEditPanel");
            wikidataEntityEditPanel.show(target, model);
        }
    }
}
