package leiapp.entity.author;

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
 * Represents an author.
 */
@Entity
@OptimisticLocking(type = OptimisticLockType.VERSION)
@Table(name = "author")
public class Author extends DatedEntity implements Serializable {
    /**
     * ID associated with an author.
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    /**
     * A UUID used to distinguish users.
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
     * First name of a user.
     */
    @Column(name = "first_name", nullable = false)
    private String firstName;

    /**
     * Full name of a user.
     */
    @Column(name = "full_name", nullable = false)
    private String fullName;

    /**
     * Last name of a user.
     */
    @Column(name = "last_name", nullable = false)
    private String lastName;

    /**
     * Creates an instance of a user.
     */
    public Author() {
        uuid = UUID.randomUUID().toString();
    }

    /**
     * Returns the ID associated with a user.
     *
     * @return Primary key of a user.
     */
    public Integer getId() {
        return id;
    }

    /**
     * Sets the ID of a user.
     *
     * @param id the ID of a user
     */
    @SuppressWarnings("unused")
    private void setId(Integer id) {
        this.id = id;
    }

    /**
     * Returns the UUID of a user.
     *
     * @return UUID of a user.
     */
    public String getUuid() {
        return uuid;
    }

    /**
     * Sets the UUID of a user.
     *
     * @param uuid the UUID of a user
     */
    @SuppressWarnings("unused")
    public void setUuid(String uuid) {
        this.uuid = uuid;
    }

    /**
     * Returns the version of a user.
     *
     * @return Version number of a user.
     */
    @SuppressWarnings("unused")
    private Long getVersion() {
        return version;
    }

    /**
     * Sets the version number of a user.
     *
     * @param version version number of a user
     */
    @SuppressWarnings("unused")
    private void setVersion(Long version) {
        this.version = version;
    }

    /**
     * Returns the first name of a user.
     *
     * @return First name of a user.
     */
    @SuppressWarnings("unused")
    public String getFirstName() {
        return firstName;
    }

    /**
     * Sets the first name of a user.
     *
     * @param firstName first name
     */
    @SuppressWarnings("unused")
    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    /**
     * Returns the full name of a user.
     *
     * @return Full name of a user.
     */
    public String getFullName() {
        return fullName;
    }

    /**
     * Sets the full name of a user.
     *
     * @param fullName full name
     */
    @SuppressWarnings("unused")
    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    /**
     * Returns the last name of a user.
     *
     * @return Last name of a user.
     */
    @SuppressWarnings("unused")
    public String getLastName() {
        return lastName;
    }

    /**
     * Sets the last name of a user.
     *
     * @param lastName last name
     */
    @SuppressWarnings("unused")
    public void setLastName(String lastName) {
        this.lastName = lastName;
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
        if (!(object instanceof Author))
            return false;

        Author author = (Author) object;
        return Objects.equals(uuid, author.getUuid());
    }

    /**
     * Returns a hash code value for an author.
     *
     * @return A hash code value for an author.
     */
    @Override
    public final int hashCode() {
        return uuid.hashCode();
    }

    /**
     * Returns a string representation of an Author object.
     *
     * @return A string value for an author.
     */
    @Override
    public String toString() {
        return new StringJoiner(", ", Author.class.getSimpleName() + "[", "]")
                .add("id=" + id)
                .add("uuid='" + uuid + "'")
                .add("version=" + version)
                .add("firstName='" + firstName + "'")
                .add("lastName='" + lastName + "'")
                .add("fullName='" + fullName + "'")
                .toString();
    }
}
