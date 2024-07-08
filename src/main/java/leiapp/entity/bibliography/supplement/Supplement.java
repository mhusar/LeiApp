package leiapp.entity.bibliography.supplement;

import com.fasterxml.jackson.annotation.JsonIgnore;
import leiapp.data.DatedEntity;
import leiapp.entity.bibliography.Bibliography;
import leiapp.entity.bibliography.BibliographyOrigin;
import leiapp.entity.stamp.Stamp;
import org.hibernate.annotations.NaturalId;
import org.hibernate.annotations.OptimisticLockType;
import org.hibernate.annotations.OptimisticLocking;

import javax.persistence.*;
import java.io.Serializable;
import java.util.*;

/**
 * Represents a bibliography supplement entity.
 */
@Entity
@OptimisticLocking(type = OptimisticLockType.VERSION)
@Table(name = "supplement", uniqueConstraints = {@UniqueConstraint(columnNames = {"description", "siglum", "origin"})})
public class Supplement extends DatedEntity implements Serializable {
    /**
     * ID associated with a supplement entity.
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
     * Description of a supplement entity.
     */
    @Column(name = "description", length = 3000, nullable = false)
    private String description;

    /**
     * Origin of supplement entity.
     */
    @Enumerated(EnumType.STRING)
    @Column(name = "origin", nullable = false)
    private BibliographyOrigin.Origin origin;

    /**
     * A LEI siglum.
     */
    @Column(name = "siglum", nullable = false)
    private String siglum;

    /**
     * Bibliography entities of a supplement.
     */
    @OneToMany(cascade = { CascadeType.MERGE, CascadeType.PERSIST }, fetch = FetchType.LAZY, mappedBy = "supplement")
    private final List<Bibliography> bibliographies = new ArrayList<>();

    /**
     * Stamps associated with a supplement.
     *
     * Instance variable stamps can’t be final because of reverse mapping in class Stamp.
     */
    @ManyToMany(cascade = { CascadeType.MERGE }, fetch = FetchType.LAZY)
    @JoinTable(name = "supplement__stamp",
            joinColumns = {@JoinColumn(name = "supplement_id")},
            inverseJoinColumns = {@JoinColumn(name = "stamp_id")})
    @OrderBy("text")
    private List<Stamp> stamps = new ArrayList<>();

    /**
     * Creates an instance of a supplement entity.
     */
    public Supplement() {
        uuid = UUID.randomUUID().toString();
    }

    /**
     * Returns the ID associated with a supplement entity.
     *
     * @return Primary key of a supplement entity.
     */
    public Integer getId() {
        return id;
    }

    /**
     * Sets the ID of a supplement entity.
     *
     * @param id ID of a supplement entity
     */
    @SuppressWarnings({"unused", "SameParameterValue"})
    void setId(Integer id) {
        this.id = id;
    }

    /**
     * Returns the UUID of a supplement entity.
     *
     * @return UUID of a supplement entity.
     */
    public String getUuid() {
        return uuid;
    }

    /**
     * Sets the UUID of a supplement entity.
     *
     * @param uuid the UUID of a supplement entity
     */
    @SuppressWarnings("unused")
    public void setUuid(String uuid) {
        this.uuid = uuid;
    }

    /**
     * Returns the version of a supplement entity.
     *
     * @return Version number of a supplement entity.
     */
    @SuppressWarnings("unused")
    Long getVersion() {
        return version;
    }

    /**
     * Sets the version number of a supplement entity.
     *
     * @param version version number of a supplement entity
     */
    @SuppressWarnings({"unused", "SameParameterValue"})
    void setVersion(Long version) {
        this.version = version;
    }

    /**
     * Returns the description of a supplement entity.
     *
     * @return A description string.
     */
    public String getDescription() {
        return description;
    }

    /**
     * Sets the description of a supplement entity.
     *
     * @param description a description string
     */
    public void setDescription(String description) {
        this.description = description;
    }

    /**
     * Returns the supplement entity type.
     *
     * @return A supplement entity type.
     */
    public BibliographyOrigin.Origin getOrigin() {
        return origin;
    }

    /**
     * Sets a supplement entity type.
     *
     * @param origin a supplement entity type
     */
    public void setOrigin(BibliographyOrigin.Origin origin) {
        this.origin = origin;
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
     * Returns the stamps associated with a supplement.
     *
     * @return A list of stamp objects.
     */
    public List<Stamp> getStamps() {
        return stamps;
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
     * Returns a hash code value for a supplement entity.
     *
     * @return A hash code value for a supplement entity.
     */
    @Override
    public final int hashCode() {
        return uuid.hashCode();
    }

    /**
     * Returns a string representation of a supplement entity.
     *
     * @return A string value for a supplement entity.
     */
    @Override
    public String toString() {
        return new StringJoiner(", ", Supplement.class.getSimpleName() + "[", "]")
                .add("id=" + id)
                .add("uuid='" + uuid + "'")
                .add("version=" + version)
                .add("description='" + description + "'")
                .add("origin=" + origin)
                .add("siglum='" + siglum + "'")
                .toString();
    }
}
