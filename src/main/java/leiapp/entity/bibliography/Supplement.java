package leiapp.entity.bibliography;

import com.fasterxml.jackson.annotation.JsonIgnore;
import org.hibernate.annotations.NaturalId;
import org.hibernate.annotations.OptimisticLockType;
import org.hibernate.annotations.OptimisticLocking;

import javax.persistence.*;
import java.util.*;

/**
 * Represents a bibliography supplement entry.
 */
@Entity
@OptimisticLocking(type = OptimisticLockType.VERSION)
@Table(name = "supplement")
public class Supplement {
    /**
     * ID associated with a supplement entry.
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
     * Description of a supplement entry.
     */
    @Column(name = "description", length = 3000)
    private String description;

    /**
     * A LEI siglum.
     */
    @Column(name = "siglum")
    private String siglum;

    /**
     * Bibliography entities of a supplement.
     */
    @OneToMany(cascade = { CascadeType.MERGE, CascadeType.PERSIST }, fetch = FetchType.LAZY, mappedBy = "supplement")
    private final List<Bibliography> bibliographies = new ArrayList<>();

    /**
     * Creates an instance of a supplement entry.
     */
    public Supplement() {
        uuid = UUID.randomUUID().toString();
    }

    /**
     * Returns the ID associated with a supplement entry.
     *
     * @return Primary key of a supplement entry.
     */
    public Integer getId() {
        return id;
    }

    /**
     * Sets the ID of a supplement entry.
     *
     * @param id ID of a supplement entry
     */
    @SuppressWarnings({"unused", "SameParameterValue"})
    void setId(Integer id) {
        this.id = id;
    }

    /**
     * Returns the UUID of a supplement entry.
     *
     * @return UUID of a supplement entry.
     */
    public String getUuid() {
        return uuid;
    }

    /**
     * Sets the UUID of a supplement entry.
     *
     * @param uuid the UUID of a supplement entry
     */
    @SuppressWarnings("unused")
    public void setUuid(String uuid) {
        this.uuid = uuid;
    }

    /**
     * Returns the version of a supplement entry.
     *
     * @return Version number of a supplement entry.
     */
    @SuppressWarnings("unused")
    Long getVersion() {
        return version;
    }

    /**
     * Sets the version number of a supplement entry.
     *
     * @param version version number of a supplement entry
     */
    @SuppressWarnings({"unused", "SameParameterValue"})
    void setVersion(Long version) {
        this.version = version;
    }

    /**
     * Returns the description of a supplement entry.
     *
     * @return A description string.
     */
    public String getDescription() {
        return description;
    }

    /**
     * Sets the description of a supplement entry.
     *
     * @param description a description string
     */
    public void setDescription(String description) {
        this.description = description;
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
     * Returns a list of bibliography entities attached to a supplement.
     *
     * @return A list of bibliography entities.
     */
    public List<Bibliography> getBibliographies() {
        return bibliographies;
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
        if (!(object instanceof Supplement))
            return false;

        Supplement supplement = (Supplement) object;
        return Objects.equals(uuid, supplement.getUuid());
    }

    /**
     * Returns a hash code value for a supplement entry.
     *
     * @return A hash code value for a supplement entry.
     */
    @Override
    public final int hashCode() {
        return uuid.hashCode();
    }

    /**
     * Returns a string representation of a supplement entry.
     *
     * @return A string value for a supplement entry.
     */
    @Override
    public String toString() {
        return new StringJoiner(", ", Supplement.class.getSimpleName() + "[", "]")
                .add("id=" + id)
                .add("uuid='" + uuid + "'")
                .add("version=" + version)
                .add("description='" + description + "'")
                .add("siglum='" + siglum + "'")
                .toString();
    }
}
