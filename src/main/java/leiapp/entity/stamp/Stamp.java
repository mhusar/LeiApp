package leiapp.entity.stamp;

import com.fasterxml.jackson.annotation.JsonIgnore;
import leiapp.data.DatedEntity;
import leiapp.entity.bibliography.supplement.Supplement;
import org.hibernate.annotations.NaturalId;
import org.hibernate.annotations.OptimisticLockType;
import org.hibernate.annotations.OptimisticLocking;

import javax.persistence.*;
import java.io.Serializable;
import java.util.*;

/**
 * Represents a stamp.
 */
@Entity
@OptimisticLocking(type = OptimisticLockType.VERSION)
@Table(name = "stamp", uniqueConstraints = {@UniqueConstraint(columnNames = {"identifier", "text"})})
public class Stamp extends DatedEntity implements Serializable {
    /**
     * ID associated with a stamp.
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    /**
     * A UUID used to distinguish stamps.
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
     * Identifier of a stamp.
     */
    @Column(name = "identifier")
    private String identifier;

    /**
     * Text of a stamp.
     */
    @Column(name = "text", nullable = false)
    private String text;

    /**
     * Parent supplements of a stamp.
     */
    @ManyToMany(mappedBy = "stamps")
    private final List<Supplement> supplements = new ArrayList<>();

    /**
     * Creates a stamp.
     */
    public Stamp() {
        uuid = UUID.randomUUID().toString();
    }

    /**
     * Returns the ID associated with a stamp.
     *
     * @return Primary key of a stamp.
     */
    public Integer getId() {
        return id;
    }

    /**
     * Sets the ID of a stamp.
     *
     * @param id ID of a stamp
     */
    @SuppressWarnings({"unused", "SameParameterValue"})
    void setId(Integer id) {
        this.id = id;
    }

    /**
     * Returns the UUID of a stamp.
     *
     * @return UUID of a stamp.
     */
    public String getUuid() {
        return uuid;
    }

    /**
     * Sets the UUID of a stamp.
     *
     * @param uuid the UUID of a stamp
     */
    @SuppressWarnings("unused")
    public void setUuid(String uuid) {
        this.uuid = uuid;
    }

    /**
     * Returns the version of a stamp.
     *
     * @return Version number of a stamp.
     */
    @SuppressWarnings("unused")
    Long getVersion() {
        return version;
    }

    /**
     * Sets the version number of a stamp.
     *
     * @param version version number of a stamp
     */
    @SuppressWarnings({"unused", "SameParameterValue"})
    void setVersion(Long version) {
        this.version = version;
    }

    /**
     * Returns the identifier of a stamp.
     *
     * @return An identifier string.
     */
    public String getIdentifier() {
        return identifier;
    }

    /**
     * Sets the identifier of a stamp.
     *
     * @param identifier an identifier string
     */
    public void setIdentifier(String identifier) {
        this.identifier = identifier;
    }

    /**
     * Returns the text of a stamp
     *
     * @return A string.
     */
    public String getText() {
        return text;
    }

    /**
     * Sets the text of a stamp.
     *
     * @param text a string
     */
    public void setText(String text) {
        this.text = text;
    }

    /**
     * Returns the parent supplements of a stamp.
     *
     * @return A list of supplements.
     */
    public List<Supplement> getSupplements() {
        return supplements;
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
        if (!(object instanceof Stamp))
            return false;

        Stamp stamp = (Stamp) object;
        return Objects.equals(uuid, stamp.getUuid());
    }

    /**
     * Returns a hash code value for a stamp.
     *
     * @return A hash code value for a stamp.
     */
    @Override
    public final int hashCode() {
        return uuid.hashCode();
    }

    /**
     * Returns a string representation of a sector object.
     *
     * @return A string value for a sector.
     */
    @Override
    public String toString() {
        return new StringJoiner(", ", Stamp.class.getSimpleName() + "[", "]")
                .add("id=" + id)
                .add("uuid='" + uuid + "'")
                .add("version=" + version)
                .add("identifier='" + identifier + "'")
                .add("text='" + text + "'")
                .toString();
    }
}
