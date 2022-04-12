package leiapp.entity.geography;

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
 * Represents entities of language geography.
 */
@Entity
@OptimisticLocking(type = OptimisticLockType.VERSION)
@Table(name = "language_geography")
public class LanguageGeography extends DatedEntity implements Serializable {
    /**
     * ID associated with an entity.
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    /**
     * A UUID used to distinguish entities.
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
     * Area of an entity.
     */
    @Column(name = "area", nullable = false)
    private String area;

    /**
     * Current code of an entity.
     */
    @Column(name = "code", nullable = false)
    private String code;

    /**
     * Comment of an entity.
     */
    @Column(name = "comment")
    private String comment;

    /**
     * Language name of an entity.
     */
    @Column(name = "language_name", nullable = false)
    private String languageName;

    /**
     * Language name of an entity (according to LibroGiallo2009).
     */
    @Column(name = "language_name_2009", nullable = false)
    private String languageName2009;

    /**
     * Old area of an entity.
     */
    @Column(name = "old_area")
    private String oldArea;

    /**
     * Old code of an entity (1).
     */
    @Column(name = "old_code_1")
    private String oldCode1;

    /**
     * Old code of an entity (2).
     */
    @Column(name = "old_code_2")
    private String oldCode2;

    /**
     * Old point of an entity.
     */
    @Column(name = "old_point")
    private String oldPoint;

    /**
     * Original code of an entity.
     */
    @Column(name = "original_code")
    private String originalCode;

    /**
     * Point of an entity.
     */
    @Column(name = "point")
    private String point;

    /**
     * Sources of an entity.
     */
    @Column(name = "sources")
    private String sources;

    /**
     * Wikidata class.
     */
    @Column(name="wikidata_class")
    private String wikidataClass;

    /**
     * Wikidata identifier.
     */
    @Column(name="wikidata_id")
    private String wikidataId;

    /**
     * Wikidata label.
     */
    @Column(name="wikidata_label")
    private String wikidataLabel;

    /**
     * Creates an instance of LanguageGeography.
     */
    public LanguageGeography() {
        uuid = UUID.randomUUID().toString();
    }

    /**
     * Returns the ID associated with an entity.
     *
     * @return Primary key of an entity.
     */
    public Integer getId() {
        return id;
    }

    /**
     * Sets the ID of an entity.
     *
     * @param id the ID of entity
     */
    @SuppressWarnings({"unused", "SameParameterValue"})
    void setId(Integer id) {
        this.id = id;
    }

    /**
     * Returns the UUID of an entity.
     *
     * @return UUID of an entity.
     */
    public String getUuid() {
        return uuid;
    }

    /**
     * Sets the UUID of an entity.
     *
     * @param uuid the UUID of an entity
     */
    @SuppressWarnings("unused")
    public void setUuid(String uuid) {
        this.uuid = uuid;
    }

    /**
     * Returns the version of an entity.
     *
     * @return Version number of an entity.
     */
    @SuppressWarnings("unused")
    Long getVersion() {
        return version;
    }

    /**
     * Sets the version number of an entity.
     *
     * @param version version number of an entity
     */
    @SuppressWarnings({"unused", "SameParameterValue"})
    void setVersion(Long version) {
        this.version = version;
    }

    /**
     * Returns the area of an entity.
     *
     * @return Area of an entity.
     */
    public String getArea() {
        return area;
    }

    /**
     * Sets the area of an entity.
     *
     * @param area area of an entity
     */
    public void setArea(String area) {
        this.area = area;
    }

    /**
     * Returns the code of an entity.
     *
     * @return Code of an entity.
     */
    public String getCode() {
        return code;
    }

    /**
     * Sets the code of an entity.
     *
     * @param code code of an entity.
     */
    public void setCode(String code) {
        this.code = code;
    }

    /**
     * Returns the comment of an entity.
     *
     * @return Comment of an entity.
     */
    public String getComment() {
        return comment;
    }

    /**
     * Sets the comment of an entity.
     *
     * @param comment comment of an entity
     */
    public void setComment(String comment) {
        this.comment = comment;
    }

    /**
     * Returns the language name of an entity.
     *
     * @return A language name.
     */
    public String getLanguageName() {
        return languageName;
    }

    /**
     * Sets the language name of an entity.
     *
     * @param languageName a language name
     */
    public void setLanguageName(String languageName) {
        this.languageName = languageName;
    }

    /**
     * Returns the language name of an entity (according to LibroGiallo2009).
     *
     * @return A language name.
     */
    public String getLanguageName2009() {
        return languageName2009;
    }

    /**
     * Sets the language name of an entity (according to LibroGiallo2009).
     *
     * @param languageName2009 a language name
     */
    public void setLanguageName2009(String languageName2009) {
        this.languageName2009 = languageName2009;
    }

    /**
     * Returns the old area of an entity.
     *
     * @return Old area of an entity.
     */
    public String getOldArea() {
        return oldArea;
    }

    /**
     * Sets the old area of an entity.
     *
     * @param oldArea old area of an entity
     */
    public void setOldArea(String oldArea) {
        this.oldArea = oldArea;
    }

    /**
     * Returns the old code of an entity.
     *
     * @return Old code of an entity.
     */
    public String getOldCode1() {
        return oldCode1;
    }

    /**
     * Sets the old code of an entity.
     *
     * @param oldCode1 old code of an entity
     */
    public void setOldCode1(String oldCode1) {
        this.oldCode1 = oldCode1;
    }

    /**
     * Returns the another old code of an entity.
     *
     * @return Old code of an entity.
     */
    public String getOldCode2() {
        return oldCode2;
    }

    /**
     * Sets the another old code of an entity.
     *
     * @param oldCode2 old code of an entity
     */
    public void setOldCode2(String oldCode2) {
        this.oldCode2 = oldCode2;
    }

    /**
     * Returns the old point of an entity.
     *
     * @return Point of an entity.
     */
    public String getOldPoint() {
        return oldPoint;
    }

    /**
     * Sets the old point of an entity.
     *
     * @param oldPoint point of an entity
     */
    public void setOldPoint(String oldPoint) {
        this.oldPoint = oldPoint;
    }

    /**
     * Returns the original code of an entity.
     *
     * @return Original code of an entity.
     */
    public String getOriginalCode() {
        return originalCode;
    }

    /**
     * Sets the original code of an entity.
     *
     * @param originalCode original code of an entity
     */
    public void setOriginalCode(String originalCode) {
        this.originalCode = originalCode;
    }

    /**
     * Returns the point of an entity.
     *
     * @return Point of an entity.
     */
    public String getPoint() {
        return point;
    }

    /**
     * Sets the point of an entity.
     *
     * @param point point of an entity
     */
    public void setPoint(String point) {
        this.point = point;
    }

    /**
     * Returns the sources of an entity.
     *
     * @return Sources of an entity.
     */
    public String getSources() {
        return sources;
    }

    /**
     * Sets the sources of an entity.
     *
     * @param sources sources of an entity
     */
    public void setSources(String sources) {
        this.sources = sources;
    }

    /**
     * Returns the Wikidata class.
     *
     * @return A string or null.
     */
    public String getWikidataClass() {
        return wikidataClass;
    }

    /**
     * Sets the Wikidata class.
     *
     * @param wikidataClass wikidata class
     */
    public void setWikidataClass(String wikidataClass) {
        this.wikidataClass = wikidataClass;
    }

    /**
     * Returns the Wikidata identifier.
     *
     * @return A string or null.
     */
    public String getWikidataId() {
        return wikidataId;
    }

    /**
     * Sets the Wikidata identifier.
     *
     * @param wikidataId Wikidata identifier
     */
    public void setWikidataId(String wikidataId) {
        this.wikidataId = wikidataId;
    }

    /**
     * Returns the Wikidata label.
     *
     * @return A string or null.
     */
    public String getWikidataLabel() {
        return wikidataLabel;
    }

    /**
     * Sets the Wikidata label.
     *
     * @param wikidataLabel wikidata label
     */
    public void setWikidataLabel(String wikidataLabel) {
        this.wikidataLabel = wikidataLabel;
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
        if (!(object instanceof LanguageGeography))
            return false;

        LanguageGeography languageGeography = (LanguageGeography) object;
        return Objects.equals(uuid, languageGeography.getUuid());
    }

    /**
     * Returns a hash code value for an entity.
     *
     * @return A hash code value for an entity.
     */
    @Override
    public final int hashCode() {
        return uuid.hashCode();
    }

    /**
     * Returns a string representation of an entity.
     *
     * @return A string value for an entity.
     */
    @Override
    public String toString() {
        return new StringJoiner(", ", LanguageGeography.class.getSimpleName() + "[", "]")
                .add("id=" + id)
                .add("uuid='" + uuid + "'")
                .add("version=" + version)
                .add("area='" + area + "'")
                .add("code='" + code + "'")
                .add("comment='" + comment + "'")
                .add("languageName='" + languageName + "'")
                .add("languageName2009='" + languageName2009 + "'")
                .add("oldArea='" + oldArea + "'")
                .add("oldCode1='" + oldCode1 + "'")
                .add("oldCode2='" + oldCode2 + "'")
                .add("oldPoint='" + oldPoint + "'")
                .add("originalCode='" + originalCode + "'")
                .add("point='" + point + "'")
                .add("sources='" + sources + "'")
                .add("wikidataClass='" + wikidataClass + "'")
                .add("wikidataId='" + wikidataId + "'")
                .add("wikidataLabel='" + wikidataLabel + "'")
                .toString();
    }
}