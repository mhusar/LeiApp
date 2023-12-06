package leiapp.ui.iiif;

import leiapp.entity.card.IiifCard;
import org.apache.wicket.ajax.AjaxRequestTarget;
import org.apache.wicket.markup.head.IHeaderResponse;
import org.apache.wicket.markup.head.OnDomReadyHeaderItem;
import org.apache.wicket.markup.html.WebMarkupContainer;
import org.apache.wicket.model.IModel;

/**
 * A viewer for IIIF cards.
 */
public class IiifViewer extends WebMarkupContainer {
    /**
     * A IIIF viewer counter used to create unique artificial IDs.
     */
    private static int counter = 0;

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
        String javaScript = String.format("initTify('%s', '%d', '%s', %s);", markupId, counter++, manifestUrl, pages);
        OnDomReadyHeaderItem javaScriptHeaderItem = new OnDomReadyHeaderItem(javaScript);

        response.render(javaScriptHeaderItem);
    }

    /**
     * Destroys the current IIIF viewer instance.
     *
     * @param target target that produces an Ajax response
     */
    public void destroy(AjaxRequestTarget target) {
        target.appendJavaScript(String.format("destroyTify('%s');", getMarkupId()));
    }
}
