package leiapp.entity.dating;

import com.fasterxml.jackson.annotation.JsonIgnore;
import org.hibernate.annotations.NaturalId;
import org.hibernate.annotations.OptimisticLockType;
import org.hibernate.annotations.OptimisticLocking;

import javax.persistence.*;
import java.util.Date;
import java.util.Objects;
import java.util.StringJoiner;
import java.util.UUID;

/**
 * Represents a dating.
 */
@Entity
@OptimisticLocking(type = OptimisticLockType.VERSION)
@Table(name = "dating")
public class Dating {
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
     * End base order for datings.
     */
    @Column(name = "end_base_order")
    private Integer endBaseOrder;

    /**
     * End date.
     */
    @Column(name = "end_date", nullable = false)
    @Temporal(TemporalType.TIMESTAMP)
    private Date endDate;

    /**
     * End modifier.
     */
    @Enumerated(EnumType.STRING)
    @Column(name = "end_modifier")
    private DatingModifier.Modifier endModifier;

    /**
     * End modifier order value.
     */
    @Column(name = "end_modifier_order")
    private Integer endModifierOrder;

    /**
     * End number.
     */
    @Column(name = "end_number")
    private Integer endNumber;

    /**
     * End ordinal number.
     */
    @Column(name = "end_ordinal_number")
    private Integer endOrdinalNumber;

    /**
     * Start base order for datings.
     */
    @Column(name = "start_base_order", nullable = false)
    private Integer startBaseOrder;

    /**
     * Start date.
     */
    @Column(name = "start_date", nullable = false)
    @Temporal(TemporalType.TIMESTAMP)
    private Date startDate;

    /**
     * Start modifier.
     */
    @Enumerated(EnumType.STRING)
    @Column(name = "start_modifier", nullable = false)
    private DatingModifier.Modifier startModifier;

    /**
     * Start modifier order value.
     */
    @Column(name = "start_modifier_order", nullable = false)
    private Integer startModifierOrder;

    /**
     * Start number.
     */
    @Column(name = "start_number", nullable = false)
    private Integer startNumber;

    /**
     * Start ordinal number.
     */
    @Column(name = "start_ordinal_number")
    private Integer startOrdinalNumber;

    /**
     * Creates an instance of a dating.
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
     * @param id the ID of a dating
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
     * Returns the end base order value.
     *
     * @return An integer or null.
     */
    public Integer getEndBaseOrder() {
        return endBaseOrder;
    }

    /**
     * Sets the end base order value.
     *
     * @param endBaseOrder base order value
     */
    public void setEndBaseOrder(Integer endBaseOrder) {
        this.endBaseOrder = endBaseOrder;
    }

    /**
     * Returns the end date.
     *
     * @return A date or null.
     */
    public Date getEndDate() {
        return endDate;
    }

    /**
     * Sets the end date.
     *
     * @param endDate end date
     */
    public void setEndDate(Date endDate) {
        this.endDate = endDate;
    }

    /**
     * Returns the end modifier.
     *
     * @return A modifier or null.
     */
    public DatingModifier.Modifier getEndModifier() {
        return endModifier;
    }

    /**
     * Sets the end modifier.
     *
     * @param endModifier a modifier
     */
    public void setEndModifier(DatingModifier.Modifier endModifier) {
        this.endModifier = endModifier;
    }

    /**
     * Returns the order value for the end modifier.
     *
     * @return An integer or null.
     */
    public Integer getEndModifierOrder() {
        return endModifierOrder;
    }

    /**
     * Sets the order value for the end modifier.
     *
     * @param endModifierOrder order value
     */
    public void setEndModifierOrder(Integer endModifierOrder) {
        this.endModifierOrder = endModifierOrder;
    }

    /**
     * Returns the end number.
     *
     * @return An integer or null.
     */
    public Integer getEndNumber() {
        return endNumber;
    }

    /**
     * Sets the end number.
     *
     * @param endNumber end number
     */
    public void setEndNumber(Integer endNumber) {
        this.endNumber = endNumber;
    }

    /**
     * Returns the end ordinal number.
     *
     * @return An integer or null.
     */
    public Integer getEndOrdinalNumber() {
        return endOrdinalNumber;
    }

    /**
     * Sets the end ordinal number.
     *
     * @param endOrdinalNumber end ordinal number
     */
    public void setEndOrdinalNumber(Integer endOrdinalNumber) {
        this.endOrdinalNumber = endOrdinalNumber;
    }

    /**
     * Returns the start base order value.
     *
     * @return An integer or null.
     */
    public Integer getStartBaseOrder() {
        return startBaseOrder;
    }

    /**
     * Sets the start base order value.
     *
     * @param  startBaseOrder order value
     */
    public void setStartBaseOrder(Integer startBaseOrder) {
        this.startBaseOrder = startBaseOrder;
    }

    /**
     * Returns the start date.
     *
     * @return A date.
     */
    public Date getStartDate() {
        return startDate;
    }

    /**
     * Sets the start date.
     *
     * @param startDate start date
     */
    public void setStartDate(Date startDate) {
        this.startDate = startDate;
    }

    /**
     * Returns the start modifier.
     *
     * @return A modifier.
     */
    public DatingModifier.Modifier getStartModifier() {
        return startModifier;
    }

    /**
     * Sets the start modifier.
     *
     * @param startModifier a modifier
     */
    public void setStartModifier(DatingModifier.Modifier startModifier) {
        this.startModifier = startModifier;
    }

    /**
     * Returns the order value for the start modifier.
     *
     * @return An integer.
     */
    public Integer getStartModifierOrder() {
        return startModifierOrder;
    }

    /**
     * Sets the order value for the start modifier.
     *
     * @param startModifierOrder order value
     */
    public void setStartModifierOrder(Integer startModifierOrder) {
        this.startModifierOrder = startModifierOrder;
    }

    /**
     * Returns the start number.
     *
     * @return An integer.
     */
    public Integer getStartNumber() {
        return startNumber;
    }

    /**
     * Sets the start number.
     *
     * @param startNumber start number
     */
    public void setStartNumber(Integer startNumber) {
        this.startNumber = startNumber;
    }

    /**
     * Returns the start ordinal number.
     *
     * @return An integer.
     */
    public Integer getStartOrdinalNumber() {
        return startOrdinalNumber;
    }

    /**
     * Sets the start ordinal number.
     *
     * @param startOrdinalNumber start ordinal number
     */
    public void setStartOrdinalNumber(Integer startOrdinalNumber) {
        this.startOrdinalNumber = startOrdinalNumber;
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
                .add("endBaseOrder=" + endBaseOrder)
                .add("endDate=" + endDate)
                .add("endModifier=" + endModifier)
                .add("endModifierOrder=" + endModifierOrder)
                .add("endNumber=" + endNumber)
                .add("endOrdinalNumber=" + endOrdinalNumber)
                .add("startBaseOrder=" + startBaseOrder)
                .add("startDate=" + startDate)
                .add("startModifier=" + startModifier)
                .add("startModifierOrder=" + startModifierOrder)
                .add("startNumber=" + startNumber)
                .add("startOrdinalNumber=" + startOrdinalNumber)
                .toString();
    }
}
