package leiapp.data._import;

import leiapp.ui.label.TitleLabel;
import leiapp.ui.page.BasePage;
import org.apache.wicket.authroles.authorization.strategies.role.annotations.AuthorizeInstantiation;

/**
 * An import page.
 */
@AuthorizeInstantiation("ADMIN")
public class ImportPage extends BasePage {
    /**
     * Called when the page is initialized.
     */
    @Override
    protected void onInitialize() {
        super.onInitialize();

        add(new TitleLabel(getString("ImportPage.header")));
        add(new JsonImportForm());
    }
}
