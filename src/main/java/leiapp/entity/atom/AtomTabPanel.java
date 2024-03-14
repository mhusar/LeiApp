package leiapp.entity.atom;

import leiapp.entity.article.Article;
import leiapp.ui.panel.TabbedPanelWithPills;
import org.apache.wicket.extensions.markup.html.tabs.ITab;
import org.apache.wicket.markup.html.panel.Panel;
import org.apache.wicket.model.IModel;
import org.apache.wicket.model.ResourceModel;

import java.util.ArrayList;
import java.util.List;

/**
 * A tab panel for multiple atom tabs.
 */
public class AtomTabPanel extends Panel {
    /**
     * Creates an atom tab panel.
     *
     * @param id    ID of the panel
     * @param model model of an article
     */
    public AtomTabPanel(String id, IModel<Article> model) {
        super(id, model);
        add(new TabbedPanelWithPills<>("tabbedPanel", getTabs()));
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

        tabs.add(new AtomIndexTab(model, new ResourceModel("AtomIndexTab.title-all"), AtomType.Type.ALL));
        tabs.add(new AtomIndexTab(model, new ResourceModel("AtomIndexTab.title-body"), AtomType.Type.BODY));
        tabs.add(new AtomIndexTab(model, new ResourceModel("AtomIndexTab.title-commentary"),
                AtomType.Type.COMMENTARY));
        tabs.add(new AtomIndexTab(model, new ResourceModel("AtomIndexTab.title-obsolete"),
                AtomType.Type.OBSOLETE));

        return tabs;
    }
}
