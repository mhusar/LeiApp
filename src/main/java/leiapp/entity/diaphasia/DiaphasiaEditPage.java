package leiapp.entity.diaphasia;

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
 * A page containing a diaphasia edit form.
 */
@AuthorizeInstantiation({"SIGNED_IN"})
public class DiaphasiaEditPage extends BasePage {
    /**
     * Model of the edited diaphasia object.
     */
    private CompoundPropertyModel<Diaphasia> diaphasiaModel;

    /**
     * Class of the next page.
     */
    private final Class<? extends Page> nextPageClass;

    /**
     * Creates a diaphasia edit page.
     */
    public DiaphasiaEditPage() {
        diaphasiaModel = new CompoundPropertyModel<>(new Diaphasia());
        nextPageClass = null;
    }

    /**
     * Creates a diaphasia edit page.
     *
     * @param nextPageClass class of the next page
     */
    public DiaphasiaEditPage(Class<? extends Page> nextPageClass) {
        diaphasiaModel = new CompoundPropertyModel<>(new Diaphasia());
        this.nextPageClass = nextPageClass;
    }

    /**
     * Creates a diaphasia edit page.
     *
     * @param diaphasiaModel model of the edited diaphasia object
     * @param nextPageClass class of the next page
     */
    public DiaphasiaEditPage(IModel<Diaphasia> diaphasiaModel, Class<? extends Page> nextPageClass) {
        this.nextPageClass = nextPageClass;

        if (diaphasiaModel != null) {
            Diaphasia Diaphasia = diaphasiaModel.getObject();
            this.diaphasiaModel = new CompoundPropertyModel<>(diaphasiaModel);
            new DiaphasiaService().refresh(Diaphasia);
        }
    }

    /**
     * Called when a diaphasia edit page is initialized.
     */
    @Override
    protected void onInitialize() {
        super.onInitialize();

        ModalMessagePanel diaphasiaDeleteConfirmPanel;

        diaphasiaDeleteConfirmPanel = new DiaphasiaDeleteConfirmPanel(Objects
                .requireNonNullElse(nextPageClass, DiaphasiaIndexPage.class));

        add(diaphasiaDeleteConfirmPanel);

        if (new DiaphasiaService().isTransient(diaphasiaModel.getObject())) {
            diaphasiaDeleteConfirmPanel.setVisible(false);
            add(new TitleLabel(getString("DiaphasiaEditPage.createHeader")));
            add(new Label("header", getString("DiaphasiaEditPage.createHeader")));
        } else {
            add(new TitleLabel(getString("DiaphasiaEditPage.editHeader")));
            add(new Label("header", getString("DiaphasiaEditPage.editHeader")));
        }

        add(new FeedbackPanel());
        add(new DiaphasiaEditForm(diaphasiaModel, nextPageClass));
    }
}
