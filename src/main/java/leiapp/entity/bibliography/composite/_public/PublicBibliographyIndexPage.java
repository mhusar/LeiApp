package leiapp.entity.bibliography.composite._public;

import leiapp.entity.bibliography.BibliographyType;
import leiapp.ui.label.TitleLabel;
import leiapp.ui.page.EmptyBasePage;
import leiapp.ui.panel.FeedbackPanel;
import leiapp.ui.table.PagingNavigator;
import org.apache.wicket.ajax.AjaxRequestTarget;
import org.apache.wicket.ajax.markup.html.AjaxLink;
import org.apache.wicket.behavior.Behavior;
import org.apache.wicket.extensions.markup.html.repeater.data.table.NavigatorLabel;
import org.apache.wicket.extensions.markup.html.repeater.util.SortParam;
import org.apache.wicket.markup.html.WebMarkupContainer;
import org.apache.wicket.markup.html.form.DropDownChoice;
import org.apache.wicket.markup.html.form.EnumChoiceRenderer;
import org.apache.wicket.markup.html.form.Form;
import org.apache.wicket.markup.html.form.TextField;
import org.apache.wicket.model.CompoundPropertyModel;
import org.apache.wicket.model.Model;
import org.apache.wicket.model.util.ListModel;

import java.util.*;

/**
 * An index page that lists all available bibliography entries in a data table.
 */
public class PublicBibliographyIndexPage extends EmptyBasePage {
    /**
     * A data provider.
     */
    private final BibliographyDataProvider dataProvider;

    /**
     * A form used for filtering the data table.
     */
    private final Form<PublicCompositeBibliography> form;

    /**
     * A container for navigation elements.
     */
    private final WebMarkupContainer navigationContainer;

    /**
     * All text fields used to filter bibliography objects.
     */
    private final List<TextField<String>> filterTextFields = new ArrayList<>();

    /**
     * Creates a bibliography index page.
     */
    public PublicBibliographyIndexPage() {
        List<BibliographyType.Type> types = new ArrayList<>(Arrays.asList(BibliographyType.Type.values()));
        DropDownChoice<BibliographyType.Type> typeDropDownChoice = new DropDownChoice<>("type",
                Model.of(BibliographyType.Type.NONE), new ListModel<>(types), new EnumChoiceRenderer<>());
        TextField<String> datingStringTextField = new TextField<>("datingString");
        TextField<String> siglumTextField = new TextField<>("siglum");
        TextField<String> sourceSiglumTextField = new TextField<>("sourceSiglum");
        TextField<String> langGeoStringTextField = new TextField<>("langGeoString");
        List<SortParam<String>> sortParams = new ArrayList<>();

        filterTextFields.add(siglumTextField);
        filterTextFields.add(datingStringTextField);
        filterTextFields.add(sourceSiglumTextField);
        filterTextFields.add(langGeoStringTextField);

        sortParams.add(new SortParam<>("type", true));
        sortParams.add(new SortParam<>("datingOrderString", true));
        sortParams.add(new SortParam<>("siglum", true));
        sortParams.add(new SortParam<>("sourceSiglum", true));
        sortParams.add(new SortParam<>("langGeoString", true));

        dataProvider = new BibliographyDataProvider(sortParams);
        BibliographyDataView dataView = new BibliographyDataView(dataProvider, 12);
        WebMarkupContainer container = new WebMarkupContainer("container");
        form = new Form<>("form");
        navigationContainer = new WebMarkupContainer("navigationContainer");
        NavigatorLabel navigatorLabel = new NavigatorLabel("navigatorLabel", dataView);
        PagingNavigator pagingNavigator = new PagingNavigator("pagingNavigator", dataView, navigationContainer);

        add(new FeedbackPanel());
        form.add(typeDropDownChoice.add(new CompositeFilterUpdatingBehavior(dataView)));
        form.add(datingStringTextField.add(new CompositeFilterUpdatingBehavior(dataView)));
        form.add(siglumTextField.add(new CompositeFilterUpdatingBehavior(dataView)));
        form.add(sourceSiglumTextField.add(new CompositeFilterUpdatingBehavior(dataView)));
        form.add(langGeoStringTextField.add(new CompositeFilterUpdatingBehavior(dataView)));
        form.add(new ClearAllButton());
        add(form);
        navigationContainer.add(pagingNavigator);
        navigationContainer.add(navigatorLabel);
        form.add(navigationContainer.setOutputMarkupId(true));
        container.add(dataView);
        container.add(new DescriptionOffCanvasPanel());
        form.add(container.setOutputMarkupId(true));
    }

    /**
     * Called when a bibliography index page is configured.
     */
    @Override
    protected void onConfigure() {
        super.onConfigure();
        form.setDefaultModel(new CompoundPropertyModel<>(new PublicCompositeBibliography()));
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
        add(new TitleLabel(getString("PublicBibliographyIndexPage.header")));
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
