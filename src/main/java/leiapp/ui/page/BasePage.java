package leiapp.ui.page;

import leiapp.ui.panel.HeaderPanel;
import org.apache.wicket.devutils.debugbar.DebugBar;
import org.apache.wicket.markup.html.panel.EmptyPanel;
import org.apache.wicket.model.IModel;

/**
 * A base page with a header panel.
 */
public class BasePage extends EmptyBasePage {
    /**
     * Creates a base page.
     */
    protected BasePage() {
        super();
    }

    /**
     * Creates a base page with a default model.
     *
     * @param model a model
     */
    protected BasePage(IModel<?> model) {
        super(model);
    }

    /**
     * Called when a base page is initialized.
     */
    @Override
    protected void onInitialize() {
        super.onInitialize();
        add(new HeaderPanel(getPage().getClass(), false));

        // add development utilities
        if (getApplication().getDebugSettings().isDevelopmentUtilitiesEnabled()) {
            add(new DebugBar("dev"));
        } else {
            add(new EmptyPanel("dev").setVisible(false));
        }
    }
}
