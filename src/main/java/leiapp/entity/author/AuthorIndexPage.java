package leiapp.entity.author;

import leiapp.auth.WebSession;
import leiapp.util.Pair;
import leiapp.data.GenericDataProvider;
import leiapp.ui.table.FilterPropertyChoiceBuilder;
import leiapp.ui.table.FilterUpdatingBehavior;
import leiapp.ui.table.GenericDataTable;
import leiapp.ui.table.TextFilterColumn;
import leiapp.ui.label.TitleLabel;
import leiapp.ui.page.IndexBasePage;
import leiapp.ui.panel.FeedbackPanel;
import org.apache.wicket.authroles.authorization.strategies.role.annotations.AuthorizeInstantiation;
import org.apache.wicket.extensions.markup.html.repeater.data.table.IColumn;
import org.apache.wicket.extensions.markup.html.repeater.data.table.filter.FilterForm;
import org.apache.wicket.extensions.markup.html.repeater.util.SortParam;
import org.apache.wicket.markup.html.WebMarkupContainer;
import org.apache.wicket.markup.html.form.DropDownChoice;
import org.apache.wicket.markup.html.form.TextField;
import org.apache.wicket.markup.html.link.Link;
import org.apache.wicket.markup.html.panel.Fragment;
import org.apache.wicket.model.Model;

import java.util.ArrayList;
import java.util.List;

/**
 * An index page that lists all available authors in a data table.
 */
@AuthorizeInstantiation({"SIGNED_IN"})
public class AuthorIndexPage extends IndexBasePage {
    /**
     * True if the filter form shall be enabled.
     */
    private static final Boolean FILTER_FORM_ENABLED = false;

    /**
     * Creates an author index page.
     */
    public AuthorIndexPage() {
        GenericDataProvider<Author> dataProvider = new GenericDataProvider<>(Author.class,
                new SortParam<>("firstName", true));
        FilterForm<Author> filterForm = new FilterForm<>("filterForm", dataProvider);
        TextField<String> filterTextField = new TextField<>("filterTextField", Model.of(""));
        DropDownChoice<Pair<String, String>> filterPropertyChoice = FilterPropertyChoiceBuilder
                .fromColumns(getColumns());
        WebMarkupContainer container = new WebMarkupContainer("container");
        Fragment fragment;
        GenericDataTable<Author> dataTable;

        // check if the session is expired
        WebSession.get().checkSessionExpired();

        if (FILTER_FORM_ENABLED) {
            fragment = new Fragment("fragment", "withFilterForm", this);
            dataTable = new GenericDataTable<>("authorDataTable", getColumns(), dataProvider, filterForm);

            filterForm.add(dataTable);
            fragment.add(filterForm);
        } else {
            fragment = new Fragment("fragment", "withoutFilterForm", this);
            dataTable = new GenericDataTable<>("authorDataTable", getColumns(), dataProvider);

            fragment.add(dataTable);
        }

        filterTextField.add(new FilterUpdatingBehavior<>(filterTextField, filterPropertyChoice, dataTable,
                dataProvider));
        filterPropertyChoice.add(new FilterUpdatingBehavior<>(filterTextField, filterPropertyChoice, dataTable,
                dataProvider));

        add(filterTextField);
        add(filterPropertyChoice);
        add(new AuthorDeleteConfirmPanel(dataTable));
        add(new FeedbackPanel());
        add(new NewButton());
        add(new BatchProcessingButton());
        add(container);
        container.add(fragment);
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

        columns.add(new TextFilterColumn<Author, Author, String>(Model.of(getString("Author.firstName")),
                "firstName", "firstName"));
        columns.add(new TextFilterColumn<Author, Author, String>(Model.of(getString("Author.lastName")),
                "lastName", "lastName"));
        columns.add(new TextFilterColumn<Author, Author, String>(Model.of(getString("Author.fullName")),
                "fullName", "fullName"));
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
            setResponsePage(new AuthorEditPage(getPage().getPageClass()));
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
