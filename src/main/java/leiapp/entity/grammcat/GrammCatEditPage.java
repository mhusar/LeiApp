package leiapp.entity.grammcat;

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
 * A page containing a grammatical category edit form.
 */
@AuthorizeInstantiation({"SIGNED_IN"})
public class GrammCatEditPage extends BasePage {
    /**
     * Model of the edited grammatical category object.
     */
    private CompoundPropertyModel<GrammCat> model;

    /**
     * Class of the next page.
     */
    private final Class<? extends Page> nextPageClass;

    /**
     * Creates a grammatical category edit page.
     */
    public GrammCatEditPage() {
        model = new CompoundPropertyModel<>(new GrammCat());
        nextPageClass = null;
    }

    /**
     * Creates a grammatical category edit page.
     *
     * @param nextPageClass class of the next page
     */
    public GrammCatEditPage(Class<? extends Page> nextPageClass) {
        model = new CompoundPropertyModel<>(new GrammCat());
        this.nextPageClass = nextPageClass;
    }

    /**
     * Creates a grammatical category edit page.
     *
     * @param model         model of the edited grammatical category object
     * @param nextPageClass class of the next page
     */
    public GrammCatEditPage(IModel<GrammCat> model, Class<? extends Page> nextPageClass) {
        this.nextPageClass = nextPageClass;

        if (model != null) {
            GrammCat GrammCat = model.getObject();
            this.model = new CompoundPropertyModel<>(model);
            new GrammCatService().refresh(GrammCat);
        }
    }

    /**
     * Called when a grammatical category edit page is initialized.
     */
    @Override
    protected void onInitialize() {
        super.onInitialize();

        ModalMessagePanel grammCatDeleteConfirmPanel;

        grammCatDeleteConfirmPanel = new GrammCatDeleteConfirmPanel(Objects
                .requireNonNullElse(nextPageClass, GrammCatIndexPage.class));

        add(grammCatDeleteConfirmPanel);

        if (new GrammCatService().isTransient(model.getObject())) {
            grammCatDeleteConfirmPanel.setVisible(false);
            add(new TitleLabel(getString("GrammCatEditPage.createHeader")));
            add(new Label("header", getString("GrammCatEditPage.createHeader")));
        } else {
            add(new TitleLabel(getString("GrammCatEditPage.editHeader")));
            add(new Label("header", getString("GrammCatEditPage.editHeader")));
        }

        add(new FeedbackPanel());
        add(new GrammCatEditForm(model, nextPageClass));
    }
}
