package leiapp.ui.table;

import org.apache.wicket.ajax.AjaxRequestTarget;
import org.apache.wicket.ajax.markup.html.form.AjaxButton;
import org.apache.wicket.extensions.markup.html.repeater.data.table.DataTable;
import org.apache.wicket.markup.html.WebMarkupContainer;
import org.apache.wicket.markup.html.form.Form;
import org.apache.wicket.markup.html.form.TextField;
import org.apache.wicket.markup.html.panel.Panel;
import org.apache.wicket.model.Model;

/**
 * A panel with a paging navigator form which allows to directly jump to pages.
 *
 * @param <T> class type
 */
public class PagingNavigatorFormPanel<T> extends Panel {
    /**
     * The parent container.
     */
    final WebMarkupContainer container;

    /**
     * Creates a paging navigator form panel.
     *
     * @param table     a data table
     * @param container the parent container
     */
    public PagingNavigatorFormPanel(DataTable<T, String> table, WebMarkupContainer container) {
        super("navigatorFormPanel");
        add(new PagingNavigatorForm(table));
        this.container = container;
    }

    /**
     * A form which allows to directly jump to pages.
     */
    private class PagingNavigatorForm extends Form<Void> {
        /**
         * Creates a paging navigator form.
         *
         * @param table the parent table
         */
        public PagingNavigatorForm(DataTable<T, String> table) {
            super("navigatorForm");
            TextField<String> pageTextField = new TextField<>("page", Model.of(""));
            AjaxButton gotoButton = new GotoButton(table, pageTextField);
            add(pageTextField.setOutputMarkupId(true));
            add(gotoButton.setOutputMarkupId(true));
            setDefaultButton(gotoButton);
        }
    }

    /**
     * An Ajax button which sends the user to a different page.
     */
    private class GotoButton extends AjaxButton {
        /**
         * The parent table.
         */
        private final DataTable<T, String> table;

        /**
         * A text field for page numbers.
         */
        private final TextField<String> pageTextField;

        /**
         * Creates a go to button.
         *
         * @param table         the parent table
         * @param pageTextField a text field for page numbers
         */
        public GotoButton(DataTable<T, String> table, TextField<String> pageTextField) {
            super("gotoButton");
            this.table = table;
            this.pageTextField = pageTextField;
        }

        /**
         * Called on form submit.
         *
         * @param target target that produces an Ajax response
         */
        @Override
        protected void onSubmit(AjaxRequestTarget target) {
            String pageString = pageTextField.getModelObject();
            long pageCount = table.getPageCount();
            Long currentPage = null;

            if (pageString != null && pageString.matches("\\d+")) {
                // data table pages are 0-based
                currentPage = Long.parseLong(pageString) - 1L;
                currentPage = (currentPage < 0L) ? 0L : currentPage;
                currentPage = (currentPage >= pageCount) ? pageCount - 1L : currentPage;
            }

            if (currentPage != null && pageCount > 0) {
                table.setCurrentPage(currentPage);
                target.add(table);
            }

            pageTextField.setModelObject("");
            target.add(pageTextField);
            target.add(this);
            target.add(container);
        }
    }
}
