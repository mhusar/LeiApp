package leiapp.entity.author;

import leiapp.auth.WebSession;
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
 * A page containing a part of speech edit form.
 */
@AuthorizeInstantiation({"SIGNED_IN"})
public class AuthorEditPage extends BasePage {
    /**
     * Model of the edited Author object.
     */
    private CompoundPropertyModel<Author> authorModel;

    /**
     * Class of the next page.
     */
    private final Class<? extends Page> nextPageClass;

    /**
     * Creates an author edit page.
     */
    public AuthorEditPage() {
        authorModel = new CompoundPropertyModel<>(new Author());
        nextPageClass = null;
    }

    /**
     * Creates an author edit page.
     *
     * @param nextPageClass class of the next page
     */
    public AuthorEditPage(Class<? extends Page> nextPageClass) {
        authorModel = new CompoundPropertyModel<>(new Author());
        this.nextPageClass = nextPageClass;
    }

    /**
     * Creates an author edit page.
     *
     * @param AuthorModel      model of the edited Author object
     * @param nextPageClass class of the next page
     */
    public AuthorEditPage(IModel<Author> AuthorModel, Class<? extends Page> nextPageClass) {
        this.nextPageClass = nextPageClass;

        if (AuthorModel != null) {
            Author Author = AuthorModel.getObject();
            this.authorModel = new CompoundPropertyModel<>(AuthorModel);
            new AuthorService().refresh(Author);
        }
    }

    /**
     * Called when an author edit page is initialized.
     */
    @Override
    protected void onInitialize() {
        super.onInitialize();

        // check if the session is expired
        WebSession.get().checkSessionExpired();
        ModalMessagePanel authorDeleteConfirmPanel;

        authorDeleteConfirmPanel = new AuthorDeleteConfirmPanel(Objects
                .requireNonNullElse(nextPageClass, AuthorIndexPage.class));

        add(authorDeleteConfirmPanel);

        if (new AuthorService().isTransient(authorModel.getObject())) {
            authorDeleteConfirmPanel.setVisible(false);
            add(new TitleLabel(getString("AuthorEditPage.createHeader")));
            add(new Label("header", getString("AuthorEditPage.createHeader")));
        } else {
            add(new TitleLabel(getString("AuthorEditPage.editHeader")));
            add(new Label("header", getString("AuthorEditPage.editHeader")));
        }

        add(new FeedbackPanel());
        add(new AuthorEditForm(authorModel, nextPageClass));
    }
}
