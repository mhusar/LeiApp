package leiapp.entity.bibliography;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonIgnore;
import leiapp.data.DatedEntity;
import leiapp.entity.dating.Dating;
import leiapp.entity.geography.LangGeo;
import org.hibernate.annotations.NaturalId;
import org.hibernate.annotations.OptimisticLockType;
import org.hibernate.annotations.OptimisticLocking;
import org.hibernate.annotations.SortNatural;

import javax.persistence.*;
import java.io.Serializable;
import java.net.URL;
import java.util.*;

/**
 * Represents data belonging to a bibliography entity.
 */
@Entity
@OptimisticLocking(type = OptimisticLockType.VERSION)
@Table(name = "bibliography_datum", uniqueConstraints = {
        @UniqueConstraint(columnNames = {
                "bibliography_id", "end_page", "siglum_dated", "siglum_location", "source_siglum_tagged", "start_page"
        })
})
public class BibliographyDatum extends DatedEntity implements Serializable {
    /**
     * ID associated with a bibliography datum.
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    /**
     * A UUID used to distinguish data.
     */
    @NaturalId
    @Column(name = "uuid", nullable = false, unique = true)
    @JsonIgnore
    private String uuid;

    /**
     * Version number field used for optimistic locking.
     */
    @Column(name = "version")
    @Version
    private Long version;

    /**
     * End page of a text.
     */
    @Column(name = "end_page")
    private Integer endPage;

    /**
     * A hyperlink.
     */
    @Column(name = "hyperlink")
    private String hyperlink;

    /**
     * Notes.
     */
    @Column(name = "notes", length = 8000)
    private String notes;

    /**
     * Information about page numbering.
     */
    @Column(name = "page_number_information")
    private String pageNumberInformation;

    /**
     * Indicates if a page number is needed after a siglum.
     */
    @Column(name = "page_number_needed", nullable = false)
    private Boolean pageNumberNeeded;

    /**
     * A text representation of start page and end page.
     */
    @Column(name = "page_numbers")
    private String pageNumbers;

    /**
     * Determines if a siglum is dated.
     */
    @Column(name = "siglum_dated", nullable = false)
    private Boolean siglumDated;

    /**
     * Location of a siglum.
     */
    @Column(name = "siglum_location")
    private String siglumLocation;

    /**
     * Source siglum string.
     */
    @Column(name = "source_siglum")
    private String sourceSiglum;

    /**
     * Source siglum string with tags.
     */
    @Column(name = "source_siglum_tagged")
    private String sourceSiglumTagged;

    /**
     * Start page of a text.
     */
    @Column(name = "start_page")
    private Integer startPage;

    /**
     * The bibliography entity a bibliography datum is attached to.
     */
    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "bibliography_id", nullable = false)
    private Bibliography bibliography;

    /**
     * Information about bibliography entries.
     */
    @OneToOne(cascade = { CascadeType.MERGE, CascadeType.PERSIST })
    @JoinColumn(name = "information_id")
    private BibliographyInformation information;

    /**
     * Datings of a bibliography datum.
     */
    @OneToMany(cascade = { CascadeType.MERGE, CascadeType.PERSIST }, fetch = FetchType.LAZY)
    @JoinTable(name = "bibliography_datum__dating",
            joinColumns = {@JoinColumn(name = "bibliography_datum_id")},
            inverseJoinColumns = {@JoinColumn(name = "dating_id")})
    @OrderBy("orderString")
    private final List<Dating> datings = new ArrayList<>();

    /**
     * A list of hyperlinks.
     */
    @CollectionTable(name="bibliography_datum__hyperlink", joinColumns = {@JoinColumn(name = "bibliography_datum_id")})
    @Column(name="hyperlink", length = 1000)
    @ElementCollection(fetch = FetchType.LAZY)
    @JsonFormat(with = JsonFormat.Feature.ACCEPT_SINGLE_VALUE_AS_ARRAY)
    @SortNatural
    private final List<URL> hyperlinks = new ArrayList<>();

    /**
     * Bibliographical IDs used to link external data.
     */
    @CollectionTable(name="bibliography_datum__id", joinColumns = {@JoinColumn(name = "bibliography_datum_id")})
    @Column(name="id")
    @ElementCollection(fetch = FetchType.LAZY)
    @JsonFormat(with = JsonFormat.Feature.ACCEPT_SINGLE_VALUE_AS_ARRAY)
    @SortNatural
    private final List<String> ids = new ArrayList<>();

    /**
     * Language geography objects of a bibliography datum.
     */
    @ManyToMany(cascade = { CascadeType.MERGE }, fetch = FetchType.LAZY)
    @JoinTable(name = "bibliography_datum__lang_geo",
            joinColumns = {@JoinColumn(name = "bibliography_datum_id")},
            inverseJoinColumns = {@JoinColumn(name = "lang_geo_id")})
    @OrderBy("code, area, subarea, point")
    private final List<LangGeo> langGeos = new ArrayList<>();

    /**
     * Creates an instance of a bibliography datum.
     */
    public BibliographyDatum() {
        uuid = UUID.randomUUID().toString();
    }

    /**
     * Updates source siglum and the text representation of start page and end page.
     */
    @PrePersist
    @PreUpdate
    public void update() {
        if (sourceSiglumTagged != null) {
            sourceSiglum = sourceSiglumTagged.replaceAll("</?(page|stanza|verse|var)>", "");
        } else {
            sourceSiglum = null;
        }

        if (startPage != null) {
            StringJoiner stringJoiner = new StringJoiner("–").add(String.valueOf(startPage));

            if (endPage != null && endPage > startPage) {
                stringJoiner.add(String.valueOf(endPage));
            }

            pageNumbers = stringJoiner.toString();
        } else {
            pageNumbers = null;
        }
    }

    /**
     * Returns the ID associated with a bibliography datum.
     *
     * @return Primary key of a bibliography datum.
     */
    public Integer getId() {
        return id;
    }

    /**
     * Sets the ID of a bibliography datum.
     *
     * @param id ID of a bibliography datum
     */
    @SuppressWarnings({"unused", "SameParameterValue"})
    void setId(Integer id) {
        this.id = id;
    }

    /**
     * Returns the UUID of a bibliography datum.
     *
     * @return UUID of a bibliography datum.
     */
    public String getUuid() {
        return uuid;
    }

    /**
     * Sets the UUID of a bibliography datum.
     *
     * @param uuid the UUID of a bibliography datum
     */
    @SuppressWarnings("unused")
    public void setUuid(String uuid) {
        this.uuid = uuid;
    }

    /**
     * Returns the version of a bibliography datum.
     *
     * @return Version number of a bibliography datum.
     */
    @SuppressWarnings("unused")
    Long getVersion() {
        return version;
    }

    /**
     * Sets the version number of a bibliography datum.
     *
     * @param version version number of a bibliography datum
     */
    @SuppressWarnings({"unused", "SameParameterValue"})
    void setVersion(Long version) {
        this.version = version;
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
     * Returns a hyperlink.
     *
     * @return A hyperlink string.
     */
    public String getHyperlink() {
        return hyperlink;
    }

    /**
     * Sets a hyperlink.
     *
     * @param hyperlink a hyperlink string
     */
    public void setHyperlink(String hyperlink) {
        this.hyperlink = hyperlink;
    }

    /**
     * Returns the notes text of a bibliography datum.
     *
     * @return A warning text or null.
     */
    public String getNotes() {
        return notes;
    }

    /**
     * Sets the notes text of a bibliography datum.
     *
     * @param notes a text with notes
     */
    public void setNotes(String notes) {
        this.notes = notes;
    }

    /**
     * Returns information about page numbering.
     *
     * @return A string or null.
     */
    public String getPageNumberInformation() {
        return pageNumberInformation;
    }

    /**
     * Sets information about page numbering.
     *
     * @param pageNumberInformation an information string
     */
    public void setPageNumberInformation(String pageNumberInformation) {
        this.pageNumberInformation = pageNumberInformation;
    }

    /**
     * Determines if a page number is needed.
     *
     * @return A boolean value.
     */
    public Boolean getPageNumberNeeded() {
        return pageNumberNeeded;
    }

    /**
     * Sets if a page number is needed.
     *
     * @param pageNumberNeeded a boolean value
     */
    public void setPageNumberNeeded(Boolean pageNumberNeeded) {
        this.pageNumberNeeded = pageNumberNeeded;
    }

    /**
     * Returns the text representation of start page and end page.
     *
     * @return A string.
     */
    public String getPageNumbers() {
        return pageNumbers;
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
     * Returns the location of a siglum.
     *
     * @return A location string or null.
     */
    public String getSiglumLocation() {
        return siglumLocation;
    }

    /**
     * Sets the location of a siglum.
     *
     * @param siglumLocation a location string
     */
    public void setSiglumLocation(String siglumLocation) {
        this.siglumLocation = siglumLocation;
    }

    /**
     * Returns the source siglum.
     *
     * @return A siglum string.
     */
    public String getSourceSiglum() {
        return sourceSiglum;
    }

    /**
     * Returns the source siglum with tags.
     *
     * @return A siglum string.
     */
    public String getSourceSiglumTagged() {
        return sourceSiglumTagged;
    }

    /**
     * Sets the source siglum with tags.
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
     * Returns the bibliography entity a bibliography datum is attached to.
     *
     * @return A bibliography entity.
     */
    public Bibliography getBibliography() {
        return bibliography;
    }

    /**
     * Sets the bibliography entity a bibliography datum is attached to.
     *
     * @param bibliography a bibliography entity
     */
    public void setBibliography(Bibliography bibliography) {
        this.bibliography = bibliography;
    }

    /**
     * Returns information about a bibliography datum.
     *
     * @return An information object or null.
     */
    public BibliographyInformation getInformation() {
        return information;
    }

    /**
     * Sets information of a bibliography datum.
     *
     * @param information an information object
     */
    public void setInformation(BibliographyInformation information) {
        this.information = information;
    }

    /**
     * Returns datings of a bibliography datum.
     *
     * @return A list of datings.
     */
    public List<Dating> getDatings() {
        return datings;
    }

    /**
     * Returns a list of hyperlinks.
     *
     * @return A list of hyperlinks.
     */
    public List<URL> getHyperlinks() {
        return hyperlinks;
    }

    /**
     * Returns bibliographical IDs.
     *
     * @return A list of bibliographical IDs.
     */
    public List<String> getIds() {
        return ids;
    }

    /**
     * Returns the language geography objects of a bibliography datum.
     *
     * @return A list of language geography objects.
     */
    public List<LangGeo> getLangGeos() {
        return langGeos;
    }

    /**
     * Indicates if some other object is equal to this one.
     *
     * @param object the reference object with which to compare
     * @return True if this object is the same as the object argument; false otherwise.
     */
    @Override
    public final boolean equals(Object object) {
        if (this == object)
            return true;
        if (!(object instanceof BibliographyDatum))
            return false;

        BibliographyDatum bibliographyDatum = (BibliographyDatum) object;
        return Objects.equals(uuid, bibliographyDatum.getUuid());
    }

    /**
     * Returns a hash code value for a bibliography datum.
     *
     * @return A hash code value for a bibliography datum.
     */
    @Override
    public final int hashCode() {
        return uuid.hashCode();
    }

    /**
     * Returns a string representation of a bibliography datum.
     *
     * @return A string value for a bibliography datum.
     */
    @Override
    public String toString() {
        return new StringJoiner(", ", BibliographyDatum.class.getSimpleName() + "[", "]")
                .add("id=" + id)
                .add("uuid='" + uuid + "'")
                .add("version=" + version)
                .add("endPage=" + endPage)
                .add("hyperlink='" + hyperlink + "'")
                .add("notes='" + notes + "'")
                .add("pageNumberInformation='" + pageNumberInformation + "'")
                .add("pageNumberNeeded=" + pageNumberNeeded)
                .add("pageNumbers='" + pageNumbers + "'")
                .add("siglumDated=" + siglumDated)
                .add("siglumLocation='" + siglumLocation + "'")
                .add("sourceSiglum='" + sourceSiglum + "'")
                .add("sourceSiglumTagged='" + sourceSiglumTagged + "'")
                .add("startPage=" + startPage)
                .toString();
    }
}
