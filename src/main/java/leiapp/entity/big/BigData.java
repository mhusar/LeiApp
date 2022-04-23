package leiapp.entity.big;

import com.fasterxml.jackson.annotation.JsonIgnore;
import leiapp.data.DatedEntity;
import org.hibernate.annotations.NaturalId;
import org.hibernate.annotations.OptimisticLockType;
import org.hibernate.annotations.OptimisticLocking;

import javax.persistence.*;
import java.io.Serializable;
import java.util.Objects;
import java.util.StringJoiner;
import java.util.UUID;

/**
 * Represents data of the BiG table.
 */
@Entity
@OptimisticLocking(type = OptimisticLockType.VERSION)
@Table(name = "big_data")
public class BigData extends DatedEntity implements Serializable {
    /**
     * ID associated with a data entity.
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
     * Dating of a data entity.
     */
    @Column(name = "dating")
    private String dating;

    /**
     * Description of a data entity.
     */
    @Column(name = "description", length = 3000)
    private String description;

    /**
     * Information about a data entity.
     */
    @Column(name = "information", length = 10000)
    private String information;

    /**
     * Indicates if an entity is from BiG.
     */
    @Column(name = "is_big")
    private Boolean isBig;

    /**
     * Language geography area.
     */
    @Column(name = "lang_geo_area")
    private String langGeoArea;

    /**
     * Language geography code.
     */
    @Column(name = "lang_geo_code")
    private String langGeoCode;

    /**
     * Language geography end page.
     */
    @Column(name = "lang_geo_end")
    private String langGeoEnd;

    /**
     * Language geography string in source.
     */
    @Column(name = "lang_geo_in_source")
    private String langGeoInSource;

    /**
     * Language geography area of an entity.
     */
    @Column(name = "lang_geo_point")
    private String langGeoPoint;

    /**
     * Language geography start page.
     */
    @Column(name = "lang_geo_start")
    private String langGeoStart;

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
     * ID belonging to a siglum. More than one row may exist for an ID.
     */
    @Column(name = "siglum_id")
    private Integer siglumId;

    /**
     * An ID stamped on paper.
     */
    @Column(name = "stamp_id")
    private String stampId;

    /**
     * Type of data.
     */
    @Enumerated(EnumType.STRING)
    @Column(name = "type", nullable = false)
    private DataType.Type type;

    /**
     * Creates an instance of BiG data.
     */
    public BigData() {
        uuid = UUID.randomUUID().toString();
    }

    /**
     * Returns the ID associated with data.
     *
     * @return Primary key of data.
     */
    public Integer getId() {
        return id;
    }

    /**
     * Sets the ID of data.
     *
     * @param id ID of data
     */
    @SuppressWarnings({"unused", "SameParameterValue"})
    void setId(Integer id) {
        this.id = id;
    }

    /**
     * Returns the UUID of data.
     *
     * @return UUID of data.
     */
    public String getUuid() {
        return uuid;
    }

    /**
     * Sets the UUID of data.
     *
     * @param uuid the UUID of data
     */
    @SuppressWarnings("unused")
    public void setUuid(String uuid) {
        this.uuid = uuid;
    }

    /**
     * Returns the version of data.
     *
     * @return Version number of data.
     */
    @SuppressWarnings("unused")
    Long getVersion() {
        return version;
    }

    /**
     * Sets the version number of data.
     *
     * @param version version number of data
     */
    @SuppressWarnings({"unused", "SameParameterValue"})
    void setVersion(Long version) {
        this.version = version;
    }

    /**
     * Returns dating of a data entity.
     *
     * @return A dating string.
     */
    public String getDating() {
        return dating;
    }

    /**
     * Sets dating of a data entity.
     *
     * @param dating a dating string
     */
    public void setDating(String dating) {
        this.dating = dating;
    }

    /**
     * Returns the description of a data entity.
     *
     * @return A description string.
     */
    public String getDescription() {
        return description;
    }

    /**
     * Sets the description of a data entity.
     *
     * @param description a description string
     */
    public void setDescription(String description) {
        this.description = description;
    }

    /**
     * Returns information about a data entity.
     *
     * @return A JSON string.
     */
    public String getInformation() {
        return information;
    }

    /**
     * Sets information about a data entity.
     *
     * @param information a JSON string
     */
    public void setInformation(String information) {
        this.information = information;
    }

    /**
     * Indicates whether data is from the BiG.
     *
     * @return True or false.
     */
    public Boolean getIsBig() {
        return isBig;
    }

    /**
     * Sets whether data is from the BiG.
     *
     * @param big true of false
     */
    public void setIsBig(Boolean big) {
        isBig = big;
    }

    /**
     * Returns the language geography area.
     *
     * @return An area string.
     */
    public String getLangGeoArea() {
        return langGeoArea;
    }

    /**
     * Sets the language geography area.
     *
     * @param langGeoArea an area string
     */
    public void setLangGeoArea(String langGeoArea) {
        this.langGeoArea = langGeoArea;
    }

    /**
     * Returns the language geography code.
     *
     * @return A code.
     */
    public String getLangGeoCode() {
        return langGeoCode;
    }

    /**
     * Sets the language geography code.
     *
     * @param langGeoCode a code
     */
    public void setLangGeoCode(String langGeoCode) {
        this.langGeoCode = langGeoCode;
    }

    /**
     * Returns the language geography end page.
     *
     * @return A page string.
     */
    public String getLangGeoEnd() {
        return langGeoEnd;
    }

    /**
     * Sets the language geography end page.
     *
     * @param langGeoEnd a page string
     */
    public void setLangGeoEnd(String langGeoEnd) {
        this.langGeoEnd = langGeoEnd;
    }

    /**
     * Returns the language geography string in source.
     *
     * @return A string.
     */
    public String getLangGeoInSource() {
        return langGeoInSource;
    }

    /**
     * Sets the language geography string in source.
     *
     * @param langGeoInSource a string
     */
    public void setLangGeoInSource(String langGeoInSource) {
        this.langGeoInSource = langGeoInSource;
    }

    /**
     * Returns the language geography point.
     *
     * @return A point string.
     */
    public String getLangGeoPoint() {
        return langGeoPoint;
    }

    /**
     * Sets the language geography point.
     *
     * @param langGeoPoint a point string
     */
    public void setLangGeoPoint(String langGeoPoint) {
        this.langGeoPoint = langGeoPoint;
    }

    /**
     * Returns the language geography start page.
     *
     * @return An page string.
     */
    public String getLangGeoStart() {
        return langGeoStart;
    }

    /**
     * Sets the language geography start page.
     *
     * @param langGeoStart a page string
     */
    public void setLangGeoStart(String langGeoStart) {
        this.langGeoStart = langGeoStart;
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
     * Returns the siglum ID.
     *
     * @return A siglum ID.
     */
    public Integer getSiglumId() {
        return siglumId;
    }

    /**
     * Sets the siglum ID.
     *
     * @param siglumId a siglum ID
     */
    public void setSiglumId(Integer siglumId) {
        this.siglumId = siglumId;
    }

    /**
     * Returns the stamp ID.
     *
     * @return A stamp ID.
     */
    public String getStampId() {
        return stampId;
    }

    /**
     * Sets the stamp ID.
     *
     * @param stampId a stamp ID
     */
    public void setStampId(String stampId) {
        this.stampId = stampId;
    }

    /**
     * Returns the data type.
     *
     * @return A data type.
     */
    public DataType.Type getType() {
        return type;
    }

    /**
     * Sets a data type.
     *
     * @param type a data type
     */
    public void setType(DataType.Type type) {
        this.type = type;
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
        if (!(object instanceof BigData))
            return false;

        BigData bigData = (BigData) object;
        return Objects.equals(uuid, bigData.getUuid());
    }

    /**
     * Returns a hash code value for data.
     *
     * @return A hash code value for data.
     */
    @Override
    public final int hashCode() {
        return uuid.hashCode();
    }

    /**
     * Returns a string representation of a BigData object.
     *
     * @return A string value for data.
     */
    @Override
    public String toString() {
        return new StringJoiner(", ", BigData.class.getSimpleName() + "[", "]")
                .add("id=" + id)
                .add("uuid='" + uuid + "'")
                .add("version=" + version)
                .add("dating='" + dating + "'")
                .add("description='" + description + "'")
                .add("information='" + information + "'")
                .add("isBig=" + isBig)
                .add("langGeoArea='" + langGeoArea + "'")
                .add("langGeoCode='" + langGeoCode + "'")
                .add("langGeoEnd='" + langGeoEnd + "'")
                .add("langGeoInSource='" + langGeoInSource + "'")
                .add("langGeoPoint='" + langGeoPoint + "'")
                .add("langGeoStart='" + langGeoStart + "'")
                .add("leiSiglum='" + leiSiglum + "'")
                .add("rowId=" + rowId)
                .add("siglumId=" + siglumId)
                .add("stampId='" + stampId + "'")
                .add("type='" + type + "'")
                .toString();
    }
}
