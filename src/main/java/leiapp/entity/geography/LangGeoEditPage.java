package leiapp.entity.geography;

import leiapp.ui.label.TitleLabel;
import leiapp.ui.page.BasePage;
import leiapp.ui.panel.FeedbackPanel;
import leiapp.ui.panel.ModalMessagePanel;
import org.apache.wicket.Page;
import org.apache.wicket.authroles.authorization.strategies.role.annotations.AuthorizeInstantiation;
import org.apache.wicket.markup.html.basic.Label;
import org.apache.wicket.model.CompoundPropertyModel;
import org.apache.wicket.model.IModel;

import java.util.Objects;

/**
 * A page containing a language geography edit form.
 */
@AuthorizeInstantiation({"SIGNED_IN"})
public class LangGeoEditPage extends BasePage {
    /**
     * Model of the edited language geography object.
     */
    private CompoundPropertyModel<LanguageGeography> model;

    /**
     * Class of the next page.
     */
    private final Class<? extends Page> nextPageClass;

    /**
     * Creates an language geography edit page.
     */
    public LangGeoEditPage() {
        model = new CompoundPropertyModel<>(new LanguageGeography());
        nextPageClass = null;
    }

    /**
     * Creates an language geography edit page.
     *
     * @param nextPageClass class of the next page
     */
    public LangGeoEditPage(Class<? extends Page> nextPageClass) {
        model = new CompoundPropertyModel<>(new LanguageGeography());
        this.nextPageClass = nextPageClass;
    }

    /**
     * Creates an language geography edit page.
     *
     * @param model         model of the edited language geography object
     * @param nextPageClass class of the next page
     */
    public LangGeoEditPage(IModel<LanguageGeography> model, Class<? extends Page> nextPageClass) {
        this.nextPageClass = nextPageClass;

        if (model != null) {
            LanguageGeography langGeo = model.getObject();
            this.model = new CompoundPropertyModel<>(model);
            new LanguageGeographyService().refresh(langGeo);
        }
    }

    /**
     * Called when a language geography edit page is initialized.
     */
    @Override
    protected void onInitialize() {
        super.onInitialize();

        ModalMessagePanel langGeoDeleteConfirmPanel;
        langGeoDeleteConfirmPanel = new LangGeoDeleteConfirmPanel(Objects.requireNonNullElse(nextPageClass,
                LangGeoIndexPage.class));

        add(langGeoDeleteConfirmPanel);

        if (new LanguageGeographyService().isTransient(model.getObject())) {
            langGeoDeleteConfirmPanel.setVisible(false);
            add(new TitleLabel(getString("LangGeoEditPage.createHeader")));
            add(new Label("header", getString("LangGeoEditPage.createHeader")));
        } else {
            add(new TitleLabel(getString("LangGeoEditPage.editHeader")));
            add(new Label("header", getString("LangGeoEditPage.editHeader")));
        }

        add(new FeedbackPanel());
        add(new LangGeoEditForm(model, nextPageClass));
    }
}
