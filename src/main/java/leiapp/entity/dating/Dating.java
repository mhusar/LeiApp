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
 * Represents a dating.
 */
@Entity
@OptimisticLocking(type = OptimisticLockType.VERSION)
@Table(name = "dating")
public class Dating extends DatedEntity implements Serializable {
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
    @Column(name = "end_modifier")
    private DatingModifier.Modifier endModifier;

    /**
     * End parameter 1.
     */
    @Column(name = "end_1")
    private Integer endParameter1;

    /**
     * End parameter 2.
     */
    @Column(name = "end_2")
    private Integer endParameter2;

    /**
     * End parameter 3.
     */
    @Column(name = "end_3")
    private Integer endParameter3;

    /**
     * The end year of a dating.
     */
    @Column(name = "end_year", nullable = false)
    private Integer endYear;

    /**
     * Modifier of dating.
     */
    @Enumerated(EnumType.STRING)
    @Column(name = "start_modifier", nullable = false)
    private DatingModifier.Modifier startModifier;

    /**
     * Start parameter 1.
     */
    @Column(name = "start_1", nullable = false)
    private Integer startParameter1;

    /**
     * Start parameter 2.
     */
    @Column(name = "start_2")
    private Integer startParameter2;

    /**
     * Start parameter 3.
     */
    @Column(name = "start_3")
    private Integer startParameter3;

    /**
     * The start year of a dating.
     */
    @Column(name = "start_year", nullable = false)
    private Integer startYear;

    /**
     * String representation of a dating.
     */
    @Column(name = "string", nullable = false)
    private String string;

    /**
     * Creates a dating.
     */
    public Dating() {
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
     * Returns the end-modifier of dating.
     *
     * @return A modifier.
     */
    public DatingModifier.Modifier getEndModifier() {
        return endModifier;
    }

    /**
     * Sets the end-modifier of dating.
     *
     * @param endModifier a modifier
     */
    public void setEndModifier(DatingModifier.Modifier endModifier) {
        this.endModifier = endModifier;
    }

    /**
     * Returns the first end-parameter.
     *
     * @return A parameter.
     */
    public Integer getEndParameter1() {
        return endParameter1;
    }

    /**
     * Sets the first end-parameter.
     *
     * @param endParameter1 a parameter
     */
    public void setEndParameter1(Integer endParameter1) {
        this.endParameter1 = endParameter1;
    }

    /**
     * Returns the second end-parameter.
     *
     * @return A parameter.
     */
    public Integer getEndParameter2() {
        return endParameter2;
    }

    /**
     * Sets the second end-parameter.
     *
     * @param endParameter2 a parameter
     */
    public void setEndParameter2(Integer endParameter2) {
        this.endParameter2 = endParameter2;
    }

    /**
     * Returns the third end-parameter.
     *
     * @return A parameter.
     */
    public Integer getEndParameter3() {
        return endParameter3;
    }

    /**
     * Sets the third end-parameter.
     *
     * @param endParameter3 a parameter
     */
    public void setEndParameter3(Integer endParameter3) {
        this.endParameter3 = endParameter3;
    }

    /**
     * Returns the end year of a dating.
     *
     * @return A year number.
     */
    public Integer getEndYear() {
        return endYear;
    }

    /**
     * Sets the start year of a dating.
     *
     * @param endYear a year number
     */
    public void setEndYear(Integer endYear) {
        this.endYear = endYear;
    }

    /**
     * Returns the start-modifier of dating.
     *
     * @return A modifier.
     */
    public DatingModifier.Modifier getStartModifier() {
        return startModifier;
    }

    /**
     * Sets the start-modifier of dating.
     *
     * @param startModifier a modifier
     */
    public void setStartModifier(DatingModifier.Modifier startModifier) {
        this.startModifier = startModifier;
    }

    /**
     * Returns the first start-parameter.
     *
     * @return A parameter.
     */
    public Integer getStartParameter1() {
        return startParameter1;
    }

    /**
     * Sets the first start-parameter.
     *
     * @param startParameter1 a parameter
     */
    public void setStartParameter1(Integer startParameter1) {
        this.startParameter1 = startParameter1;
    }

    /**
     * Returns the second start-parameter.
     *
     * @return A parameter.
     */
    public Integer getStartParameter2() {
        return startParameter2;
    }

    /**
     * Sets the second start-parameter.
     *
     * @param startParameter2 a parameter
     */
    public void setStartParameter2(Integer startParameter2) {
        this.startParameter2 = startParameter2;
    }

    /**
     * Returns the third start-parameter.
     *
     * @return A parameter.
     */
    public Integer getStartParameter3() {
        return startParameter3;
    }

    /**
     * Sets the third start-parameter.
     *
     * @param startParameter3 a parameter
     */
    public void setStartParameter3(Integer startParameter3) {
        this.startParameter3 = startParameter3;
    }

    /**
     * Returns the start year of a dating.
     *
     * @return A year number.
     */
    public Integer getStartYear() {
        return startYear;
    }

    /**
     * Sets the start year of a dating.
     *
     * @param startYear a year number
     */
    public void setStartYear(Integer startYear) {
        this.startYear = startYear;
    }

    /**
     * Returns the string representation of a dating.
     *
     * @return String representation of a dating.
     */
    public String getString() {
        return string;
    }

    /**
     * Sets the string representation of a dating.
     *
     * @param string string representation of a dating
     */
    public void setString(String string) {
        this.string = string;
    }

    /**
     * Returns a string representation of a dating object.
     *
     * @return A string value for a dating.
     */
    @Override
    public String toString() {
        return new StringJoiner(", ", Dating.class.getSimpleName() + "[", "]")
                .add("id=" + id)
                .add("uuid='" + uuid + "'")
                .add("version=" + version)
                .add("endModifier=" + endModifier)
                .add("endParameter1=" + endParameter1)
                .add("endParameter2=" + endParameter2)
                .add("endParameter3=" + endParameter3)
                .add("endYear=" + endYear)
                .add("startModifier=" + startModifier)
                .add("startParameter1=" + startParameter1)
                .add("startParameter2=" + startParameter2)
                .add("startParameter3=" + startParameter3)
                .add("startYear=" + startYear)
                .add("string='" + string + "'")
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
        if (!(object instanceof Dating))
            return false;

        Dating dating = (Dating) object;
        return Objects.equals(uuid, dating.getUuid());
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

}
