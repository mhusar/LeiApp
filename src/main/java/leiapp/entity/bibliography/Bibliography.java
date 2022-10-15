package leiapp.entity.bibliography;

import com.fasterxml.jackson.annotation.JsonIgnore;
import leiapp.data.DatedEntity;
import leiapp.entity.dating.Dating;
import leiapp.entity.geography.LangGeo;
import org.hibernate.annotations.NaturalId;
import org.hibernate.annotations.OptimisticLockType;
import org.hibernate.annotations.OptimisticLocking;

import javax.persistence.*;
import java.io.Serializable;
import java.util.List;
import java.util.Objects;
import java.util.StringJoiner;
import java.util.UUID;

/**
 * Represents a bibliography entry.
 */
@Entity
@OptimisticLocking(type = OptimisticLockType.VERSION)
@Table(name = "bibliography")
public class Bibliography extends DatedEntity implements Serializable {
    /**
     * ID associated with a bibliography entry.
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    /**
     * A UUID used to distinguish entries.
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
     * Description of a bibliography entry.
     */
    @Column(name = "description", length = 3000)
    private String description;

    /**
     * A hyperlink.
     */
    @Column(name = "hyperlink")
    private String hyperlink;

    /**
     * Information about a bibliography entry.
     */
    @Column(name = "information", length = 10000)
    private String information;

    /**
     * A LEI siglum.
     */
    @Column(name = "lei_siglum")
    private String leiSiglum;

    /**
     * ID of the row in the source table.
     */
    @Column(name = "row_id", nullable = false, unique = true)
    private Integer rowId;

    /**
     * Siglum string in source.
     */
    @Column(name = "siglum_in_source")
    private String siglumInSource;

    /**
     * Siglum in source end page.
     */
    @Column(name = "siglum_in_source_end")
    private String siglumInSourceEnd;

    /**
     * Siglum in source start page.
     */
    @Column(name = "siglum_in_source_start")
    private String siglumInSourceStart;

    /**
     * Type of bibliography entry.
     */
    @Enumerated(EnumType.STRING)
    @Column(name = "type", nullable = false)
    private BibliographyType.Type type;

    /**
     * Dating of a bibliography entry.
     */
    @OneToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "dating_id")
    private Dating dating;

    /**
     * A list of allowed language geography objects.
     */
    @ManyToMany(cascade = { CascadeType.MERGE, CascadeType.PERSIST }, fetch = FetchType.LAZY)
    @JoinTable(name = "bibliography__lang_geo",
            joinColumns = {@JoinColumn(name = "bibliography_id")},
            inverseJoinColumns = {@JoinColumn(name = "lang_geo_id")})
    @OrderBy("code")
    private List<LangGeo> langGeos;

    /**
     * Creates an instance of a bibliography entry.
     */
    public Bibliography() {
        uuid = UUID.randomUUID().toString();
    }

    /**
     * Returns the ID associated with a bibliography entry.
     *
     * @return Primary key of a bibliography entry.
     */
    public Integer getId() {
        return id;
    }

    /**
     * Sets the ID of a bibliography entry.
     *
     * @param id ID of a bibliography entry
     */
    @SuppressWarnings({"unused", "SameParameterValue"})
    void setId(Integer id) {
        this.id = id;
    }

    /**
     * Returns the UUID of a bibliography entry.
     *
     * @return UUID of a bibliography entry.
     */
    public String getUuid() {
        return uuid;
    }

    /**
     * Sets the UUID of a bibliography entry.
     *
     * @param uuid the UUID of a bibliography entry
     */
    @SuppressWarnings("unused")
    public void setUuid(String uuid) {
        this.uuid = uuid;
    }

    /**
     * Returns the version of a bibliography entry.
     *
     * @return Version number of a bibliography entry.
     */
    @SuppressWarnings("unused")
    Long getVersion() {
        return version;
    }

    /**
     * Sets the version number of a bibliography entry.
     *
     * @param version version number of a bibliography entry
     */
    @SuppressWarnings({"unused", "SameParameterValue"})
    void setVersion(Long version) {
        this.version = version;
    }

    /**
     * Returns the description of a bibliography entry.
     *
     * @return A description string.
     */
    public String getDescription() {
        return description;
    }

    /**
     * Sets the description of a bibliography entry.
     *
     * @param description a description string
     */
    public void setDescription(String description) {
        this.description = description;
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
     * Returns information about a bibliography entry.
     *
     * @return A JSON string.
     */
    public String getInformation() {
        return information;
    }

    /**
     * Sets information about a bibliography entry.
     *
     * @param information a JSON string
     */
    public void setInformation(String information) {
        this.information = information;
    }

    /**
     * Returns the LEI siglum.
     *
     * @return An siglum string.
     */
    public String getLeiSiglum() {
        return leiSiglum;
    }

    /**
     * Sets the LEI siglum.
     *
     * @param leiSiglum a siglum string
     */
    public void setLeiSiglum(String leiSiglum) {
        this.leiSiglum = leiSiglum;
    }

    /**
     * Returns the row ID.
     *
     * @return A row ID.
     */
    public Integer getRowId() {
        return rowId;
    }

    /**
     * Sets the row ID.
     *
     * @param rowId a row ID
     */
    public void setRowId(Integer rowId) {
        this.rowId = rowId;
    }

    /**
     * Returns the siglum in source.
     *
     * @return A string.
     */
    public String getSiglumInSource() {
        return siglumInSource;
    }

    /**
     * Sets the siglum in source.
     *
     * @param siglumInSource a string
     */
    public void setSiglumInSource(String siglumInSource) {
        this.siglumInSource = siglumInSource;
    }

    /**
     * Returns the siglum in source end page.
     *
     * @return A page string.
     */
    public String getSiglumInSourceEnd() {
        return siglumInSourceEnd;
    }

    /**
     * Sets the siglum in source end page.
     *
     * @param siglumInSourceEnd a page string
     */
    public void setSiglumInSourceEnd(String siglumInSourceEnd) {
        this.siglumInSourceEnd = siglumInSourceEnd;
    }

    /**
     * Returns the siglum in source start page.
     *
     * @return A page string.
     */
    public String getSiglumInSourceStart() {
        return siglumInSourceStart;
    }

    /**
     * Sets the siglum in source start page.
     *
     * @param siglumInSourceStart a page string
     */
    public void setSiglumInSourceStart(String siglumInSourceStart) {
        this.siglumInSourceStart = siglumInSourceStart;
    }

    /**
     * Returns the bibliography entry type.
     *
     * @return A bibliography entry type.
     */
    public BibliographyType.Type getType() {
        return type;
    }

    /**
     * Sets a bibliography entry type.
     *
     * @param type a bibliography entry type
     */
    public void setType(BibliographyType.Type type) {
        this.type = type;
    }

    /**
     * Returns dating of a bibliography entry.
     *
     * @return A dating object.
     */
    public Dating getDating() {
        return dating;
    }

    /**
     * Sets dating of a bibliography entry.
     *
     * @param dating a dating object
     */
    public void setDating(Dating dating) {
        this.dating = dating;
    }

    /**
     * Returns language geography objects.
     *
     * @return A list of language geography objects.
     */
    public List<LangGeo> getLangGeos() {
        return langGeos;
    }

    /**
     * Sets language geography objects.
     *
     * @param langGeos a list of language geography objects
     */
    public void setLangGeos(List<LangGeo> langGeos) {
        this.langGeos = langGeos;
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
        if (!(object instanceof Bibliography))
            return false;

        Bibliography bibliography = (Bibliography) object;
        return Objects.equals(uuid, bibliography.getUuid());
    }

    /**
     * Returns a hash code value for a bibliography entry.
     *
     * @return A hash code value for a bibliography entry.
     */
    @Override
    public final int hashCode() {
        return uuid.hashCode();
    }

    /**
     * Returns a string representation of a bibliography entry.
     *
     * @return A string value for a bibliography entry.
     */
    @Override
    public String toString() {
        return new StringJoiner(", ", Bibliography.class.getSimpleName() + "[", "]")
                .add("id=" + id)
                .add("uuid='" + uuid + "'")
                .add("version=" + version)
                .add("description='" + description + "'")
                .add("hyperlink='" + hyperlink + "'")
                .add("information='" + information + "'")
                .add("leiSiglum='" + leiSiglum + "'")
                .add("rowId=" + rowId)
                .add("siglumInSource='" + siglumInSource + "'")
                .add("siglumInSourceEnd='" + siglumInSourceEnd + "'")
                .add("siglumInSourceStart='" + siglumInSourceStart + "'")
                .add("type=" + type)
                .add("dating=" + dating)
                .add("langGeos=" + langGeos)
                .toString();
    }
}
