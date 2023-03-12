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
    @Column(name = "siglum")
    private String siglum;

    /**
     * ID of the row in the source table.
     */
    @Column(name = "row_id", nullable = false)
    private String rowId;

    /**
     * Siglum string in source.
     */
    @Column(name = "siglum_in_source")
    private String siglumInSource;

    /**
     * Siglum in source end page.
     */
    @Column(name = "end_page")
    private String endPage;

    /**
     * Siglum in source start page.
     */
    @Column(name = "start_page")
    private String startPage;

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
     * Language geography object of a bibliography entry.
     */
    @OneToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "lang_geo_id")
    private LangGeo langGeo;

    /**
     * The supplement a bibliography entity is attached to.
     */
    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "supplement_id", nullable = false)
    private Supplement supplement;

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
    public String getSiglum() {
        return siglum;
    }

    /**
     * Sets the LEI siglum.
     *
     * @param siglum a siglum string
     */
    public void setSiglum(String siglum) {
        this.siglum = siglum;
    }

    /**
     * Returns the row ID.
     *
     * @return A row ID.
     */
    public String getRowId() {
        return rowId;
    }

    /**
     * Sets the row ID.
     *
     * @param rowId a row ID
     */
    public void setRowId(String rowId) {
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
     * Returns the end page of a text.
     *
     * @return A page string.
     */
    public String getEndPage() {
        return endPage;
    }

    /**
     * Sets the end page of a text.
     *
     * @param endPage a page string
     */
    public void setEndPage(String endPage) {
        this.endPage = endPage;
    }

    /**
     * Returns the start page of a text.
     *
     * @return A page string.
     */
    public String getStartPage() {
        return startPage;
    }

    /**
     * Sets the start page of a text.
     *
     * @param startPage a page string
     */
    public void setStartPage(String startPage) {
        this.startPage = startPage;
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
     * Returns the language geography object of a bibliography entry.
     *
     * @return A language geography object.
     */
    public LangGeo getLangGeo() {
        return langGeo;
    }

    /**
     * Sets the language geography object of a bibliography entry.
     *
     * @param langGeo a language geography object
     */
    public void setLangGeos(LangGeo langGeo) {
        this.langGeo = langGeo;
    }

    /**
     * Returns the supplement a bibliography entity is attached to.
     *
     * @return A supplement.
     */
    public Supplement getSupplement() {
        return supplement;
    }

    /**
     * Sets the supplement a bibliography entity is attached to.
     *
     * @param supplement a supplement
     */
    public void setSupplement(Supplement supplement) {
        this.supplement = supplement;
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
                .add("siglum='" + siglum + "'")
                .add("rowId=" + rowId)
                .add("siglumInSource='" + siglumInSource + "'")
                .add("endPage='" + endPage + "'")
                .add("startPage='" + startPage + "'")
                .add("type=" + type)
                .add("dating=" + dating)
                .add("langGeo=" + langGeo)
                .toString();
    }
}
