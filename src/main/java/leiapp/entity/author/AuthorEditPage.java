package leiapp.entity.author;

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
 * A page containing an author edit form.
 */
@AuthorizeInstantiation({"SIGNED_IN"})
public class AuthorEditPage extends BasePage {
    /**
     * Model of the edited author object.
     */
    private CompoundPropertyModel<Author> model;

    /**
     * Class of the next page.
     */
    private final Class<? extends Page> nextPageClass;

    /**
     * Creates an author edit page.
     */
    public AuthorEditPage() {
        model = new CompoundPropertyModel<>(new Author());
        nextPageClass = null;
    }

    /**
     * Creates an author edit page.
     *
     * @param nextPageClass class of the next page
     */
    public AuthorEditPage(Class<? extends Page> nextPageClass) {
        model = new CompoundPropertyModel<>(new Author());
        this.nextPageClass = nextPageClass;
    }

    /**
     * Creates an author edit page.
     *
     * @param model         model of the edited author object
     * @param nextPageClass class of the next page
     */
    public AuthorEditPage(IModel<Author> model, Class<? extends Page> nextPageClass) {
        this.nextPageClass = nextPageClass;

        if (model != null) {
            Author Author = model.getObject();
            this.model = new CompoundPropertyModel<>(model);
            new AuthorService().refresh(Author);
        }
    }

    /**
     * Called when an author edit page is initialized.
     */
    @Override
    protected void onInitialize() {
        super.onInitialize();

        ModalMessagePanel authorDeleteConfirmPanel;
        authorDeleteConfirmPanel = new AuthorDeleteConfirmPanel(Objects.requireNonNullElse(nextPageClass,
                AuthorIndexPage.class));

        add(authorDeleteConfirmPanel);

        if (new AuthorService().isTransient(model.getObject())) {
            authorDeleteConfirmPanel.setVisible(false);
            add(new TitleLabel(getString("AuthorEditPage.createHeader")));
            add(new Label("header", getString("AuthorEditPage.createHeader")));
        } else {
            add(new TitleLabel(getString("AuthorEditPage.editHeader")));
            add(new Label("header", getString("AuthorEditPage.editHeader")));
        }

        add(new FeedbackPanel());
        add(new AuthorEditForm(model, nextPageClass));
    }
}
