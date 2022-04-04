package leiapp.entity.diaphasia;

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
 * Represents diaphasia.
 */
@Entity
@OptimisticLocking(type = OptimisticLockType.VERSION)
@Table(name = "diaphasia")

public class Diaphasia extends DatedEntity implements Serializable {
    /**
     * ID associated with diaphasia.
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    /**
     * A UUID used to distinguish diaphasia.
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
     * Name of diaphasia.
     */
    @Column(name = "name", nullable = false, unique = true)
    private String name;

    /**
     * Abbreviation for diaphasia name.
     */
    @Column(name = "abbreviation", nullable = false, unique = true)
    private String abbreviation;

    /**
     * Creates an instance of diaphasia.
     */
    public Diaphasia() {
        uuid = UUID.randomUUID().toString();
    }

    /**
     * Returns the ID associated with diaphasia.
     *
     * @return Primary key of diaphasia.
     */
    public Integer getId() {
        return id;
    }

    /**
     * Sets the ID of diaphasia.
     *
     * @param id the ID of diaphasia
     */
    @SuppressWarnings({"unused", "SameParameterValue"})
    void setId(Integer id) {
        this.id = id;
    }

    /**
     * Returns the UUID of diaphasia.
     *
     * @return UUID of diaphasia.
     */
    public String getUuid() {
        return uuid;
    }

    /**
     * Sets the UUID of diaphasia.
     *
     * @param uuid the UUID of diaphasia
     */
    @SuppressWarnings("unused")
    public void setUuid(String uuid) {
        this.uuid = uuid;
    }

    /**
     * Returns the version of diaphasia.
     *
     * @return Version number of diaphasia.
     */
    @SuppressWarnings("unused")
    Long getVersion() {
        return version;
    }

    /**
     * Sets the version number of diaphasia.
     *
     * @param version version number of diaphasia
     */
    @SuppressWarnings({"unused", "SameParameterValue"})
    void setVersion(Long version) {
        this.version = version;
    }

    /**
     * Returns the name of diaphasia
     *
     * @return Name of diaphasia.
     */
    public String getName() {
        return name;
    }

    /**
     * Sets the name of diaphasia
     *
     * @param name name of diaphasia
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * Returns the abbreviation for diaphasia name.
     *
     * @return The abbreviation for diaphasia name.
     */
    public String getAbbreviation() {
        return abbreviation;
    }

    /**
     * Sets the abbreviation for diaphasia name.
     *
     * @param abbreviation abbreviation for diaphasia name
     */
    public void setAbbreviation(String abbreviation) {
        this.abbreviation = abbreviation;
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
        if (!(object instanceof Diaphasia))
            return false;

        Diaphasia diaphasia = (Diaphasia) object;
        return Objects.equals(uuid, diaphasia.getUuid());
    }

    /**
     * Returns a hash code value for diaphasia.
     *
     * @return A hash code value for diaphasia.
     */
    @Override
    public final int hashCode() {
        return uuid.hashCode();
    }

    /**
     * Returns a string representation of diaphasia.
     *
     * @return A string value for diaphasia.
     */
    @Override
    public String toString() {
        return new StringJoiner(", ", Diaphasia.class.getSimpleName() + "[", "]")
                .add("id=" + id)
                .add("uuid='" + uuid + "'")
                .add("version=" + version)
                .add("name='" + name + "'")
                .add("abbreviation='" + abbreviation + "'")
                .toString();
    }
}

