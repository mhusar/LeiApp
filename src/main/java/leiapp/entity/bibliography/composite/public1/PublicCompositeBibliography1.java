package leiapp.entity.bibliography.composite.public1;

import leiapp.entity.bibliography.BibliographyOrigin;
import org.hibernate.annotations.Immutable;

import javax.persistence.*;
import java.io.Serializable;

/*
To create a materialized view:

CREATE MATERIALIZED VIEW public_composite_bibliography1 AS
SELECT id,
CASE
    WHEN origin = 'CARD' THEN
        CASE
            WHEN siglum != 'Aprosio-1' AND siglum LIKE '%Aprosio-1' THEN
                description || E'\n\nIn:\n' ||
                'Sergio Aprosio: Vocabolario ligure storico-bibliografico. Sec. X-XX. '
                || 'Parte prima - Latino. Volume primo (A-L), 2001; Volume secondo (M-X), 2002. '
                || 'Savona, Marco Sabatelli Editore, 2002.'
            WHEN siglum != 'Aprosio-2' AND siglum LIKE '%Aprosio-2' THEN
                description || E'\n\nIn:\n' ||
                'Sergio Aprosio: Vocabolario ligure storico-bibliografico. Sec. X-XX. '
                || 'Parte seconda - Volgare e dialetto. Volume primo (A-L), 2002; Volume secondo (M-X), 2003. '
                || 'Savona, Marco Sabatelli Editore, 2003.'
            ELSE description
        END
    WHEN origin = 'ARTESIA' THEN
        description || E'\n\nIn:\n' ||
        'Istituto Opera del Vocabolario Italiano: Corpus Artesia - Archivio Testuale del '
        || 'Siciliano Antico,  diretto da M. Pagano; vicedirettori: Salvatore Arcidiacono / F. Raffaele. '
        || 'Data di prima pubblicazione online: 24.7.2008. Università degli Studi di Catania - Centro di '
        || 'studi filologici e linguistici siciliani [http://artesia.ovi.cnr.it/].'
    WHEN origin = 'ATLISOR' THEN
        description || E'\n\nIn:\n' ||
        'Istituto Opera del Vocabolario Italiano: Corpus ATLiSOr - Archivio Testuale della '
        || 'Lingua Sarda delle Origini, a cura di Giovanni Lupinu (Università degli Studi di Sassari). '
        || 'Realizzato con il finanziamento della Regione Sardegna [http://atlisorweb.ovi.cnr.it/].'
    WHEN origin = 'BATTAGLIA' THEN
        description || E'\n\nIn:\n' ||
        'Battaglia, S. (ed.), Grande dizionario della lingua italiana, 21 voll., '
        || 'Torino, 1961-2004.'
    WHEN origin = 'CHVA' THEN
        description || E'\n\nIn:\n' ||
        'Istituto Opera del Vocabolario Italiano: Chartae Vulgares Antiquiores, i più antichi '
        || 'testi italoromanzi riprodotti, editi e commentati, a cura di Vittorio Formentin '
        || '(Università di Udine), Nello Bertoletti (Università di Trento) e Antonio Ciaralli '
        || '(Università di Perugia) [http://chva.ovi.cnr.it/].'
    WHEN origin = 'DATINI' THEN
        description || E'\n\nIn:\n' ||
        'Istituto Opera del Vocabolario Italiano: Archivio Datini, corpus lemmatizzato del '
        || 'carteggio Datini. Archivio Datini, Archivio di Stato di Prato [http://aspweb.ovi.cnr.it/].'
    WHEN origin = 'DIVO' THEN
        description || E'\n\nIn:\n' ||
        'Istituto Opera del Vocabolario Italiano: Corpus DiVo - Corpus del Dizionario dei '
        || 'Volgarizzamenti, diretto da Cosimo Burgassi, Diego Dotto, Elisa Guadagnini, Giulio Vaccaro. '
        || 'Data di prima pubblicazione: 10.10.2010 [http://divo.ovi.cnr.it/].'
    WHEN origin = 'ITALART' THEN
        description || E'\n\nIn:\n' ||
        E'Istituto Opera del Vocabolario Italiano: Corpus ItalArt - L\'italiano delle arti fra '
        || 'Medioevo e Rinascimento, a c. di Alessandro Aresti. Data di prima pubblicazione 15-10-2020 '
        || '[http://italart.ovi.cnr.it/].'
    WHEN origin = 'REMEDIA' THEN
        description || E'\n\nIn:\n' ||
        'Istituto Opera del Vocabolario Italiano: Corpus ReMediA - Repertorio di Medicina '
        || 'Antica, a c. di Elena Artale e Ilaria Zamuner. Data di prima pubblicazione: 29.07.2014 '
        || '[http://remedia.ovi.cnr.it/].'
    WHEN origin = 'OVI' THEN
        description || E'\n\nIn:\n' ||
        E'Istituto Opera del Vocabolario Italiano: Corpus OVI dell\'italiano antico, diretto da '
        || 'Pär Larson, Elena Artale, Diego Dotto. Data di prima pubblicazione online 15.10.2005 '
        || '[http://gattoweb.ovi.cnr.it/].'
    WHEN origin = 'VEV' THEN
        description || E'\n\nIn:\n' ||
        E'Istituto Opera del Vocabolario Italiano: Corpus VEV - Testi antichi per il Vocabolario '
        || E'storico-etimologico del veneziano. Direttori: Luca D\'Onghia (SNS - Scuola Normale Superiore '
        || 'di Pisa) e Lorenzo Tomasin (UNIL - Université de Lausanne). Finanziato dal FNSNF - Fondo '
        || 'Nazionale Svizzero per la Promozione della Ricerca Scientifica [http://vevweb.ovi.cnr.it/].'
    ELSE description
END AS description,
siglum, origin, siglum_dated, dating_order_string, dating_string, lang_geo_string FROM (

SELECT DISTINCT CONCAT_WS('#', su.id, d.dating_string, lg.id) AS id,
       su.description,
       su.origin,
       su.siglum AS siglum,
       bd.siglum_dated,
       d.order_string AS dating_order_string,
       d.dating_string,
       lg.lang_geo_string
FROM bibliography b
JOIN bibliography_datum bd ON b.id = bd.bibliography_id
LEFT JOIN bibliography_datum__dating_mapping bd_dm ON bd.id = bd_dm.bibliography_datum_id
LEFT JOIN dating_mapping dm ON bd_dm.dating_mapping_id = dm.id
LEFT JOIN dating d ON dm.dating_id = d.id
LEFT JOIN dating_mapping__lang_geo dm_lg ON dm.id = dm_lg.dating_mapping_id
LEFT JOIN lang_geo lg ON dm_lg.lang_geo_id = lg.id
JOIN supplement su ON b.supplement_id = su.id
WHERE su.origin != 'CARD'

UNION ALL

SELECT DISTINCT CONCAT_WS('#', su.id, d.dating_string, lg.id) AS id,
       su.description,
       su.origin,
       su.siglum AS siglum,
       bd.siglum_dated,
       d.order_string AS dating_order_string,
       d.dating_string,
       lg.lang_geo_string
FROM bibliography b
JOIN bibliography_datum bd ON b.id = bd.bibliography_id
LEFT JOIN bibliography_datum__dating_mapping bd_dm ON bd.id = bd_dm.bibliography_datum_id
LEFT JOIN dating_mapping dm ON bd_dm.dating_mapping_id = dm.id
LEFT JOIN dating d ON dm.dating_id = d.id
LEFT JOIN dating_mapping__lang_geo dm_lg ON dm.id = dm_lg.dating_mapping_id
LEFT JOIN lang_geo lg ON dm_lg.lang_geo_id = lg.id
JOIN supplement su ON b.supplement_id = su.id
WHERE su.id IN (
SELECT DISTINCT su.id
FROM bibliography b
JOIN bibliography_datum bd ON b.id = bd.bibliography_id
LEFT JOIN bibliography_datum__dating_mapping bd_dm ON bd.id = bd_dm.bibliography_datum_id
LEFT JOIN dating_mapping dm ON bd_dm.dating_mapping_id = dm.id
LEFT JOIN dating d ON dm.dating_id = d.id
LEFT JOIN dating_mapping__lang_geo dm_lg ON dm.id = dm_lg.dating_mapping_id
LEFT JOIN lang_geo lg ON dm_lg.lang_geo_id = lg.id
JOIN supplement su ON b.supplement_id = su.id
WHERE su.origin = 'CARD' GROUP BY su.id HAVING COUNT(DISTINCT d.dating_string) <= 1 AND COUNT(lg.id) <= 1)

UNION ALL

SELECT DISTINCT CONCAT_WS('#', su.id, NULL, NULL) AS id,
       su.description,
       su.siglum AS siglum,
       su.origin,
       FALSE AS siglum_dated,
       NULL AS dating_order_string,
       NULL AS dating_string,
       NULL AS lang_geo_string
FROM bibliography b
JOIN supplement su ON b.supplement_id = su.id
WHERE su.id IN (
SELECT DISTINCT su.id
FROM bibliography b
JOIN bibliography_datum bd ON b.id = bd.bibliography_id
LEFT JOIN bibliography_datum__dating_mapping bd_dm ON bd.id = bd_dm.bibliography_datum_id
LEFT JOIN dating_mapping dm ON bd_dm.dating_mapping_id = dm.id
LEFT JOIN dating d ON dm.dating_id = d.id
LEFT JOIN dating_mapping__lang_geo dm_lg ON dm.id = dm_lg.dating_mapping_id
LEFT JOIN lang_geo lg ON dm_lg.lang_geo_id = lg.id
JOIN supplement su ON b.supplement_id = su.id
WHERE su.origin = 'CARD' GROUP BY su.id HAVING COUNT(DISTINCT d.dating_string) > 1 OR COUNT(lg.id) > 1)

UNION ALL

SELECT DISTINCT CONCAT_WS('#', su.id, NULL, NULL) AS id,
       su.description,
       su.siglum AS siglum,
       su.origin,
       FALSE AS siglum_dated,
       NULL AS dating_order_string,
       NULL AS dating_string,
       NULL AS lang_geo_string
FROM supplement su
WHERE su.id NOT IN (
SELECT DISTINCT su.id
FROM bibliography b
JOIN supplement su ON b.supplement_id = su.id)

) AS sub;

ALTER MATERIALIZED VIEW public_composite_bibliography1 OWNER TO leiapp;

CREATE UNIQUE INDEX pc2_id_index ON public_composite_bibliography1 (id);
CREATE INDEX pc2_dating_order_string_index ON public_composite_bibliography1 (dating_order_string);
CREATE INDEX pc2_dating_string_index ON public_composite_bibliography1 (dating_string);
CREATE INDEX pc2_description_index ON public_composite_bibliography1 (description);
CREATE INDEX pc2_lang_geo_string_index ON public_composite_bibliography1 (lang_geo_string);
CREATE INDEX pc2_siglum_index ON public_composite_bibliography1 (siglum);
CREATE INDEX pc2_origin_index ON public_composite_bibliography1 (origin);

To refresh materialized view:
REFRESH MATERIALIZED VIEW CONCURRENTLY public_composite_bibliography1;
*/

/**
 * A composite bibliography entity based on a materialized view.
 */
@Entity
@Immutable
@Table(name = "public_composite_bibliography1")
public class PublicCompositeBibliography1 implements Serializable {
    /**
     * An Artificial ID.
     */
    @Id
    private String id;

    /**
     * Order string of a dating.
     */
    @Column(name = "dating_order_string")
    private String datingOrderString;

    /**
     * Dating string of a dating object.
     */
    @Column(name = "dating_string")
    private String datingString;

    /**
     * Description of a text.
     */
    @Column(name = "description")
    private String description;

    /**
     * Text representation of a language geography object.
     */
    @Column(name = "lang_geo_string")
    private String langGeoString;

    /**
     * Origin of bibliography entry.
     */
    @Column(name = "origin")
    @Enumerated(EnumType.STRING)
    private BibliographyOrigin.Origin origin;

    /**
     * Siglum of a text.
     */
    @Column(name = "siglum")
    private String siglum;

    /**
     * Determines if a siglum is dated.
     */
    @Column(name = "siglum_dated")
    private Boolean siglumDated;

    /**
     * Constructs a composite bibliography object.
     */
    public PublicCompositeBibliography1() {}

    /**
     * Returns an artificial ID.
     *
     * @return An artificial ID.
     */
    public String getId() {
        return id;
    }

    /**
     * Sets the ID.
     *
     * @param id an ID
     */
    public void setId(String id) {
        this.id = id;
    }

    /**
     * Returns the order string of a dating.
     *
     * @return An order string.
     */
    public String getDatingOrderString() {
        return datingOrderString;
    }

    /**
     * Sets the order string of a dating.
     *
     * @param datingOrderString an order string
     */
    public void setDatingOrderString(String datingOrderString) {
        this.datingOrderString = datingOrderString;
    }

    /**
     * Returns the string representation of a dating.
     *
     * @return A dating string.
     */
    public String getDatingString() {
        return datingString;
    }

    /**
     * Sets the string representation of a dating.
     *
     * @param datingString a dating string
     */
    public void setDatingString(String datingString) {
        this.datingString = datingString;
    }

    /**
     * Returns the description of a text.
     *
     * @return A description text.
     */
    public String getDescription() {
        return description;
    }

    /**
     * Sets the description of a text.
     *
     * @param description a description text
     */
    public void setDescription(String description) {
        this.description = description;
    }

    /**
     * Returns the text representation of a language geography object.
     *
     * @return A language geography string.
     */
    public String getLangGeoString() {
        return langGeoString;
    }

    /**
     * Sets the text representation of a language geography object.
     *
     * @param langGeoString a language geography string
     */
    public void setLangGeoString(String langGeoString) {
        this.langGeoString = langGeoString;
    }

    /**
     * Returns the origin of bibliography entry.
     *
     * @return A bibliography origin.
     */
    public BibliographyOrigin.Origin getOrigin() {
        return origin;
    }

    /**
     * Sets the origin of bibliography entry.
     *
     * @param origin a bibliography origin
     */
    public void setOrigin(BibliographyOrigin.Origin origin) {
        this.origin = origin;
    }

    /**
     * Returns the siglum of a text.
     *
     * @return A siglum string.
     */
    public String getSiglum() {
        return siglum;
    }

    /**
     * Sets the siglum of a text.
     *
     * @param siglum a siglum string
     */
    public void setSiglum(String siglum) {
        this.siglum = siglum;
    }

    /**
     * Returns the siglum dated status of a datum.
     *
     * @return A boolean value.
     */
    public Boolean getSiglumDated() {
        return siglumDated;
    }

    /**
     * Sets the siglum dated status of a datum.
     *
     * @param siglumDated a boolean value
     */
    public void setSiglumDated(Boolean siglumDated) {
        this.siglumDated = siglumDated;
    }
}
