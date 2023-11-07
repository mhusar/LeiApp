package leiapp.entity.article;

import org.apache.wicket.extensions.markup.html.repeater.data.grid.ICellPopulator;
import org.apache.wicket.extensions.markup.html.repeater.data.table.PropertyColumn;
import org.apache.wicket.markup.html.basic.Label;
import org.apache.wicket.markup.html.link.Link;
import org.apache.wicket.markup.html.panel.Panel;
import org.apache.wicket.markup.repeater.Item;
import org.apache.wicket.model.IModel;

/**
 * A property column for article strings.
 */
public class ArticleStringPropertyColumn extends PropertyColumn<Article, String> {
    /**
     * Creates a property column for article strings.
     *
     * @param displayModel       display model
     * @param sortProperty       sort property
     * @param propertyExpression property expression
     */
    public ArticleStringPropertyColumn(IModel<String> displayModel, String sortProperty, String propertyExpression) {
        super(displayModel, sortProperty, propertyExpression);
    }

    /**
     * Populates the current table cell item.
     *
     * @param item        item representing the current table cell being rendered
     * @param componentId id of the component used to render the cell
     * @param rowModel    model of the row item
     */
    @Override
    public void populateItem(Item<ICellPopulator<Article>> item, String componentId, IModel<Article> rowModel) {
        item.add(new ArticleLinkPanel(componentId, rowModel));
    }

    /**
     * A panel with a link to an article.
     */
    private static class ArticleLinkPanel extends Panel {
        /**
         * Creates a link panel.
         *
         * @param id    ID of the panel
         * @param model article model of a cell item
         */
        public ArticleLinkPanel(String id, final IModel<Article> model) {
            super(id, model);

            Link<Void> link = new Link<>("editLink") {
                @Override
                public void onClick() {
                    setResponsePage(new ArticleEditPage(model));
                }
            };

            link.add(new Label("articleString", model.getObject().getArticleString()).setRenderBodyOnly(true));
            add(link);
        }
    }
}
