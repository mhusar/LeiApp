package leiapp.entity.author;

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
 * An edit page for author names.
 */
@AuthorizeAction(action = Action.RENDER, roles = {"SIGNED_IN"})
public class AuthorNameEditPage extends BasePage {
    /**
     * Model of parent author.
     */
    private IModel<Author> authorModel;

    /**
     * Creates an author name edit page.
     */
    private AuthorNameEditPage() {
    }

    /**
     * Creates an author name edit page.
     *
     * @param authorModel an author model
     */
    public AuthorNameEditPage(IModel<Author> authorModel) {
        this.authorModel = authorModel;
        AuthorNameDataProvider dataProvider = new AuthorNameDataProvider(authorModel,
                new SortParam<>("firstName", true));
        GenericDataTable<AuthorName> dataTable = new GenericDataTable<>("authorNameDataTable", getColumns(),
                dataProvider);

        WebMarkupContainer container = new ControlsContainer(dataTable);
        NavigatorLabel navigatorLabel = new NavigatorLabel("navigatorLabel", dataTable);
        PagingNavigator pagingNavigator = new PagingNavigator("pagingNavigator", dataTable, container);
        PagingNavigatorFormPanel<AuthorName> navigatorFormPanel = new PagingNavigatorFormPanel<>(dataTable, container);
        String authorLabel = String.format("<b>%s</b>", authorModel.getObject().getLabel());

        add(new Label("header", new StringResourceModel("AuthorNameEditPage.header", this, authorModel)
                .setParameters(authorLabel)).setEscapeModelStrings(false));
        add(new AuthorNameDeleteConfirmPanel(dataTable, container));
        add(new AuthorNameEditPanel(dataTable, container));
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
    private List<IColumn<AuthorName, String>> getColumns() {
        List<IColumn<AuthorName, String>> columns = new ArrayList<>();

        columns.add(new PropertyColumn<>(Model.of(getString("AuthorName.firstName")), "firstName", "firstName"));
        columns.add(new PropertyColumn<>(Model.of(getString("AuthorName.lastName")), "lastName", "lastName"));
        columns.add(new AuthorNameActionPanelColumn(Model.of("")));

        return columns;
    }

    /**
     * Called when an author name edit page is initialized.
     */
    @Override
    protected void onInitialize() {
        super.onInitialize();
        add(new TitleLabel(getString("AuthorNameEditPage.header")));
    }

    /**
     * A button which runs an author edit form to create a new author.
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
         */
        @Override
        public void onClick(AjaxRequestTarget target) {
            Author author = AuthorNameEditPage.this.authorModel.getObject();
            AuthorName authorName = new AuthorName();

            Author initializedAuthor = new AuthorService().initialize(author.getId());
            initializedAuthor.getAuthorNames().add(authorName);
            authorName.setAuthor(initializedAuthor);

            CompoundPropertyModel<AuthorName> model = new CompoundPropertyModel<>(authorName);
            AuthorNameEditPanel authorNameEditPanel = (AuthorNameEditPanel) getPage().get("authorNameEditPanel");
            authorNameEditPanel.show(target, model);
        }
    }
}
