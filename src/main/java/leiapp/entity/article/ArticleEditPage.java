package leiapp.entity.article;

import leiapp.HomePage;
import leiapp.entity.atom.AtomTabTab;
import leiapp.entity.author.AuthorIndexTab;
import leiapp.entity.card.IiifCardMappingTab;
import leiapp.entity.molecule.MoleculeIndexTab;
import leiapp.entity.molecule.MoleculeMappingTab;
import leiapp.entity.molecule.node.MoleculeNodeMappingTab;
import leiapp.entity.sense.SenseMappingTab;
import leiapp.ui.label.TitleLabel;
import leiapp.ui.page.EmptyBasePage;
import leiapp.ui.panel.HeaderPanel;
import leiapp.ui.panel.TabbedPanel;
import leiapp.ui.xmleditor.TagFormPanel;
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
public class ArticleEditPage extends EmptyBasePage {
    /**
     * Default constructor.
     */
    public ArticleEditPage() {
        setResponsePage(HomePage.class);
    }

    /**
     * Creates an article edit page.
     *
     * @param model model of the edited article object
     */
    public ArticleEditPage(IModel<Article> model) {
        super(model);
        new ArticleService().refresh(model.getObject());
        add(new TabbedPanel<>("tabbedPanel", getTabs()));
        add(new TagFormPanel());
    }

    /**
     * Called when an article edit page is initialized.
     */
    @Override
    protected void onInitialize() {
        super.onInitialize();
        add(new TitleLabel(new PropertyModel<>(getDefaultModel(), "articleString")).setOutputMarkupId(true));
        add(new HeaderPanel(getPage().getClass(), false));
        add(new Label("header", new PropertyModel<>(getDefaultModel(), "articleString"))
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
        IModel<Article> model = (IModel<Article>) getDefaultModel();

        tabs.add(new ArticleEditTab(model, new ResourceModel("ArticleEditTab.title")));
        tabs.add(new IiifCardMappingTab(model, new ResourceModel("IiifCardMappingTab.title")));
        tabs.add(new AtomTabTab(model, new ResourceModel("AtomTabTab.title")));
        tabs.add(new SenseMappingTab(model, new ResourceModel("SenseMappingTab.title")));
        tabs.add(new MoleculeMappingTab(model, new ResourceModel("MoleculeMappingTab.title")));
        tabs.add(new MoleculeIndexTab(model, new ResourceModel("MoleculeIndexTab.title")));
        tabs.add(new MoleculeNodeMappingTab(model, new ResourceModel("MoleculeNodeMappingTab.title")));
        tabs.add(new AuthorIndexTab(model, new ResourceModel("AuthorIndexTab.title")));

        return tabs;
    }
}
