package leiapp.ui.page;

import org.apache.wicket.model.IModel;

/**
 * A base page with header and input panels. TextFields on index pages are ordered by attribute tabindex.
 */
public class IndexBasePage extends BasePage {
    /**
     * Creates an index base page.
     */
    protected IndexBasePage() {
        super();
    }

    /**
     * Creates an index base page.
     *
     * @param model the page model
     */
    public IndexBasePage(IModel<?> model) {
        super(model);
    }
}
