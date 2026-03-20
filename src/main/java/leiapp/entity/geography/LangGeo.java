package leiapp.entity.geography;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonIgnore;
import leiapp.data.DatedEntity;
import leiapp.entity.geography.wikidata.WikidataEntity;
import leiapp.entity.sector.Sector;
import org.hibernate.annotations.NaturalId;
import org.hibernate.annotations.OptimisticLockType;
import org.hibernate.annotations.OptimisticLocking;
import org.hibernate.annotations.SortNatural;

import javax.persistence.*;
import java.io.Serializable;
import java.util.*;

/**
 * Represents entities of language geography.
 */
@Entity
@OptimisticLocking(type = OptimisticLockType.VERSION)
@Table(name = "lang_geo", uniqueConstraints = {
        @UniqueConstraint(columnNames = {"area", "subarea", "subsubarea", "point"})
})
public class LangGeo extends DatedEntity implements Comparable<LangGeo>, Serializable {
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
     * Primary code of an entity.
     */
    @Column(name = "code_1", nullable = false)
    private Integer code1;

    /**
     * Secondary code of an entity.
     */
    @Column(name = "code_2")
    private Integer code2;

    /**
     * Comment of an entity.
     */
    @Column(name = "comment", length = 1000)
    private String comment;

    /**
     * Area, subarea, subsubarea and point concatenated.
     */
    @Column(name = "lang_geo_string")
    private String langGeoString;

    /**
     * Language name of an entity.
     */
    @Column(name = "language_name")
    private String languageName;

    /**
     * Language name of an entity (according to LibroGiallo2009).
     */
    @Column(name = "language_name_2009")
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
     * A field used to mark a language geography instance as selected.
     */
    @Transient
    private boolean selected;

    /**
     * Sources of an entity.
     */
    @Column(name = "sources")
    private String sources;

    /**
     * Subarea of an entity.
     */
    @Column(name = "subarea")
    private String subarea;

    /**
     * Subsubarea of an entity.
     */
    @Column(name = "subsubarea")
    private String subsubarea;

    /**
     * The sector a language geography entity is attached to.
     */
    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "sector_id", nullable = false)
    private Sector sector;

    /**
     * Bibliographical siglum names.
     */
    @CollectionTable(name="lang_geo__siglum_name", joinColumns = {@JoinColumn(name = "lang_geo_id")})
    @Column(name="siglum_name")
    @ElementCollection(fetch = FetchType.LAZY)
    @JsonFormat(with = JsonFormat.Feature.ACCEPT_SINGLE_VALUE_AS_ARRAY)
    @SortNatural
    private final List<String> siglumNames = new ArrayList<>();

    /**
     * Wikidata entities of language geography instance.
     */
    @JsonFormat(with = JsonFormat.Feature.ACCEPT_SINGLE_VALUE_AS_ARRAY)
    @OneToMany(cascade = CascadeType.ALL, fetch = FetchType.LAZY, mappedBy = "langGeo", orphanRemoval = true)
    @OrderBy("wikidata_class, label")
    private final List<WikidataEntity> wikidataEntities = new ArrayList<>();

    /**
     * Creates an instance of LangGeo.
     */
    public LangGeo() {
        uuid = UUID.randomUUID().toString();
    }

    /**
     * Compares this language geography object to another one.
     *
     * @param langGeo another language geography object
     * @return A value.
     */
    @Override
    public int compareTo(LangGeo langGeo) {
        Comparator<LangGeo> comparator = Comparator
                .comparing(LangGeo::getCode1)
                .thenComparing(LangGeo::getCode2, Comparator.nullsFirst(Comparator.naturalOrder()))
                .thenComparing(LangGeo::getArea)
                .thenComparing(LangGeo::getSubarea, Comparator.nullsFirst(Comparator.naturalOrder()))
                .thenComparing(LangGeo::getSubsubarea, Comparator.nullsFirst(Comparator.naturalOrder()))
                .thenComparing(LangGeo::getPoint, Comparator.nullsFirst(Comparator.naturalOrder()));
        return Comparator.nullsFirst(comparator).compare(this, langGeo);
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
     * Returns the primary code of an entity.
     *
     * @return Primary code of an entity.
     */
    public Integer getCode1() {
        return code1;
    }

    /**
     * Sets the primary code of an entity.
     *
     * @param code1 primary code of an entity
     */
    public void setCode1(Integer code1) {
        this.code1 = code1;
    }

    /**
     * Returns the secondary code of an entity.
     *
     * @return Secondary code of an entity.
     */
    public Integer getCode2() {
        return code2;
    }

    /**
     * Sets the secondary code of an entity.
     *
     * @param code2 secondary code of an entity
     */
    public void setCode2(Integer code2) {
        this.code2 = code2;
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
     * Returns the full name of a language geography entity which is area, subarea, subsubarea and point concatenated.
     *
     * @return A name string.
     */
    public String getLangGeoString() {
        return langGeoString;
    }

    /**
     * Updates the name of a language geography entity by concatenating area, subarea, subsubarea and point.
     */
    @PrePersist
    @PreUpdate
    public void updatedLangGeoString() {
        StringJoiner stringJoiner = new StringJoiner("").add(area);

        if (subarea != null) {
            if (area.endsWith(".")) {
                stringJoiner.add(subarea);
            } else {
                stringJoiner.add(" ");
                stringJoiner.add(subarea);
            }

            if (subsubarea != null) {
                if (subarea.endsWith(".")) {
                    stringJoiner.add(subsubarea);
                } else {
                    stringJoiner.add(" ");
                    stringJoiner.add(subsubarea);
                }
            }
        }

        if (point != null) {
            stringJoiner.add(" (");
            stringJoiner.add(point);
            stringJoiner.add(")");
        }

        langGeoString = stringJoiner.toString();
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
     * Returns the selected state.
     *
     * @return True or false.
     */
    public boolean getSelected() {
        return selected;
    }

    /**
     * Sets the selected state.
     *
     * @param selected selected state
     */
    public void setSelected(boolean selected) {
        this.selected = selected;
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
     * Returns the subsubarea of an entity.
     *
     * @return Subsubarea of an entity.
     */
    public String getSubsubarea() {
        return subsubarea;
    }

    /**
     * Sets the subsubarea of an entity.
     *
     * @param subsubarea subsubarea of an entity
     */
    public void setSubsubarea(String subsubarea) {
        this.subsubarea = subsubarea;
    }

    /**
     * Returns the subarea of an entity.
     *
     * @return Subarea of an entity.
     */
    public String getSubarea() {
        return subarea;
    }

    /**
     * Sets the subarea of an entity.
     *
     * @param subarea subarea of an entity
     */
    public void setSubarea(String subarea) {
        this.subarea = subarea;
    }

    /**
     * Returns bibliographical siglum names.
     *
     * @return A list of bibliographical siglum names.
     */
    public List<String> getSiglumNames() {
        return siglumNames;
    }

    /**
     * Returns Wikidata entities of language geography instance
     *
     * @return A list of Wikidata entities.
     */
    public List<WikidataEntity> getWikidataEntities() {
        return wikidataEntities;
    }

    /**
     * Returns the sector a language geography entity is attached to.
     *
     * @return A sector.
     */
    public Sector getSector() {
        return sector;
    }

    /**
     * Sets the sector a language geography entity is attached to.
     *
     * @param sector a sector
     */
    public void setSector(Sector sector) {
        this.sector = sector;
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
        if (!(object instanceof LangGeo))
            return false;

        LangGeo langGeo = (LangGeo) object;
        return Objects.equals(uuid, langGeo.getUuid());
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
        return new StringJoiner(", ", LangGeo.class.getSimpleName() + "[", "]")
                .add("id=" + id)
                .add("uuid='" + uuid + "'")
                .add("version=" + version)
                .add("area='" + area + "'")
                .add("code1=" + code1)
                .add("code2=" + code2)
                .add("comment='" + comment + "'")
                .add("languageName='" + languageName + "'")
                .add("languageName2009='" + languageName2009 + "'")
                .add("oldArea='" + oldArea + "'")
                .add("oldCode1='" + oldCode1 + "'")
                .add("oldCode2='" + oldCode2 + "'")
                .add("oldPoint='" + oldPoint + "'")
                .add("originalCode='" + originalCode + "'")
                .add("point='" + point + "'")
                .add("selected=" + selected)
                .add("sources='" + sources + "'")
                .add("subarea='" + subarea + "'")
                .add("subsubarea='" + subsubarea + "'")
                .add("sector=" + sector)
                .toString();
    }
}