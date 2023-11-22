package leiapp.ui.iiif;

import leiapp.entity.card.IiifCard;
import org.apache.wicket.markup.head.IHeaderResponse;
import org.apache.wicket.markup.head.OnDomReadyHeaderItem;
import org.apache.wicket.markup.html.WebMarkupContainer;
import org.apache.wicket.model.IModel;

/**
 * A viewer for IIIF cards.
 */
public class IiifViewer extends WebMarkupContainer {
    /**
     * Creates a IIIF viewer.
     *
     * @param id ID of the viewer
     * @param model model of the IIIF card
     */
    public IiifViewer(String id, IModel<IiifCard> model) {
        super(id, model);
        setOutputMarkupId(true);
    }

    /**
     * Renders header items to the web response.
     *
     * @param response the response object
     */
    @Override
    public void renderHead(IHeaderResponse response) {
        IiifCard card = (IiifCard) getDefaultModelObject();
        String markupId = getMarkupId();
        String manifestUrl = String.format("https://dev.lei.uni-mannheim.de/manifests/%s/manifest.json",
                card.getPath());
        String pages = String.format("[%d]", card.getNumber());
        String javaScript = String.format("initTify('%s', '%s', %s);", markupId, manifestUrl, pages);
        OnDomReadyHeaderItem javaScriptHeaderItem = new OnDomReadyHeaderItem(javaScript);

        response.render(javaScriptHeaderItem);
    }
}
