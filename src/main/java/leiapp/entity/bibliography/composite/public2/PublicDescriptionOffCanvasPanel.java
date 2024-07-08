package leiapp.entity.bibliography.composite.public2;

import leiapp.entity.bibliography.BibliographyDatum;
import leiapp.entity.bibliography.BibliographyDatumService;
import leiapp.entity.bibliography.BibliographyOrigin;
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
public class PublicDescriptionOffCanvasPanel extends OffCanvasPanel<PublicCompositeBibliography2> {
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
     * Create description string by appending a type description string.
     *
     * @param origin      bibliography origin
     * @param siglum      siglum string
     * @param description description string.
     * @return A description string.
     */
    private String createDescription(BibliographyOrigin.Origin origin, String siglum, String description) {
        String originDescription = null;

        if (origin.equals(BibliographyOrigin.Origin.CARD)) {
            if (!siglum.equals("Aprosio-1") && siglum.endsWith("Aprosio-1")) {
                originDescription = "Sergio Aprosio: Vocabolario ligure storico-bibliografico. Sec. X-XX. "
                        + "Parte prima - Latino. Volume primo (A-L), 2001; Volume secondo (M-X), 2002. "
                        + "Savona, Marco Sabatelli Editore, 2002.";
            } else if (!siglum.equals("Aprosio-2") && siglum.endsWith("Aprosio-2")) {
                originDescription = "Sergio Aprosio: Vocabolario ligure storico-bibliografico. Sec. X-XX. "
                        + "Parte seconda - Volgare e dialetto. Volume primo (A-L), 2002; Volume secondo (M-X), 2003. "
                        + "Savona, Marco Sabatelli Editore, 2003.";
            }
        } else if (origin.equals(BibliographyOrigin.Origin.ARTESIA)) {
            originDescription = "Istituto Opera del Vocabolario Italiano: Corpus Artesia - Archivio Testuale del "
                    + "Siciliano Antico,  diretto da M. Pagano; vicedirettori: Salvatore Arcidiacono / F. Raffaele. "
                    + "Data di prima pubblicazione online: 24.7.2008. Università degli Studi di Catania - Centro di "
                    + "studi filologici e linguistici siciliani [http://artesia.ovi.cnr.it/].";
        } else if (origin.equals(BibliographyOrigin.Origin.ATLISOR)) {
            originDescription = "Istituto Opera del Vocabolario Italiano: Corpus ATLiSOr - Archivio Testuale della "
                    + "Lingua Sarda delle Origini, a cura di Giovanni Lupinu (Università degli Studi di Sassari). "
                    + "Realizzato con il finanziamento della Regione Sardegna [http://atlisorweb.ovi.cnr.it/].";
        } else if (origin.equals(BibliographyOrigin.Origin.BATTAGLIA)) {
            originDescription = "Battaglia, S. (ed.), Grande dizionario della lingua italiana, 21 voll., "
                    + "Torino, 1961-2004 [Dopo la scomparsa di Salvatore Battaglia (1971) la stesura del "
                    + "Dizionario è opera della red. lessicografica dell'UTET sotto la dir. scientifica "
                    + "di Giorgio Barberi Squarotti].";
        } else if (origin.equals(BibliographyOrigin.Origin.CHVA)) {
            originDescription = "Istituto Opera del Vocabolario Italiano: Chartae Vulgares Antiquiores, i più antichi "
                    + "testi italoromanzi riprodotti, editi e commentati, a cura di Vittorio Formentin "
                    + "(Università di Udine), Nello Bertoletti (Università di Trento) e Antonio Ciaralli "
                    + "(Università di Perugia) [http://chva.ovi.cnr.it/].";
        } else if (origin.equals(BibliographyOrigin.Origin.DATINI)) {
            originDescription = "Istituto Opera del Vocabolario Italiano: Archivio Datini, corpus lemmatizzato del "
                    + "carteggio Datini. Archivio Datini, Archivio di Stato di Prato [http://aspweb.ovi.cnr.it/].";
        } else if (origin.equals(BibliographyOrigin.Origin.DIVO)) {
            originDescription = "Istituto Opera del Vocabolario Italiano: Corpus DiVo - Corpus del Dizionario dei " +
                    "Volgarizzamenti, diretto da Cosimo Burgassi, Diego Dotto, Elisa Guadagnini, Giulio Vaccaro. "
                    + "Data di prima pubblicazione: 10.10.2010 [http://divo.ovi.cnr.it/].";
        } else if (origin.equals(BibliographyOrigin.Origin.ITALART)) {
            originDescription = "Istituto Opera del Vocabolario Italiano: Corpus ItalArt - L’italiano delle arti fra "
                    + "Medioevo e Rinascimento, a c. di Alessandro Aresti. Data di prima pubblicazione 15-10-2020 "
                    + "[http://italart.ovi.cnr.it/].";
        } else if (origin.equals(BibliographyOrigin.Origin.REMEDIA)) {
            originDescription = "Istituto Opera del Vocabolario Italiano: Corpus ReMediA - Repertorio di Medicina "
                    + "Antica, a c. di Elena Artale e Ilaria Zamuner. Data di prima pubblicazione: 29.07.2014 "
                    + "[http://remedia.ovi.cnr.it/].";
        } else if (origin.equals(BibliographyOrigin.Origin.OVI)) {
            originDescription = "Istituto Opera del Vocabolario Italiano: Corpus OVI dell'italiano antico, diretto da "
                    + "Pär Larson, Elena Artale, Diego Dotto. Data di prima pubblicazione online 15.10.2005 "
                    + "[http://gattoweb.ovi.cnr.it/].";
        } else if (origin.equals(BibliographyOrigin.Origin.VEV)) {
            originDescription = "Istituto Opera del Vocabolario Italiano: Corpus VEV - Testi antichi per il Vocabolario "
                    + "storico-etimologico del veneziano. Direttori: Luca D'Onghia (SNS - Scuola Normale Superiore "
                    + "di Pisa) e Lorenzo Tomasin (UNIL - Université de Lausanne). Finanziato dal FNSNF - Fondo "
                    + "Nazionale Svizzero per la Promozione della Ricerca Scientifica [http://vevweb.ovi.cnr.it/].";
        }

        if (originDescription != null) {
            return description + "\n\nIn:\n" + originDescription;
        } else {
            return description;
        }
    }

    /**
     * {@inheritDoc}
     */
    @Override
    protected void updateContent() {
        PublicCompositeBibliography2 bibliography = (PublicCompositeBibliography2) getDefaultModelObject();
        String description = createDescription(bibliography.getOrigin(), bibliography.getSiglum(),
                bibliography.getDescription());
        BibliographyDatumService bibliographyDatumService = new BibliographyDatumService();
        BibliographyDatum bibliographyDatum = bibliographyDatumService.find(bibliography.getBibliographyDatumId());
        List<URL> hyperlinks = new BibliographyDatumService().getHyperlinks(bibliographyDatum);

        descriptionLabel.setDefaultModelObject(description);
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
