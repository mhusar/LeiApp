package leiapp.entity.card;

import leiapp.entity.article.Article;
import leiapp.ui.iiif.IiifViewer;
import leiapp.ui.table.PagingNavigator;
import org.apache.wicket.authorization.Action;
import org.apache.wicket.authroles.authorization.strategies.role.annotations.AuthorizeAction;
import org.apache.wicket.extensions.markup.html.repeater.data.table.NavigatorLabel;
import org.apache.wicket.extensions.markup.html.repeater.util.SortParam;
import org.apache.wicket.markup.html.WebMarkupContainer;
import org.apache.wicket.markup.html.basic.Label;
import org.apache.wicket.markup.html.panel.Panel;
import org.apache.wicket.markup.repeater.Item;
import org.apache.wicket.markup.repeater.data.GridView;
import org.apache.wicket.model.IModel;

import java.util.ArrayList;
import java.util.List;

/**
 * A panel used to manage IIIF cards of an article.
 */
@AuthorizeAction(action = Action.RENDER, roles = {"SIGNED_IN"})
public class IiifCardMappingPanel extends Panel {
    /**
     * Creates a IIIF inventory panel.
     *
     * @param id    ID of the panel
     * @param model model of an article
     */
    public IiifCardMappingPanel(String id, IModel<Article> model) {
        super(id);
        List<SortParam<String>> sortParams = new ArrayList<>();
        sortParams.add(new SortParam<>("path", true));
        sortParams.add(new SortParam<>("number", true));

        IiifCardDataProviderForArticles dataProvider = new IiifCardDataProviderForArticles(model, sortParams);
        GridView<IiifCard> gridView = new GridView<>("cards", dataProvider) {
            @Override
            protected void populateItem(Item<IiifCard> item) {
                item.add(new IiifViewer("viewer", item.getModel()));
            }

            @Override
            protected void populateEmptyItem(Item<IiifCard> item) {
                item.add(new Label("viewer"));
            }
        };
        WebMarkupContainer container = new WebMarkupContainer("container");

        container.add(new NavigatorLabel("navigatorLabel", gridView));
        container.add(new PagingNavigator("pagingNavigator", gridView));
        gridView.setRows(4);
        gridView.setColumns(3);

        add(container);
        add(gridView);
    }
}
