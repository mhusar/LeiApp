package leiapp.entity.bibliography.composite._public;

import leiapp.entity.bibliography.BibliographyDatum;
import leiapp.entity.bibliography.BibliographyDatumService;
import leiapp.ui.panel.OffCanvasPanel;
import org.apache.wicket.markup.ComponentTag;
import org.apache.wicket.markup.html.basic.MultiLineLabel;
import org.apache.wicket.markup.html.link.ExternalLink;
import org.apache.wicket.markup.html.list.ListItem;
import org.apache.wicket.markup.html.list.ListView;

import java.net.URL;
import java.util.ArrayList;
import java.util.List;

/**
 * A panel for bibliography descriptions.
 */
public class PublicDescriptionOffCanvasPanel extends OffCanvasPanel<PublicCompositeBibliography> {
    /**
     * Multi-line description label.
     */
    private final MultiLineLabel descriptionLabel;

    /**
     * A list view for links.
     */
    private final ListView<URL> hyperlinkListView;

    /**
     * Create an off-canvas panel.
     */
    public PublicDescriptionOffCanvasPanel() {
        super("descriptionPanel");

        descriptionLabel = new MultiLineLabel("description", "");
        hyperlinkListView = new ListView<>("hyperlinkListView", new ArrayList<>()) {
            protected void populateItem(ListItem item) {
                URL url = (URL) item.getModelObject();
                ExternalLink link = new ExternalLink("hyperlink", String.valueOf(url), String.valueOf(url)) {
                    @Override
                    protected void onComponentTag(ComponentTag tag) {
                        super.onComponentTag(tag);
                        tag.put("target", "_blank");
                    }
                };

                item.add(link);
            }
        };

        getBody().add(descriptionLabel);
        getBody().add(hyperlinkListView);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    protected void updateContent() {
        PublicCompositeBibliography bibliography = (PublicCompositeBibliography) getDefaultModelObject();
        BibliographyDatumService bibliographyDatumService = new BibliographyDatumService();
        BibliographyDatum bibliographyDatum = bibliographyDatumService.find(bibliography.getBibliographyDatumId());
        List<URL> hyperlinks = new BibliographyDatumService().getHyperlinks(bibliographyDatum);

        descriptionLabel.setDefaultModelObject(bibliography.getDescription());
        hyperlinkListView.setList(hyperlinks);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    protected String getTitleString() {
        return getString("DescriptionOffCanvasPanel.title");
    }
}
