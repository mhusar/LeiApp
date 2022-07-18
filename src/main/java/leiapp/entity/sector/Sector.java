package leiapp.entity.sector;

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
 * Represents a sector of an etymon.
 */
@Entity
@OptimisticLocking(type = OptimisticLockType.VERSION)
@Table(name = "sector")
public class Sector extends DatedEntity implements Serializable {
    /**
     * ID associated with a sector.
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    /**
     * A UUID used to distinguish etymons.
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
     * Abbreviation of a sector.
     */
    @Column(name = "abbreviation", nullable = false)
    private String abbreviation;

    /**
     * Name of a sector.
     */
    @Column(name = "name", nullable = false)
    private String name;

    /**
     * Creates a sector.
     */
    public Sector() {
        uuid = UUID.randomUUID().toString();
    }

    /**
     * Returns the ID associated with a sector.
     *
     * @return Primary key of a sector.
     */
    public Integer getId() {
        return id;
    }

    /**
     * Sets the ID of a sector.
     *
     * @param id ID of a sector
     */
    @SuppressWarnings({"unused", "SameParameterValue"})
    void setId(Integer id) {
        this.id = id;
    }

    /**
     * Returns the UUID of a sector.
     *
     * @return UUID of a sector.
     */
    public String getUuid() {
        return uuid;
    }

    /**
     * Sets the UUID of a sector.
     *
     * @param uuid the UUID of a sector
     */
    @SuppressWarnings("unused")
    public void setUuid(String uuid) {
        this.uuid = uuid;
    }

    /**
     * Returns the version of a sector.
     *
     * @return Version number of a sector.
     */
    @SuppressWarnings("unused")
    Long getVersion() {
        return version;
    }

    /**
     * Sets the version number of a sector.
     *
     * @param version version number of a sector
     */
    @SuppressWarnings({"unused", "SameParameterValue"})
    void setVersion(Long version) {
        this.version = version;
    }

    /**
     * Returns the abbreviation of a sector.
     *
     * @return An abbreviation string.
     */
    public String getAbbreviation() {
        return abbreviation;
    }

    /**
     * Sets the abbreviation of a sector.
     *
     * @param abbreviation an abbreviation string
     */
    public void setAbbreviation(String abbreviation) {
        this.abbreviation = abbreviation;
    }

    /**
     * Returns the name of a sector.
     *
     * @return A sector name.
     */
    public String getName() {
        return name;
    }

    /**
     * Sets the name of a sector.
     *
     * @param name a sector name
     */
    public void setName(String name) {
        this.name = name;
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
        if (!(object instanceof Sector))
            return false;

        Sector sector = (Sector) object;
        return Objects.equals(uuid, sector.getUuid());
    }

    /**
     * Returns a hash code value for a sector.
     *
     * @return A hash code value for a sector.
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
        return new StringJoiner(", ", Sector.class.getSimpleName() + "[", "]")
                .add("id=" + id)
                .add("uuid='" + uuid + "'")
                .add("version=" + version)
                .add("abbreviation='" + abbreviation + "'")
                .add("name='" + name + "'")
                .toString();
    }
}
