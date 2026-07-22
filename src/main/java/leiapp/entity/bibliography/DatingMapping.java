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
import java.util.*;

import static javax.persistence.CascadeType.MERGE;
import static javax.persistence.CascadeType.PERSIST;

/**
 * Represents datings which are mapped to language geography objects.
 */
@Entity
@OptimisticLocking(type = OptimisticLockType.VERSION)
@Table(name = "dating_mapping")
public class DatingMapping extends DatedEntity implements Comparable<DatingMapping>, Serializable {
    /**
     * ID associated with a mapping.
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    /**
     * A UUID used to distinguish mappings.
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
     * A dating.
     */
    @OneToOne(cascade = { MERGE, PERSIST }, fetch = FetchType.EAGER, orphanRemoval = true)
    @JoinColumn(name = "dating_id")
    private Dating dating;

    /**
     * Language geography objects of a dating.
     */
    @ManyToMany(cascade = { CascadeType.MERGE }, fetch = FetchType.LAZY)
    @JoinTable(name = "dating_mapping__lang_geo",
            joinColumns = {@JoinColumn(name = "dating_mapping_id")},
            inverseJoinColumns = {@JoinColumn(name = "lang_geo_id")})
    @OrderBy("code1, code2, area, subarea, subsubarea, point")
    private List<LangGeo> langGeos = new ArrayList<>();

    /**
     * Creates an instance of a dating mapping.
     */
    public DatingMapping() {
        uuid = UUID.randomUUID().toString();
    }

    /**
     * Compares this dating mapping to another one.
     *
     * @param datingMapping another dating mapping
     * @return A value.
     */
    @Override
    public int compareTo(DatingMapping datingMapping) {
        Dating dating = getDating();
        Dating otherDating = datingMapping.getDating();

        return Comparator.nullsFirst(Comparator.<Dating>naturalOrder()).compare(dating, otherDating);
    }

    /**
     * Returns the ID associated with a mapping.
     *
     * @return Primary key of a mapping.
     */
    public Integer getId() {
        return id;
    }

    /**
     * Sets the ID of a mapping.
     *
     * @param id ID of a mapping
     */
    @SuppressWarnings({"unused", "SameParameterValue"})
    void setId(Integer id) {
        this.id = id;
    }

    /**
     * Returns the UUID of a mapping.
     *
     * @return UUID of a mapping.
     */
    public String getUuid() {
        return uuid;
    }

    /**
     * Sets the UUID of a mapping.
     *
     * @param uuid the UUID of a mapping
     */
    @SuppressWarnings("unused")
    public void setUuid(String uuid) {
        this.uuid = uuid;
    }

    /**
     * Returns the version of a mapping.
     *
     * @return Version number of a mapping.
     */
    @SuppressWarnings("unused")
    Long getVersion() {
        return version;
    }

    /**
     * Sets the version number of a mapping.
     *
     * @param version version number of a mapping
     */
    @SuppressWarnings({"unused", "SameParameterValue"})
    void setVersion(Long version) {
        this.version = version;
    }
    
    /**
     * Returns a dating.
     *
     * @return A dating object.
     */
    public Dating getDating() {
        return dating;
    }

    /**
     * Sets a dating
     *
     * @param dating a dating object
     */
    public void setDating(Dating dating) {
        this.dating = dating;
    }

    /**
     * Returns the language geography objects of a mapping.
     *
     * @return A list of language geography objects.
     */
    public List<LangGeo> getLangGeos() {
        return langGeos;
    }

    /**
     * Sets the language geography objects of a mapping.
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
        if (!(object instanceof DatingMapping))
            return false;

        DatingMapping datingMapping = (DatingMapping) object;
        return Objects.equals(uuid, datingMapping.getUuid());
    }

    /**
     * Returns a hash code value for a mapping.
     *
     * @return A hash code value for a mapping.
     */
    @Override
    public final int hashCode() {
        return uuid.hashCode();
    }

    /**
     * Returns a string representation of a mapping.
     *
     * @return A string value for a mapping.
     */
    @Override
    public String toString() {
        return new StringJoiner(", ", DatingMapping.class.getSimpleName() + "[", "]")
                .add("id=" + id)
                .add("uuid='" + uuid + "'")
                .add("version=" + version)
                .add("dating=" + dating)
                .toString();
    }
}
