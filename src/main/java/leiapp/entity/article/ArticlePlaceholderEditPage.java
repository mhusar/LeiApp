package leiapp.entity.article;

import leiapp.HomePage;
import leiapp.entity.atom.AtomTab;
import leiapp.entity.moleculeplaceholder.MoleculePlaceholderTab;
import leiapp.entity.moleculeplaceholder.node.MoleculePlaceholderNodeTab;
import leiapp.ui.label.TitleLabel;
import leiapp.ui.page.EmptyBasePage;
import leiapp.ui.panel.HeaderPanel;
import leiapp.ui.panel.TabbedPanel;
import org.apache.wicket.authroles.authorization.strategies.role.annotations.AuthorizeInstantiation;
import org.apache.wicket.devutils.debugbar.DebugBar;
import org.apache.wicket.extensions.markup.html.tabs.ITab;
import org.apache.wicket.markup.html.basic.Label;
import org.apache.wicket.markup.html.panel.EmptyPanel;
import org.apache.wicket.model.*;

import java.util.ArrayList;
import java.util.List;

/**
 * A page with panels to edit an article.
 */
@AuthorizeInstantiation({"SIGNED_IN"})
public class ArticlePlaceholderEditPage extends EmptyBasePage {
    /**
     * Default constructor.
     */
    public ArticlePlaceholderEditPage() {
        setResponsePage(HomePage.class);
    }

    /**
     * Creates an article edit page.
     *
     * @param model model of the edited article object
     */
    public ArticlePlaceholderEditPage(IModel<ArticlePlaceholder> model) {
        super(model);

        ArticlePlaceholder article = model.getObject();
        new ArticlePlaceholderService().refresh(article);
        TabbedPanel<ITab> tabbedPanel = new TabbedPanel<>("tabbedPanel", getTabs());

        add(tabbedPanel);
    }

    /**
     * Called when an article edit page is initialized.
     */
    @Override
    protected void onInitialize() {
        super.onInitialize();
        add(new TitleLabel(new PropertyModel<>(getDefaultModel(), "identifier"))
                .setOutputMarkupId(true));
        add(new HeaderPanel(getPage().getClass(), false));
        add(new Label("header", new PropertyModel<>(getDefaultModel(), "identifier"))
                .setOutputMarkupId(true));

        // add development utilities
        if (getApplication().getDebugSettings().isDevelopmentUtilitiesEnabled()) {
            add(new DebugBar("dev"));
        } else {
            add(new EmptyPanel("dev").setVisible(false));
        }
    }

    /**
     * Returns a list of tabs.
     *
     * @return A list of tabs.
     */
    @SuppressWarnings("unchecked")
    private List<ITab> getTabs() {
        List<ITab> tabs = new ArrayList<>();
        IModel<ArticlePlaceholder> model = (IModel<ArticlePlaceholder>) getDefaultModel();

        tabs.add(new ArticlePlaceholderTab(model, new ResourceModel("ArticlePlaceholderTab.title")));
        tabs.add(new AtomTab(model, new ResourceModel("AtomTab.title")));
        tabs.add(new MoleculePlaceholderTab(model, new ResourceModel("MoleculePlaceholderTab.title")));
        tabs.add(new MoleculePlaceholderNodeTab(model, new ResourceModel("MoleculePlaceholderNodeTab.title")));

        return tabs;
    }
}
