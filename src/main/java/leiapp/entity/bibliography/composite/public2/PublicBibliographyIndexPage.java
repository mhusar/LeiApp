package leiapp.entity.bibliography.composite.public2;

import leiapp.ui.label.TitleLabel;
import leiapp.ui.page.EmptyBasePage;
import leiapp.ui.panel.FeedbackPanel;
import leiapp.ui.panel.NoRecordsPanel;
import leiapp.ui.table.PagingNavigator;
import org.apache.wicket.Session;
import org.apache.wicket.ajax.AjaxRequestTarget;
import org.apache.wicket.ajax.markup.html.AjaxLink;
import org.apache.wicket.authroles.authorization.strategies.role.annotations.AuthorizeInstantiation;
import org.apache.wicket.behavior.Behavior;
import org.apache.wicket.extensions.markup.html.repeater.data.table.NavigatorLabel;
import org.apache.wicket.extensions.markup.html.repeater.util.SortParam;
import org.apache.wicket.markup.ComponentTag;
import org.apache.wicket.markup.head.IHeaderResponse;
import org.apache.wicket.markup.head.OnDomReadyHeaderItem;
import org.apache.wicket.markup.html.WebMarkupContainer;
import org.apache.wicket.markup.html.basic.Label;
import org.apache.wicket.markup.html.form.Form;
import org.apache.wicket.markup.html.form.TextField;
import org.apache.wicket.markup.html.image.Image;
import org.apache.wicket.model.CompoundPropertyModel;
import org.apache.wicket.model.Model;
import org.apache.wicket.model.StringResourceModel;
import org.apache.wicket.request.cycle.RequestCycle;
import org.apache.wicket.request.resource.PackageResourceReference;
import org.apache.wicket.request.resource.ResourceReference;

import java.time.Instant;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.FormatStyle;
import java.time.temporal.ChronoUnit;
import java.util.*;

/**
 * An index page that lists all available bibliography entries in a data table.
 */
@AuthorizeInstantiation({"SIGNED_IN"})
public class PublicBibliographyIndexPage extends EmptyBasePage {
    /**
     * A guide link.
     */
    private final WebMarkupContainer guideLink;

    /**
     * A data provider.
     */
    private final PublicBibliographyDataProvider dataProvider;

    /**
     * A form used for filtering the data table.
     */
    private final Form<PublicCompositeBibliography2> form;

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
        TextField<String> datingStringTextField = new TextField<>("datingString");
        TextField<String> siglumTextField = new TextField<>("siglum");
        TextField<String> sourceSiglumTextField = new TextField<>("sourceSiglum");
        TextField<String> langGeoStringTextField = new TextField<>("langGeoString");
        List<SortParam<String>> sortParams = new ArrayList<>();

        filterTextFields.add(datingStringTextField);
        filterTextFields.add(siglumTextField);
        filterTextFields.add(sourceSiglumTextField);
        filterTextFields.add(langGeoStringTextField);

        sortParams.add(new SortParam<>("datingOrderString", true));
        sortParams.add(new SortParam<>("siglum", true));
        sortParams.add(new SortParam<>("sourceSiglum", true));
        sortParams.add(new SortParam<>("langGeoString", true));

        dataProvider = new PublicBibliographyDataProvider(sortParams);
        PublicBibliographyDataView dataView = new PublicBibliographyDataView(dataProvider, 12);
        WebMarkupContainer container = new WebMarkupContainer("container");
        form = new Form<>("form");
        navigationContainer = new WebMarkupContainer("navigationContainer");
        NavigatorLabel navigatorLabel = new NavigatorLabel("navigatorLabel", dataView);
        PagingNavigator pagingNavigator = new PagingNavigator("pagingNavigator", dataView, navigationContainer);
        guideLink = new GuideLink();
        GuideImage guideImage = new GuideImage();

        guideLink.add(guideImage);
        add(guideLink.setOutputMarkupId(true));
        add(new LetteringImage());
        add(new MailImage());
        add(new FeedbackPanel());
        add(new Label("lastModified", new StringResourceModel("PublicBibliographyIndexPage.lastModified")
                .setParameters(Model.of(getDateString()))));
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
        container.add(new NoRecordsPanel(dataProvider, 5).setOutputMarkupId(true));
        container.add(new PublicDescriptionOffCanvasPanel());
        form.add(container.setOutputMarkupId(true));
    }

    /**
     * Called when a bibliography index page is configured.
     */
    @Override
    protected void onConfigure() {
        super.onConfigure();
        form.setDefaultModel(new CompoundPropertyModel<>(new PublicCompositeBibliography2()));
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
     * Returns a localized date string.
     *
     * @return A date string.
     */
    private String getDateString() {
        Instant instant = Instant.now().truncatedTo(ChronoUnit.DAYS);
        LocalDateTime localDateTime = instant.atZone(TimeZone.getDefault().toZoneId()).toLocalDate().atStartOfDay();
        String language = Session.get().getLocale().getLanguage();
        DateTimeFormatter formatter;

        if (language.equals(Locale.ITALIAN.getLanguage())) {
            formatter = DateTimeFormatter.ofLocalizedDateTime(FormatStyle.LONG, FormatStyle.SHORT)
                    .withLocale(Locale.ITALIAN).withZone(TimeZone.getDefault().toZoneId());
        } else {
            formatter = DateTimeFormatter.ofLocalizedDateTime(FormatStyle.LONG, FormatStyle.SHORT)
                    .withLocale(Locale.ENGLISH).withZone(TimeZone.getDefault().toZoneId());
        }

        return formatter.format(localDateTime);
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
                    if (behavior instanceof PublicFilterUpdatingBehavior) {
                        ((PublicFilterUpdatingBehavior) behavior).onUpdate(target);
                    }
                }
            }
        }
    }

    /**
     * A filter updating behavior for form components.
     */
    private class CompositeFilterUpdatingBehavior extends PublicFilterUpdatingBehavior {
        /**
         * Creates a behavior.
         *
         * @param dataView a data view
         */
        public CompositeFilterUpdatingBehavior(PublicBibliographyDataView dataView) {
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

    /**
     * A guide image.
     */
    private static class GuideImage extends Image {
        /**
         * Creates a guide image.
         */
        protected GuideImage() {
            super("guide");
        }

        /**
         * Returns an image resource reference.
         *
         * @return An image resource reference.
         */
        @Override
        protected ResourceReference getImageResourceReference() {
            return new PackageResourceReference(EmptyBasePage.class, "images/guide_icon.svg");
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
            String contentString = new StringResourceModel("guidePopoverContent", PublicBibliographyIndexPage.this)
                    .setParameters(new Object[]{urlCharSequence.toString()}).getString();
            tag.put("data-bs-content", contentString);
        }
    }

    /**
     * A lettering image.
     */
    private static class LetteringImage extends Image {
        /**
         * Creates a lettering image.
         */
        protected LetteringImage() {
            super("lettering");
        }

        /**
         * Returns an image resource reference.
         *
         * @return An image resource reference.
         */
        @Override
        protected ResourceReference getImageResourceReference() {
            return new PackageResourceReference(EmptyBasePage.class, "images/lei_lettering.svg");
        }
    }

    /**
     * A mail image.
     */
    private static class MailImage extends Image {
        /**
         * Creates a mail image.
         */
        protected MailImage() {
            super("mail");
        }

        /**
         * Returns an image resource reference.
         *
         * @return An image resource reference.
         */
        @Override
        protected ResourceReference getImageResourceReference() {
            return new PackageResourceReference(EmptyBasePage.class, "images/mail_icon.svg");
        }
    }
}
