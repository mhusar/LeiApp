package leiapp.ui.page;

import leiapp.ui.panel.HeaderPanel;
import org.apache.wicket.AttributeModifier;
import org.apache.wicket.markup.html.TransparentWebMarkupContainer;
import org.apache.wicket.markup.html.WebMarkupContainer;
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
     * Creates a base page.
     *
     * @param model the page model
     */
    BasePage(IModel<?> model) {
        super(model);
    }

    /**
     * Called when a base page is initialized.
     */
    @Override
    protected void onInitialize() {
        super.onInitialize();
        WebMarkupContainer bodyContainer = new TransparentWebMarkupContainer("body");

        bodyContainer.add(AttributeModifier.append("class", "navbar-fixed-top"));
        add(bodyContainer);
        add(new HeaderPanel(getPage().getClass()));
    }
}
