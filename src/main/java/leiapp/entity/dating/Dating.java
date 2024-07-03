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
public class Dating extends DatedEntity implements Cloneable, Comparable<Dating>, Serializable {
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
     * String representation of a dating.
     */
    @Column(name = "dating_string", nullable = false)
    private String datingString;

    /**
     * First end dating.
     */
    @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "end_1")
    private SingleDating end1;

    /**
     * Second end dating.
     */
    @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "end_2")
    private SingleDating end2;

    /**
     * Indicates if a dating is uncertain.
     */
    @Column(name = "is_uncertain", nullable = false)
    private Boolean isUncertain;

    /**
     * Order string of a dating.
     */
    @Column(name = "order_string", nullable = false)
    private String orderString;

    /**
     * First start dating.
     */
    @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "start_1")
    private SingleDating start1;

    /**
     * Second start dating.
     */
    @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "start_2")
    private SingleDating start2;

    /**
     * Start year of a dating.
     */
    @Column(name = "start_year", nullable = false)
    private Integer startYear;

    /**
     * Creates a dating.
     */
    public Dating() {
        uuid = UUID.randomUUID().toString();
    }

    /**
     * Clones a dating.
     *
     * @return A clone of a dating.
     */
    @Override
    public Dating clone() {
        try {
            Dating clone = (Dating) super.clone();

            clone.setId(null);
            clone.setUuid(UUID.randomUUID().toString());
            clone.setVersion(null);

            if (getStart1() != null) clone.setStart1(getStart1().clone());
            if (getStart2() != null) clone.setStart2(getStart2().clone());
            if (getEnd1() != null) clone.setEnd1(getEnd1().clone());
            if (getEnd2() != null) clone.setEnd2(getEnd2().clone());

            return clone;
        } catch (CloneNotSupportedException e) {
            throw new AssertionError();
        }
    }

    /**
     * Compares this dating to another one.
     *
     * @param dating another dating
     * @return A value.
     */
    @Override
    public int compareTo(Dating dating) {
        return getOrderString().compareTo(dating.getOrderString());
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
     * Returns the string representation of a dating.
     *
     * @return String representation of a dating.
     */
    public String getDatingString() {
        return datingString;
    }

    /**
     * Sets the string representation of a dating.
     *
     * @param datingString string representation of a dating
     */
    public void setDatingString(String datingString) {
        this.datingString = datingString;
    }

    /**
     * Returns the first end dating.
     *
     * @return The first end dating.
     */
    public SingleDating getEnd1() {
        return end1;
    }

    /**
     * Sets the first end dating.
     *
     * @param end1 first end dating
     */
    public void setEnd1(SingleDating end1) {
        this.end1 = end1;
    }

    /**
     * Returns the second end dating.
     *
     * @return The second end dating.
     */
    public SingleDating getEnd2() {
        return end2;
    }

    /**
     * Sets the second end dating.
     *
     * @param end2 second end dating
     */
    public void setEnd2(SingleDating end2) {
        this.end2 = end2;
    }

    /**
     * Determines if a dating is uncertain.
     *
     * @return True or false.
     */
    public Boolean getIsUncertain() {
        return isUncertain;
    }

    /**
     * Sets if a dating is uncertain.
     *
     * @param isUncertain true or false
     */
    public void setIsUncertain(Boolean isUncertain) {
        this.isUncertain = isUncertain;
    }

    /**
     * Returns the order string of a dating.
     *
     * @return Order string of a dating.
     */
    public String getOrderString() {
        return orderString;
    }

    /**
     * Sets the order string of a dating.
     *
     * @param orderString order string of a dating
     */
    public void setOrderString(String orderString) {
        this.orderString = orderString;
    }

    /**
     * Returns the first start dating.
     *
     * @return The first start dating.
     */
    public SingleDating getStart1() {
        return start1;
    }

    /**
     * Sets the first start dating.
     *
     * @param start1 first start dating
     */
    public void setStart1(SingleDating start1) {
        this.start1 = start1;
    }

    /**
     * Returns the second start dating.
     *
     * @return The second start dating.
     */
    public SingleDating getStart2() {
        return start2;
    }

    /**
     * Sets the second start dating.
     *
     * @param start2 second start dating
     */
    public void setStart2(SingleDating start2) {
        this.start2 = start2;
    }

    /**
     * Returns the start year of a dating.
     *
     * @return The start year.
     */
    public Integer getStartYear() {
        return startYear;
    }

    /**
     * Sets the start year of a dating.
     *
     * @param startYear start year
     */
    public void setStartYear(Integer startYear) {
        this.startYear = startYear;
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
                .add("datingString='" + datingString + "'")
                .add("orderString='" + orderString + "'")
                .add("startYear=" + startYear)
                .toString();
    }
}
