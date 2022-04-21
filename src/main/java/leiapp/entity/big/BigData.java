package leiapp.entity.big;

import com.fasterxml.jackson.annotation.JsonIgnore;
import org.hibernate.annotations.NaturalId;
import org.hibernate.annotations.OptimisticLockType;
import org.hibernate.annotations.OptimisticLocking;

import javax.persistence.*;
import java.util.Objects;
import java.util.StringJoiner;
import java.util.UUID;

/**
 * Represents data of the BiG table.
 */
@Entity
@OptimisticLocking(type = OptimisticLockType.VERSION)
@Table(name = "big_data")
public class BigData {
    /**
     * ID associated with data.
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    /**
     * A UUID used to distinguish data.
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
     * Creates an instance of data.
     */
    public BigData() {
        uuid = UUID.randomUUID().toString();
    }

    /**
     * Returns the ID associated with data.
     *
     * @return Primary key of data.
     */
    public Integer getId() {
        return id;
    }

    /**
     * Sets the ID of data.
     *
     * @param id ID of data
     */
    @SuppressWarnings({"unused", "SameParameterValue"})
    void setId(Integer id) {
        this.id = id;
    }

    /**
     * Returns the UUID of data.
     *
     * @return UUID of data.
     */
    public String getUuid() {
        return uuid;
    }

    /**
     * Sets the UUID of data.
     *
     * @param uuid the UUID of data
     */
    @SuppressWarnings("unused")
    public void setUuid(String uuid) {
        this.uuid = uuid;
    }

    /**
     * Returns the version of data.
     *
     * @return Version number of data.
     */
    @SuppressWarnings("unused")
    Long getVersion() {
        return version;
    }

    /**
     * Sets the version number of data.
     *
     * @param version version number of data
     */
    @SuppressWarnings({"unused", "SameParameterValue"})
    void setVersion(Long version) {
        this.version = version;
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
        if (!(object instanceof BigData))
            return false;

        BigData bigData = (BigData) object;
        return Objects.equals(uuid, bigData.getUuid());
    }

    /**
     * Returns a hash code value for data.
     *
     * @return A hash code value for data.
     */
    @Override
    public final int hashCode() {
        return uuid.hashCode();
    }

    /**
     * Returns a string representation of a BigData object.
     *
     * @return A string value for data.
     */
    @Override
    public String toString() {
        return new StringJoiner(", ", BigData.class.getSimpleName() + "[", "]")
                .add("id=" + id)
                .add("uuid='" + uuid + "'")
                .add("version=" + version)
                .toString();
    }
}
