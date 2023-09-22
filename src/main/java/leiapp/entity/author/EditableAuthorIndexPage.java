package leiapp.entity.author;

import leiapp.data.SortableDataProvider;
import leiapp.ui.label.TitleLabel;
import leiapp.ui.page.BasePage;
import leiapp.ui.panel.FeedbackPanel;
import leiapp.ui.panel.HeaderPanel;
import leiapp.ui.table.FilterPropertyChoicePanel;
import leiapp.ui.table.GenericDataTable;
import leiapp.ui.table.PagingNavigator;
import leiapp.ui.table.PagingNavigatorFormPanel;
import org.apache.wicket.ajax.AjaxRequestTarget;
import org.apache.wicket.extensions.markup.html.repeater.data.table.IColumn;
import org.apache.wicket.extensions.markup.html.repeater.data.table.NavigatorLabel;
import org.apache.wicket.extensions.markup.html.repeater.util.SortParam;
import org.apache.wicket.markup.html.WebMarkupContainer;
import org.apache.wicket.markup.html.link.Link;
import org.apache.wicket.model.IModel;
import org.apache.wicket.model.ResourceModel;

import java.util.ArrayList;
import java.util.List;

/**
 * An editable index page that lists all available authors in a data table.
 */
public class EditableAuthorIndexPage extends BasePage {
    /**
     * An author service for data access.
     */
    private static AuthorService authorService;

    /**
     * A data table.
     */
    private final GenericDataTable<Author> dataTable;

    /**
     * Creates an editable author index page.
     */
    public EditableAuthorIndexPage() {
        SortableDataProvider<Author> dataProvider = new SortableDataProvider<>(Author.class,
                new SortParam<>("firstName", true));
        dataTable = new GenericDataTable<>("authorDataTable", getColumns(), dataProvider);
        authorService = new AuthorService();

        WebMarkupContainer container = new WebMarkupContainer("container");
        NavigatorLabel navigatorLabel = new NavigatorLabel("navigatorLabel", dataTable);
        PagingNavigator pagingNavigator = new PagingNavigator("pagingNavigator", dataTable, container);
        PagingNavigatorFormPanel<Author> navigatorFormPanel = new PagingNavigatorFormPanel<>(dataTable, container);

        add(new AuthorDeleteConfirmPanel(dataTable, container));
        add(new FilterPropertyChoicePanel<>(dataTable, container));
        add(new FeedbackPanel());
        add(new NewButton());
        add(new BatchProcessingButton());
        container.add(navigatorFormPanel);
        container.add(navigatorLabel);
        container.add(pagingNavigator);
        add(container.setOutputMarkupId(true));
        add(dataTable);
    }

    /**
     * Called when an author index page is initialized.
     */
    @Override
    protected void onInitialize() {
        super.onInitialize();
        add(new TitleLabel(getString("EditableAuthorIndexPage.header")));
        getPage().get("headerPanel").replaceWith(new HeaderPanel(getPageClass(), true));
    }

    /**
     * Returns the list of columns of the data table.
     *
     * @return A list of columns.
     */
    private List<IColumn<Author, String>> getColumns() {
        List<IColumn<Author, String>> columns = new ArrayList<>();

        columns.add(new TextFieldPropertyColumn(new ResourceModel("Author.firstName"), "firstName", "firstName"));
        columns.add(new TextFieldPropertyColumn(new ResourceModel("Author.lastName"), "lastName", "lastName"));
        columns.add(new TextFieldPropertyColumn(new ResourceModel("Author.label"), "label", "label"));
        columns.add(new TextFieldPropertyColumn(new ResourceModel("Author.byname1"), "byname1", "byname1"));
        columns.add(new TextFieldPropertyColumn(new ResourceModel("Author.byname2"), "byname2", "byname2"));
        columns.add(new TextFieldPropertyColumn(new ResourceModel("Author.dateOfBirth"), "dateOfBirth",
                "dateOfBirth"));
        columns.add(new TextFieldPropertyColumn(new ResourceModel("Author.placeOfBirth"), "placeOfBirth",
                "placeOfBirth"));
        columns.add(new TextFieldPropertyColumn(new ResourceModel("Author.dateOfDeath"), "dateOfDeath",
                "dateOfDeath"));
        columns.add(new TextFieldPropertyColumn(new ResourceModel("Author.placeOfDeath"), "placeOfDeath",
                "placeOfDeath"));
        columns.add(new TextFieldPropertyColumn(new ResourceModel("Author.link"), "link", "link"));
        columns.add(new TextFieldPropertyColumn(new ResourceModel("Author.sources"), "sources", "sources"));
        columns.add(new CheckBoxPropertyColumn(new ResourceModel("Author.isAuthor"), "isAuthor", "isAuthor"));
        columns.add(new CheckBoxPropertyColumn(new ResourceModel("Author.isDictionaryAuthor"), "isDictionaryAuthor",
                "isDictionaryAuthor"));
        columns.add(new CheckBoxPropertyColumn(new ResourceModel("Author.isEditor"), "isEditor", "isEditor"));
        columns.add(new CheckBoxPropertyColumn(new ResourceModel("Author.isEditorOfRecords"), "isEditorOfRecords",
                "isEditorOfRecords"));
        columns.add(new CheckBoxPropertyColumn(new ResourceModel("Author.isLeiAuthor"), "isLeiAuthor", "isLeiAuthor"));

        return columns;
    }

    /**
     * A checkbox property column for authors.
     */
    private class CheckBoxPropertyColumn extends leiapp.ui.table.column.CheckBoxPropertyColumn<Author> {
        /**
         * Creates a CheckBoxPropertyColumn.
         *
         * @param displayModel       display model
         * @param sortProperty       sort property
         * @param propertyExpression property expression
         */
        public CheckBoxPropertyColumn(IModel<String> displayModel, String sortProperty, String propertyExpression) {
            super(displayModel, sortProperty, propertyExpression);
        }

        /**
         * Called on update
         *
         * @param target   request target
         * @param rowModel row model
         */
        @Override
        protected void onUpdate(AjaxRequestTarget target, IModel<Author> rowModel) {
            authorService.merge(rowModel.getObject());
            target.add(EditableAuthorIndexPage.this.dataTable);
        }
    }

    /**
     * A property column with a text field for authors.
     */
    private class TextFieldPropertyColumn extends leiapp.ui.table.column.TextFieldPropertyColumn<Author> {
        /**
         * Creates a TextFieldPropertyColumn.
         *
         * @param displayModel       display model
         * @param sortProperty       sort property
         * @param propertyExpression property expression
         */
        public TextFieldPropertyColumn(IModel<String> displayModel, String sortProperty, String propertyExpression) {
            super(displayModel, sortProperty, propertyExpression);
        }

        /**
         * Called on update
         *
         * @param target   request target
         * @param rowModel row model
         */
        @Override
        protected void onUpdate(AjaxRequestTarget target, IModel<Author> rowModel) {
            authorService.merge(rowModel.getObject());
            target.add(EditableAuthorIndexPage.this.dataTable);
        }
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
            setResponsePage(new AuthorEditPage(EditableAuthorIndexPage.class));
        }
    }

    /**
     * A button which runs an author edit form to create new authors.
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
