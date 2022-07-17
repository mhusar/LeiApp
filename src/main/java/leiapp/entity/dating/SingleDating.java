package leiapp.entity.dating;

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
 * Represents a single dating.
 */
@Entity
@OptimisticLocking(type = OptimisticLockType.VERSION)
@Table(name = "single_dating")
public class SingleDating extends DatedEntity implements Serializable {
    /**
     * ID associated with a dating.
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    /**
     * A UUID used to distinguish datings.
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
     * Modifier of dating.
     */
    @Enumerated(EnumType.STRING)
    @Column(name = "modifier", nullable = false)
    private DatingModifier.Modifier modifier;

    /**
     * Year or century number of dating.
     */
    @Column(name = "number", nullable = false)
    private Integer number;

    /**
     * Ordinal number for countable parts of a century.
     */
    @Column(name = "ordinal_number")
    private Integer ordinalNumber;

    /**
     * Creates a single dating.
     */
    public SingleDating() {
        uuid = UUID.randomUUID().toString();
    }

    /**
     * Returns the ID associated with a dating.
     *
     * @return Primary key of a dating.
     */
    public Integer getId() {
        return id;
    }

    /**
     * Sets the ID of a dating.
     *
     * @param id ID of a dating
     */
    @SuppressWarnings({"unused", "SameParameterValue"})
    void setId(Integer id) {
        this.id = id;
    }

    /**
     * Returns the UUID of a dating.
     *
     * @return UUID of a dating.
     */
    public String getUuid() {
        return uuid;
    }

    /**
     * Sets the UUID of a dating.
     *
     * @param uuid the UUID of a dating
     */
    @SuppressWarnings("unused")
    public void setUuid(String uuid) {
        this.uuid = uuid;
    }

    /**
     * Returns the version of a dating.
     *
     * @return Version number of a dating.
     */
    @SuppressWarnings("unused")
    Long getVersion() {
        return version;
    }

    /**
     * Sets the version number of a dating.
     *
     * @param version version number of a dating
     */
    @SuppressWarnings({"unused", "SameParameterValue"})
    void setVersion(Long version) {
        this.version = version;
    }

    /**
     * Returns the modifier of dating.
     *
     * @return A modifier.
     */
    public DatingModifier.Modifier getModifier() {
        return modifier;
    }

    /**
     * Sets the modifier of dating.
     *
     * @param modifier a modifier
     */
    public void setModifier(DatingModifier.Modifier modifier) {
        this.modifier = modifier;
    }

    /**
     * Returns the year or century number of dating.
     *
     * @return A number.
     */
    public Integer getNumber() {
        return number;
    }

    /**
     * Sets the year or century number of dating.
     *
     * @param number a number
     */
    public void setNumber(Integer number) {
        this.number = number;
    }

    /**
     * Returns ordinal number of dating.
     *
     * @return An ordinal number or null.
     */
    public Integer getOrdinalNumber() {
        return ordinalNumber;
    }

    /**
     * Sets the ordinal number of dating.
     *
     * @param ordinalNumber an ordinal number
     */
    public void setOrdinalNumber(Integer ordinalNumber) {
        this.ordinalNumber = ordinalNumber;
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
        if (!(object instanceof SingleDating))
            return false;

        SingleDating singleDating = (SingleDating) object;
        return Objects.equals(uuid, singleDating.getUuid());
    }

    /**
     * Returns a hash code value for a dating.
     *
     * @return A hash code value for a dating.
     */
    @Override
    public final int hashCode() {
        return uuid.hashCode();
    }

    /**
     * Returns a string representation of a dating object.
     *
     * @return A string value for a dating.
     */
    @Override
    public String toString() {
        return new StringJoiner(", ", SingleDating.class.getSimpleName() + "[", "]")
                .add("id=" + id)
                .add("uuid='" + uuid + "'")
                .add("version=" + version)
                .add("modifier=" + modifier)
                .add("number=" + number)
                .add("ordinalNumber=" + ordinalNumber)
                .toString();
    }
}
