package leiapp.entity.grammcat;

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
 * Represents a grammatical category.
 */
@Entity
@OptimisticLocking(type = OptimisticLockType.VERSION)
@Table(name = "gramm_cat")
public class GrammCat extends DatedEntity implements Serializable {
    /**
     * ID associated with a grammatical category.
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    /**
     * A UUID used to distinguish a grammatical category.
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
     * Name of a grammatical category.
     */
    @Column(name = "name", nullable = false, unique = true)
    private String name;

    /**
     * Abbreviation for a grammatical category name.
     */
    @Column(name = "abbreviation", nullable = false, unique = true)
    private String abbreviation;

    /**
     * Creates an instance of a grammatical category.
     */
    public GrammCat() {
        uuid = UUID.randomUUID().toString();
    }

    /**
     * Returns the ID associated with grammatical category.
     *
     * @return Primary key of a grammatical category.
     */
    public Integer getId() {
        return id;
    }

    /**
     * Sets the ID of a grammatical category.
     *
     * @param id the ID of a grammatical category
     */
    @SuppressWarnings({"unused", "SameParameterValue"})
    void setId(Integer id) {
        this.id = id;
    }

    /**
     * Returns the UUID of a grammatical category.
     *
     * @return UUID of a grammatical category.
     */
    public String getUuid() {
        return uuid;
    }

    /**
     * Sets the UUID of a grammatical category.
     *
     * @param uuid the UUID of a grammatical category
     */
    @SuppressWarnings("unused")
    public void setUuid(String uuid) {
        this.uuid = uuid;
    }

    /**
     * Returns the version of a grammatical category.
     *
     * @return Version number of a grammatical category.
     */
    @SuppressWarnings("unused")
    Long getVersion() {
        return version;
    }

    /**
     * Sets the version number of a grammatical category.
     *
     * @param version version number of a grammatical category
     */
    @SuppressWarnings({"unused", "SameParameterValue"})
    void setVersion(Long version) {
        this.version = version;
    }

    /**
     * Returns the name of a grammatical category
     *
     * @return Name of a grammatical category.
     */
    public String getName() {
        return name;
    }

    /**
     * Sets the name of a grammatical category
     *
     * @param name name of a grammatical category
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * Returns the abbreviation for a grammatical category name.
     *
     * @return The abbreviation for a grammatical category name.
     */
    public String getAbbreviation() {
        return abbreviation;
    }

    /**
     * Sets the abbreviation for a grammatical category name.
     *
     * @param abbreviation abbreviation for a grammatical category name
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
        if (!(object instanceof GrammCat))
            return false;

        GrammCat grammCat = (GrammCat) object;
        return Objects.equals(uuid, grammCat.getUuid());
    }

    /**
     * Returns a hash code value for a grammatical category.
     *
     * @return A hash code value for a grammatical category.
     */
    @Override
    public final int hashCode() {
        return uuid.hashCode();
    }

    /**
     * Returns a string representation of a grammatical category.
     *
     * @return A string value for a grammatical category.
     */
    @Override
    public String toString() {
        return new StringJoiner(", ", GrammCat.class.getSimpleName() + "[", "]")
                .add("id=" + id)
                .add("uuid='" + uuid + "'")
                .add("version=" + version)
                .add("name='" + name + "'")
                .add("abbreviation='" + abbreviation + "'")
                .toString();
    }
}

