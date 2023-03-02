package leiapp.entity.sector;

import leiapp.ui.label.TitleLabel;
import leiapp.ui.page.BasePage;
import org.apache.wicket.authroles.authorization.strategies.role.annotations.AuthorizeInstantiation;
import org.apache.wicket.markup.html.basic.Label;

/**
 * A page with panels map language geography entities to sectors.
 */
@AuthorizeInstantiation({"SIGNED_IN"})
public class SectorMappingPage extends BasePage {
    /**
     * Creates a sector mapping page.
     */
    public SectorMappingPage() {}

    /**
     * Called when a sector edit page is initialized.
     */
    @Override
    protected void onInitialize() {
        super.onInitialize();
        add(new TitleLabel(getString("SectorMappingPage.header")));
        add(new Label("header", getString("SectorMappingPage.header")));
        add(new SectorMappingPanel());
    }
}
