package leiapp.entity.author;

import leiapp.data.GenericDataProvider;
import leiapp.ui.label.TitleLabel;
import leiapp.ui.page.IndexBasePage;
import leiapp.ui.panel.FeedbackPanel;
import leiapp.ui.table.FilterPropertyChoicePanel;
import leiapp.ui.table.GenericDataTable;
import org.apache.wicket.authroles.authorization.strategies.role.annotations.AuthorizeInstantiation;
import org.apache.wicket.extensions.markup.html.repeater.data.table.IColumn;
import org.apache.wicket.extensions.markup.html.repeater.data.table.PropertyColumn;
import org.apache.wicket.extensions.markup.html.repeater.util.SortParam;
import org.apache.wicket.markup.html.WebMarkupContainer;
import org.apache.wicket.markup.html.link.Link;
import org.apache.wicket.model.Model;

import java.util.ArrayList;
import java.util.List;

/**
 * An index page that lists all available authors in a data table.
 */
@AuthorizeInstantiation({"SIGNED_IN"})
public class AuthorIndexPage extends IndexBasePage {
    /**
     * Creates an author index page.
     */
    public AuthorIndexPage() {
        GenericDataProvider<Author> dataProvider = new GenericDataProvider<>(Author.class,
                new SortParam<>("firstName", true));
        WebMarkupContainer container = new WebMarkupContainer("container");
        GenericDataTable<Author> dataTable = new GenericDataTable<>("authorDataTable", getColumns(), dataProvider);

        add(new AuthorDeleteConfirmPanel(dataTable));
        add(new FilterPropertyChoicePanel<>(dataTable));
        add(new FeedbackPanel());
        add(new NewButton());
        add(new BatchProcessingButton());
        add(container);
        container.add(dataTable);
    }

    /**
     * Called when an author index page is initialized.
     */
    @Override
    protected void onInitialize() {
        super.onInitialize();
        add(new TitleLabel(getString("AuthorIndexPage.header")));
    }

    /**
     * Returns the list of columns of the data table.
     *
     * @return A list of columns.
     */
    private List<IColumn<Author, String>> getColumns() {
        List<IColumn<Author, String>> columns = new ArrayList<>();

        columns.add(new PropertyColumn<>(Model.of(getString("Author.firstName")),
                "firstName", "firstName"));
        columns.add(new PropertyColumn<>(Model.of(getString("Author.lastName")),
                "lastName", "lastName"));
        columns.add(new PropertyColumn<>(Model.of(getString("Author.label")),
                "label", "label"));
        columns.add(new PropertyColumn<>(Model.of(getString("Author.dateOfBirth")),
                "dateOfBirth", "dateOfBirth"));
        columns.add(new PropertyColumn<>(Model.of(getString("Author.dateOfDeath")),
                "dateOfDeath", "dateOfDeath"));
        columns.add(new AuthorActionPanelColumn(Model.of("")));

        return columns;
    }

    /**
     * A button which runs an author edit form to create a new author.
     */
    private static class NewButton extends Link<Void> {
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
        public void onClick() {
            setResponsePage(new AuthorEditPage(AuthorIndexPage.class));
        }
    }

    /**
     * A button which runs an author edit form to create new parts of speech.
     */
    private static class BatchProcessingButton extends Link<Void> {
        /**
         * Creates a batch processing button.
         */
        public BatchProcessingButton() {
            super("batchProcessing");
        }

        /**
         * Called on button click.
         */
        @Override
        public void onClick() {
            setResponsePage(new AuthorEditPage());
        }
    }
}
