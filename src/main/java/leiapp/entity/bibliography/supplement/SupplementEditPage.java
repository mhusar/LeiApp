package leiapp.entity.bibliography.supplement;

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
 * A page containing a supplement edit form.
 */
@AuthorizeInstantiation({"SIGNED_IN"})
public class SupplementEditPage extends BasePage {
    /**
     * Model of the edited supplement object.
     */
    private CompoundPropertyModel<Supplement> model;

    /**
     * Class of the next page.
     */
    private final Class<? extends Page> nextPageClass;

    /**
     * Creates a supplement edit page.
     */
    public SupplementEditPage() {
        model = new CompoundPropertyModel<>(new Supplement());
        nextPageClass = null;
    }

    /**
     * Creates a supplement edit page.
     *
     * @param nextPageClass class of the next page
     */
    public SupplementEditPage(Class<? extends Page> nextPageClass) {
        model = new CompoundPropertyModel<>(new Supplement());
        this.nextPageClass = nextPageClass;
    }

    /**
     * Creates a supplement edit page.
     *
     * @param model         model of the edited supplement object
     * @param nextPageClass class of the next page
     */
    public SupplementEditPage(IModel<Supplement> model, Class<? extends Page> nextPageClass) {
        this.nextPageClass = nextPageClass;

        if (model != null) {
            Supplement supplement = model.getObject();
            this.model = new CompoundPropertyModel<>(model);
            new SupplementService().refresh(supplement);
        }
    }

    /**
     * Called when a supplement edit page is initialized.
     */
    @Override
    protected void onInitialize() {
        super.onInitialize();

        ModalMessagePanel supplementDeleteConfirmPanel;

        supplementDeleteConfirmPanel = new SupplementDeleteConfirmPanel(Objects
                .requireNonNullElse(nextPageClass, SupplementIndexPage.class));

        add(supplementDeleteConfirmPanel);

        if (new SupplementService().isTransient(model.getObject())) {
            supplementDeleteConfirmPanel.setVisible(false);
            add(new TitleLabel(getString("SupplementEditPage.createHeader")));
            add(new Label("header", getString("SupplementEditPage.createHeader")));
        } else {
            add(new TitleLabel(getString("SupplementEditPage.editHeader")));
            add(new Label("header", getString("SupplementEditPage.editHeader")));
        }

        add(new FeedbackPanel());
        add(new SupplementEditForm(model, nextPageClass));
    }
}
