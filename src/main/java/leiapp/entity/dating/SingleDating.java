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
 * Represents a single dating a dating is combined of.
 */
@Entity
@OptimisticLocking(type = OptimisticLockType.VERSION)
@Table(name = "single_dating")
public class SingleDating extends DatedEntity implements Cloneable, Serializable {
    /**
     * ID associated with a single dating.
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    /**
     * A UUID used to distinguish single datings.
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
     * Modifier of a single dating.
     */
    @Enumerated(EnumType.STRING)
    @Column(name = "modifier")
    private DatingModifier.Modifier modifier;

    /**
     * Parameter 1.
     */
    @Column(name = "param_1")
    private Integer param1;

    /**
     * Parameter 2.
     */
    @Column(name = "param_2")
    private Integer param2;

    /**
     * Parameter 3.
     */
    @Column(name = "param_3")
    private Integer param3;

    /**
     * Modifier which modifies the modifier of a single dating.
     */
    @Enumerated(EnumType.STRING)
    @Column(name = "pre_modifier")
    private DatingModifier.PreModifier preModifier;

    /**
     * Creates a single dating.
     */
    public SingleDating() {
        uuid = UUID.randomUUID().toString();
    }

    /**
     * Clones a single dating.
     *
     * @return A clone of a single dating.
     */
    @Override
    public SingleDating clone() {
        try {
            SingleDating clone = (SingleDating) super.clone();

            clone.setId(null);
            clone.setUuid(UUID.randomUUID().toString());
            clone.setVersion(null);

            return clone;
        } catch (CloneNotSupportedException e) {
            throw new AssertionError();
        }
    }

    /**
     * Returns the ID associated with a single dating.
     *
     * @return Primary key of a single dating.
     */
    public Integer getId() {
        return id;
    }

    /**
     * Sets the ID of a single dating.
     *
     * @param id ID of a single dating
     */
    @SuppressWarnings({"unused", "SameParameterValue"})
    void setId(Integer id) {
        this.id = id;
    }

    /**
     * Returns the UUID of a single dating.
     *
     * @return UUID of a single dating.
     */
    public String getUuid() {
        return uuid;
    }

    /**
     * Sets the UUID of a single dating.
     *
     * @param uuid the UUID of a single dating
     */
    @SuppressWarnings("unused")
    public void setUuid(String uuid) {
        this.uuid = uuid;
    }

    /**
     * Returns the version of a single dating.
     *
     * @return Version number of a single dating.
     */
    @SuppressWarnings("unused")
    Long getVersion() {
        return version;
    }

    /**
     * Sets the version number of a single dating.
     *
     * @param version version number of a single dating
     */
    @SuppressWarnings({"unused", "SameParameterValue"})
    void setVersion(Long version) {
        this.version = version;
    }

    /**
     * Returns the modifier of a single dating.
     *
     * @return A modifier.
     */
    public DatingModifier.Modifier getModifier() {
        return modifier;
    }

    /**
     * Sets the modifier of a single dating.
     *
     * @param modifier a modifier
     */
    public void setModifier(DatingModifier.Modifier modifier) {
        this.modifier = modifier;
    }

    /**
     * Returns first parameter.
     *
     * @return First parameter.
     */
    public Integer getParam1() {
        return param1;
    }

    /**
     * Sets first parameter.
     *
     * @param param1 first parameter
     */
    public void setParam1(Integer param1) {
        this.param1 = param1;
    }

    /**
     * Returns second parameter.
     *
     * @return Second parameter.
     */
    public Integer getParam2() {
        return param2;
    }

    /**
     * Sets second parameter.
     *
     * @param param2 second parameter
     */
    public void setParam2(Integer param2) {
        this.param2 = param2;
    }

    /**
     * Returns third parameter.
     *
     * @return third parameter.
     */
    public Integer getParam3() {
        return param3;
    }

    /**
     * Sets third parameter.
     *
     * @param param3 third parameter
     */
    public void setParam3(Integer param3) {
        this.param3 = param3;
    }

    /**
     * Returns the pre-modifier of a dating.
     *
     * @return A pre-modifier.
     */
    public DatingModifier.PreModifier getPreModifier() {
        return preModifier;
    }

    /**
     * Sets the pre-modifier of a dating.
     *
     * @param preModifier a pre-modifier
     */
    public void setPreModifier(DatingModifier.PreModifier preModifier) {
        this.preModifier = preModifier;
    }

    /**
     * Returns a string representation of a single dating object.
     *
     * @return A string value for a single dating.
     */
    @Override
    public String toString() {
        return new StringJoiner(", ", SingleDating.class.getSimpleName() + "[", "]")
                .add("id=" + id)
                .add("uuid='" + uuid + "'")
                .add("version=" + version)
                .add("modifier=" + modifier)
                .add("param1=" + param1)
                .add("param2=" + param2)
                .add("param3=" + param3)
                .add("preModifier=" + preModifier)
                .toString();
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

        SingleDating dating = (SingleDating) object;
        return Objects.equals(uuid, dating.getUuid());
    }

    /**
     * Returns a hash code value for a single dating.
     *
     * @return A hash code value for a single dating.
     */
    @Override
    public final int hashCode() {
        return uuid.hashCode();
    }
}
