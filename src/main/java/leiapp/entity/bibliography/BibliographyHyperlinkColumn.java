package leiapp.entity.bibliography;

import leiapp.ui.table.FilterPanel;
import org.apache.wicket.extensions.markup.html.repeater.data.grid.ICellPopulator;
import org.apache.wicket.extensions.markup.html.repeater.data.table.AbstractColumn;
import org.apache.wicket.markup.html.link.ExternalLink;
import org.apache.wicket.markup.html.panel.Panel;
import org.apache.wicket.markup.repeater.Item;
import org.apache.wicket.model.IModel;

import java.net.MalformedURLException;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;

/**
 * A custom column with a hyperlink button.
 */
public class BibliographyHyperlinkColumn extends AbstractColumn<Bibliography, String>
        implements FilterPanel.ClearButtonColumn{
    /**
     * Creates a column.
     *
     * @param displayModel title of the column
     */
    public BibliographyHyperlinkColumn(IModel<String> displayModel) {
        super(displayModel);
    }

    /**
     * Returns a CSS class.
     *
     * @return A CSS class string.
     */
    @Override
    public String getCssClass() {
        return "w-5";
    }

    /**
     * Populates cell items with components.
     *
     * @param cellItem    cell item that is populated
     * @param componentId ID of the child component
     * @param rowModel    model of the row
     */
    @Override
    public void populateItem(Item<ICellPopulator<Bibliography>> cellItem, String componentId,
                             IModel<Bibliography> rowModel) {
        cellItem.add(new HyperlinkPanel(componentId, rowModel));
    }

    /**
     * A panel with a  hyperlink button.
     */
    private static class HyperlinkPanel extends Panel {
        /**
         * Creates a hyperlink panel.
         *
         * @param id    ID of the panel
         * @param model Big data model of a cell item
         */
        public HyperlinkPanel(String id, final IModel<Bibliography> model) {
            super(id, model);
            String link = model.getObject().getHyperlink();
            URI uri = createUrl(link);

            if (uri != null) {
                add(new ExternalLink("hyperlink", uri.toString()));
            } else {
                add(new ExternalLink("hyperlink", "").setVisible(false));
            }
        }

        /**
         * Creates a URI from a string.
         *
         * @param urlString a URI string
         * @return A URI object.
         */
        private static URI createUrl(String urlString) {
            try {
                return new URL(urlString).toURI();
            } catch (MalformedURLException | URISyntaxException ignored) {
            }

            return null;
        }
    }
}
