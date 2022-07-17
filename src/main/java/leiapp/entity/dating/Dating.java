package leiapp.entity.dating;

import com.fasterxml.jackson.annotation.JsonIgnore;
import leiapp.data.DatedEntity;
import org.hibernate.annotations.NaturalId;
import org.hibernate.annotations.OptimisticLockType;
import org.hibernate.annotations.OptimisticLocking;

import javax.persistence.*;
import java.io.Serializable;
import java.util.*;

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
     * A text representation of a dating.
     */
    @Column(name = "dating_string", nullable = false)
    private String datingString;

    /**
     * An order string used for sorting datings.
     */
    @Column(name = "order_string", nullable = false)
    private String orderString;

    /**
     * A list of (alternative) “from” single datings a datings consists of.
     */
    @OneToMany(cascade = CascadeType.ALL, fetch = FetchType.LAZY, orphanRemoval = true)
    @JoinTable(name = "dating__from_single_dating",
            joinColumns = {@JoinColumn(name = "dating_id")},
            inverseJoinColumns = {@JoinColumn(name = "single_dating_id")})
    @OrderColumn(name = "index")
    private List<SingleDating> fromDatings = new ArrayList<>();

    /**
     * A list of (alternative) “to” single datings a datings consists of.
     */
    @OneToMany(cascade = CascadeType.ALL, fetch = FetchType.LAZY, orphanRemoval = true)
    @JoinTable(name = "dating__to_single_dating",
            joinColumns = {@JoinColumn(name = "dating_id")},
            inverseJoinColumns = {@JoinColumn(name = "single_dating_id")})
    @OrderColumn(name = "index")
    private List<SingleDating> toDatings = new ArrayList<>();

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
     * Returns the text representation of a dating.
     *
     * @return A dating text.
     */
    public String getDatingString() {
        return datingString;
    }

    /**
     * Sets the text representation of a dating.
     *
     * @param datingString a dating text
     */
    public void setDatingString(String datingString) {
        this.datingString = datingString;
    }

    /**
     * Returns an order string to sort datings.
     *
     * @return An order string.
     */
    public String getOrderString() {
        return orderString;
    }

    /**
     * Sets an order string to sort datings.
     *
     * @param orderString an order string
     */
    public void setOrderString(String orderString) {
        this.orderString = orderString;
    }

    /**
     * Returns “from” single datings of a dating.
     *
     * @return A list of single datings.
     */
    public List<SingleDating> getFromDatings() {
        return fromDatings;
    }

    /**
     * Sets “from” single datings of a dating.
     *
     * @param fromDatings a list of single datings
     */
    public void setFromDatings(List<SingleDating> fromDatings) {
        this.fromDatings = fromDatings;
    }

    /**
     * Returns “to” single datings of a dating.
     *
     * @return A list of single datings.
     */
    public List<SingleDating> getToDatings() {
        return toDatings;
    }

    /**
     * Sets “to” single datings of a dating.
     *
     * @param toDatings a list of single datings
     */
    public void setToDatings(List<SingleDating> toDatings) {
        this.toDatings = toDatings;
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
                .add("dating_text='" + datingString + "'")
                .add("order='" + orderString + "'")
                .toString();
    }
}