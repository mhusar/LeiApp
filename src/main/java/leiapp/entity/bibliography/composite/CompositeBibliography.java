package leiapp.entity.bibliography.composite;

import leiapp.entity.bibliography.BibliographyOrigin;
import org.hibernate.annotations.Immutable;

import javax.persistence.*;
import java.io.Serializable;

/*
To create a materialized view:

CREATE MATERIALIZED VIEW composite_bibliography AS
SELECT CONCAT_WS('#', b.id, bd.id, d.id, lg.id, st.id) AS id,
       b.id AS bibliography_id,
       b.description,
       b.siglum AS siglum,
       b.origin,
       bd.id AS bibliography_datum_id,
       bd.end_page,
       bd.page_numbers,
       bd.siglum_dated,
       bd.source_siglum,
       bd.source_siglum_tagged,
       bd.start_page,
       d.id AS dating_id,
       d.order_string AS dating_order_string,
       d.start_year AS dating_start_year,
       d.dating_string,
       lg.id AS lang_geo_id,
       lg.area AS lang_geo_area,
       lg.subarea AS lang_geo_subarea,
       lg.subsubarea AS lang_geo_subsubarea,
       lg.code_1 AS lang_geo_code_1,
       lg.code_2 AS lang_geo_code_2,
       lg.point AS lang_geo_point,
       lg.lang_geo_string,
       bi.id AS bibliography_information_id,
       st.id AS stamp_id,
       st.text AS stamp_text
FROM bibliography b
JOIN bibliography_datum bd ON b.id = bd.bibliography_id
LEFT JOIN bibliography_datum__dating_mapping bd_dm ON bd.id = bd_dm.bibliography_datum_id
LEFT JOIN dating_mapping dm ON bd_dm.dating_mapping_id = dm.id
LEFT JOIN dating d ON dm.dating_id = d.id
LEFT JOIN dating_mapping__lang_geo dm_lg ON dm.id = dm_lg.dating_mapping_id
LEFT JOIN lang_geo lg ON dm_lg.lang_geo_id = lg.id
LEFT JOIN bibliography_information bi ON bi.id = bd.information_id
JOIN supplement su ON b.supplement_id = su.id
LEFT JOIN supplement__stamp sust ON sust.supplement_id = su.id
LEFT JOIN stamp st ON st.id = sust.stamp_id;

ALTER MATERIALIZED VIEW composite_bibliography OWNER TO leiapp;

CREATE UNIQUE INDEX c_id_index ON composite_bibliography (id);
CREATE INDEX c_dating_order_string_index ON composite_bibliography (dating_order_string);
CREATE INDEX c_dating_string_index ON composite_bibliography (dating_string);
CREATE INDEX c_end_page_index ON composite_bibliography (end_page);
CREATE INDEX c_lang_geo_string_index ON composite_bibliography (lang_geo_string);
CREATE INDEX c_page_numbers_index ON composite_bibliography (page_numbers);
CREATE INDEX c_siglum_index ON composite_bibliography (siglum);
CREATE INDEX c_source_siglum_index ON composite_bibliography (source_siglum);
CREATE INDEX c_stamp_text_index ON composite_bibliography (stamp_text);
CREATE INDEX c_start_page_index ON composite_bibliography (start_page);
CREATE INDEX c_origin_index ON composite_bibliography (origin);

To refresh materialized view:
REFRESH MATERIALIZED VIEW CONCURRENTLY composite_bibliography;
*/

/*
To create a sub-select (identical select query, except id):

@Subselect(value = "SELECT gen_random_uuid() AS id, …")
@Synchronize({"bibliography", "bibliography_datum", "bibliography_datum__dating", "bibliography_datum__lang_geo",
        "dating", "lang_geo"})
*/

/**
 * A composite bibliography entity based on a materialized view.
 */
@Entity
@Immutable
@Table(name = "composite_bibliography")
public class CompositeBibliography implements Serializable {
    /**
     * An Artificial ID.
     */
    @Id
    private String id;

    /**
     * A bibliography datum ID.
     */
    @Column(name = "bibliography_datum_id")
    private Integer bibliographyDatumId;

    /**
     * A bibliography ID.
     */
    @Column(name = "bibliography_id")
    private Integer bibliographyId;

    /**
     * A bibliography information object.
     */
    @Column(name = "bibliography_information_id")
    private Integer bibliographyInformationId;

    /**
     * A dating ID.
     */
    @Column(name = "dating_id")
    private Integer datingId;

    /**
     * Order string of a dating.
     */
    @Column(name = "dating_order_string")
    private String datingOrderString;

    /**
     * Start year of a dating.
     */
    @Column(name = "dating_start_year")
    private Integer datingStartYear;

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
     * End page of a text.
     */
    @Column(name = "end_page")
    private Integer endPage;

    /**
     * A language geography ID.
     */
    @Column(name = "lang_geo_id")
    private Integer langGeoId;

    /**
     * Area of a language geography object.
     */
    @Column(name = "lang_geo_area")
    private String langGeoArea;

    /**
     * A language geography code.
     */
    @Column(name = "lang_geo_code_1")
    private Integer langGeoCode1;

    /**
     * A language geography code.
     */
    @Column(name = "lang_geo_code_2")
    private Integer langGeoCode2;

    /**
     * A language geography point.
     */
    @Column(name = "lang_geo_point")
    private String langGeoPoint;

    /**
     * Text representation of a language geography object.
     */
    @Column(name = "lang_geo_string")
    private String langGeoString;

    /**
     * Subarea of a language geography object.
     */
    @Column(name = "lang_geo_subarea")
    private String langGeoSubarea;

    /**
     * Subsubarea of a language geography object.
     */
    @Column(name = "lang_geo_subsubarea")
    private String langGeoSubsubarea;

    /**
     * Origin of bibliography entry.
     */
    @Column(name = "origin")
    @Enumerated(EnumType.STRING)
    private BibliographyOrigin.Origin origin;

    /**
     * Text representation of start page and end page.
     */
    @Column(name = "page_numbers")
    private String pageNumbers;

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
     * Source siglum of a text.
     */
    @Column(name = "source_siglum")
    private String sourceSiglum;

    /**
     * Source siglum of a text with tags.
     */
    @Column(name = "source_siglum_tagged")
    private String sourceSiglumTagged;

    /**
     * ID of an associated stamp.
     */
    @Column(name = "stamp_id")
    private Integer stampId;

    /**
     * Text of an associated stamp.
     */
    @Column(name = "stamp_text")
    private String stampText;

    /**
     * Start page of a text.
     */
    @Column(name = "start_page")
    private Integer startPage;

    /**
     * Constructs a composite bibliography object.
     */
    public CompositeBibliography() {}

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
     * Return the ID of a bibliography datum object.
     *
     * @return An ID.
     */
    public Integer getBibliographyDatumId() {
        return bibliographyDatumId;
    }

    /**
     * Sets the ID of a bibliography datum object.
     *
     * @param bibliographyDatumId an ID
     */
    public void setBibliographyDatumId(Integer bibliographyDatumId) {
        this.bibliographyDatumId = bibliographyDatumId;
    }

    /**
     * Returns the ID of a bibliography object.
     *
     * @return An ID.
     */
    public Integer getBibliographyId() {
        return bibliographyId;
    }

    /**
     * Sets the ID of a bibliography object.
     *
     * @param bibliographyId an ID
     */
    public void setBibliographyId(Integer bibliographyId) {
        this.bibliographyId = bibliographyId;
    }

    /**
     * Returns a bibliography information ID.
     *
     * @return An ID.
     */
    public Integer getBibliographyInformationId() {
        return bibliographyInformationId;
    }

    /**
     * Sets a bibliography information ID.
     *
     * @param bibliographyInformationId an ID
     */
    public void setBibliographyInformationId(Integer bibliographyInformationId) {
        this.bibliographyInformationId = bibliographyInformationId;
    }

    /**
     * Returns the ID of a dating object.
     *
     * @return An ID.
     */
    public Integer getDatingId() {
        return datingId;
    }

    /**
     * Sets the ID of a dating object.
     *
     * @param datingId an ID
     */
    public void setDatingId(Integer datingId) {
        this.datingId = datingId;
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
     * Returns the start year of a dating.
     *
     * @return A start year.
     */
    public Integer getDatingStartYear() {
        return datingStartYear;
    }

    /**
     * Sets the start year of a dating.
     *
     * @param datingStartYear a start year
     */
    public void setDatingStartYear(Integer datingStartYear) {
        this.datingStartYear = datingStartYear;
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
     * Returns the end page of a text.
     *
     * @return A page number.
     */
    public Integer getEndPage() {
        return endPage;
    }

    /**
     * Sets the end page of a text.
     *
     * @param endPage a page number
     */
    public void setEndPage(Integer endPage) {
        this.endPage = endPage;
    }

    /**
     * Returns the ID of a language geography object.
     *
     * @return An ID.
     */
    public Integer getLangGeoId() {
        return langGeoId;
    }

    /**
     * Sets the ID of a language geography object.
     *
     * @param langGeoId an ID
     */
    public void setLangGeoId(Integer langGeoId) {
        this.langGeoId = langGeoId;
    }

    /**
     * Returns the rea of a language geography object.
     *
     * @return An area string.
     */
    public String getLangGeoArea() {
        return langGeoArea;
    }

    /**
     * Sets the area of a language geography object.
     *
     * @param langGeoArea an area string
     */
    public void setLangGeoArea(String langGeoArea) {
        this.langGeoArea = langGeoArea;
    }

    /**
     * Returns the primary code of a language geography object.
     *
     * @return A language geography code.
     */
    public Integer getLangGeoCode1() {
        return langGeoCode1;
    }

    /**
     * Sets the primary code of a language geography object.
     *
     * @param langGeoCode1 language geography code
     */
    public void setLangGeoCode1(Integer langGeoCode1) {
        this.langGeoCode1 = langGeoCode1;
    }

    /**
     * Returns the secondary code of a language geography object.
     *
     * @return A language geography code.
     */
    public Integer getLangGeoCode2() {
        return langGeoCode2;
    }

    /**
     * Sets the secondary code of a language geography object.
     *
     * @param langGeoCode2 language geography code
     */
    public void setLangGeoCode2(Integer langGeoCode2) {
        this.langGeoCode2 = langGeoCode2;
    }

    /**
     * Returns the point of a language geography object.
     *
     * @return A language geography point.
     */
    public String getLangGeoPoint() {
        return langGeoPoint;
    }

    /**
     * Sets the point of a language geography object.
     *
     * @param langGeoPoint language geography point
     */
    public void setLangGeoPoint(String langGeoPoint) {
        this.langGeoPoint = langGeoPoint;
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
     * Returns the subarea of a language geography object.
     *
     * @return An area string.
     */
    public String getLangGeoSubarea() {
        return langGeoSubarea;
    }

    /**
     * Sets the subarea of a language geography object.
     *
     * @param langGeoSubarea an area string
     */
    public void setLangGeoSubarea(String langGeoSubarea) {
        this.langGeoSubarea = langGeoSubarea;
    }

    /**
     * Returns the subsubarea of a language geography object.
     *
     * @return An area string.
     */
    public String getLangGeoSubsubarea() {
        return langGeoSubsubarea;
    }

    /**
     * Sets the subsubarea of a language geography object.
     *
     * @param langGeoSubsubarea an area string
     */
    public void setLangGeoSubsubarea(String langGeoSubsubarea) {
        this.langGeoSubsubarea = langGeoSubsubarea;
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
     * Returns the text representation of start page and end page.
     *
     * @return A page number string.
     */
    public String getPageNumbers() {
        return pageNumbers;
    }

    /**
     * Sets the text representation of start page and end page.
     *
     * @param pageNumbers a page number string
     */
    public void setPageNumbers(String pageNumbers) {
        this.pageNumbers = pageNumbers;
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

    /**
     * Returns the source siglum of a text.
     *
     * @return A siglum string.
     */
    public String getSourceSiglum() {
        return sourceSiglum;
    }

    /**
     * Sets the source siglum of a text.
     *
     * @param sourceSiglum a siglum string
     */
    public void setSourceSiglum(String sourceSiglum) {
        this.sourceSiglum = sourceSiglum;
    }

    /**
     * Returns the source siglum of a text with tags.
     *
     * @return A siglum string.
     */
    public String getSourceSiglumTagged() {
        return sourceSiglumTagged;
    }

    /**
     * Sets the source siglum of a text with tags.
     *
     * @param sourceSiglumTagged a siglum string
     */
    public void setSourceSiglumTagged(String sourceSiglumTagged) {
        this.sourceSiglumTagged = sourceSiglumTagged;
    }

    /**
     * Returns the start page of a text.
     *
     * @return A page number.
     */
    public Integer getStartPage() {
        return startPage;
    }

    /**
     * Sets the start page of a text.
     *
     * @param startPage a page number
     */
    public void setStartPage(Integer startPage) {
        this.startPage = startPage;
    }

    /**
     * Returns the ID of an associated stamp.
     *
     * @return An ID.
     */
    public Integer getStampId() {
        return stampId;
    }

    /**
     * Sets the ID of an associated stamp.
     *
     * @param stampId an ID
     */
    public void setStampId(Integer stampId) {
        this.stampId = stampId;
    }

    /**
     * Returns the text of an associated stamp.
     *
     * @return A string.
     */
    public String getStampText() {
        return stampText;
    }

    /**
     * Sets the text of an associated stamp.
     *
     * @param stampText a string
     */
    public void setStampText(String stampText) {
        this.stampText = stampText;
    }
}
