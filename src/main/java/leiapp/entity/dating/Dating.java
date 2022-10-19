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
    private Integer end1;

    /**
     * End parameter 2.
     */
    @Column(name = "end_2")
    private Integer end2;

    /**
     * End parameter 3.
     */
    @Column(name = "end_3")
    private Integer end3;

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
    private Integer start1;

    /**
     * Start parameter 2.
     */
    @Column(name = "start_2")
    private Integer start2;

    /**
     * Start parameter 3.
     */
    @Column(name = "start_3")
    private Integer start3;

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
    public Integer getEnd1() {
        return end1;
    }

    /**
     * Sets the first end-parameter.
     *
     * @param end1 a parameter
     */
    public void setEnd1(Integer end1) {
        this.end1 = end1;
    }

    /**
     * Returns the second end-parameter.
     *
     * @return A parameter.
     */
    public Integer getEnd2() {
        return end2;
    }

    /**
     * Sets the second end-parameter.
     *
     * @param end2 a parameter
     */
    public void setEnd2(Integer end2) {
        this.end2 = end2;
    }

    /**
     * Returns the third end-parameter.
     *
     * @return A parameter.
     */
    public Integer getEnd3() {
        return end3;
    }

    /**
     * Sets the third end-parameter.
     *
     * @param end3 a parameter
     */
    public void setEnd3(Integer end3) {
        this.end3 = end3;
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
    public Integer getStart1() {
        return start1;
    }

    /**
     * Sets the first start-parameter.
     *
     * @param start1 a parameter
     */
    public void setStart1(Integer start1) {
        this.start1 = start1;
    }

    /**
     * Returns the second start-parameter.
     *
     * @return A parameter.
     */
    public Integer getStart2() {
        return start2;
    }

    /**
     * Sets the second start-parameter.
     *
     * @param start2 a parameter
     */
    public void setStart2(Integer start2) {
        this.start2 = start2;
    }

    /**
     * Returns the third start-parameter.
     *
     * @return A parameter.
     */
    public Integer getStart3() {
        return start3;
    }

    /**
     * Sets the third start-parameter.
     *
     * @param start3 a parameter
     */
    public void setStart3(Integer start3) {
        this.start3 = start3;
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
                .add("end1=" + end1)
                .add("end2=" + end2)
                .add("end3=" + end3)
                .add("endYear=" + endYear)
                .add("startModifier=" + startModifier)
                .add("start1=" + start1)
                .add("start2=" + start2)
                .add("start3=" + start3)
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
