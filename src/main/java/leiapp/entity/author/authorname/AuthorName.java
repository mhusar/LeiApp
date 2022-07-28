package leiapp.entity.author.authorname;

import com.fasterxml.jackson.annotation.JsonIgnore;
import leiapp.data.DatedEntity;
import leiapp.entity.author.Author;
import leiapp.entity.author.constraint.AuthorNameConstraint;
import org.hibernate.annotations.NaturalId;
import org.hibernate.annotations.OptimisticLockType;
import org.hibernate.annotations.OptimisticLocking;

import javax.persistence.*;
import java.io.Serializable;
import java.util.Objects;
import java.util.StringJoiner;
import java.util.UUID;

/**
 * Represents an alternative name of an author.
 */
@AuthorNameConstraint
@Entity
@OptimisticLocking(type = OptimisticLockType.VERSION)
@Table(name = "author_name")
public class AuthorName extends DatedEntity implements Serializable {
    /**
     * ID associated with an author name.
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    /**
     * A UUID used to distinguish author names.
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
     * ID of the parent author.
     */
    @ManyToOne
    @JoinColumn(name = "author_id", nullable = false)
    private Author author;

    /**
     * Alternative first name of an author.
     */
    @Column(name = "first_name")
    private String firstName;

    /**
     * Alternative last name of an author.
     */
    @Column(name = "last_name")
    private String lastName;

    /**
     * Creates an instance of an author name.
     */
    public AuthorName() {
        uuid = UUID.randomUUID().toString();
    }

    /**
     * Returns the ID associated with an author name.
     *
     * @return Primary key of an author name.
     */
    @SuppressWarnings("unused")
    public Integer getId() {
        return id;
    }

    /**
     * Sets the ID of an author name.
     *
     * @param id ID of an author name
     */
    @SuppressWarnings({"unused", "SameParameterValue"})
    void setId(Integer id) {
        this.id = id;
    }

    /**
     * Returns the UUID of an author name.
     *
     * @return UUID of an author name.
     */
    public String getUuid() {
        return uuid;
    }

    /**
     * Sets the UUID of an author name.
     *
     * @param uuid the UUID of an author name
     */
    @SuppressWarnings("unused")
    public void setUuid(String uuid) {
        this.uuid = uuid;
    }

    /**
     * Returns the version of an author name.
     *
     * @return Version number of an author name.
     */
    @SuppressWarnings("unused")
    Long getVersion() {
        return version;
    }

    /**
     * Sets the version number of an author name.
     *
     * @param version version number of an author name
     */
    @SuppressWarnings({"unused", "SameParameterValue"})
    void setVersion(Long version) {
        this.version = version;
    }

    /**
     * Returns the parent author.
     *
     * @return An author object.
     */
    @SuppressWarnings("unused")
    public Author getAuthor() {
        return author;
    }

    /**
     * Sets the parent author.
     *
     * @param author an author object
     */
    @SuppressWarnings("unused")
    public void setAuthor(Author author) {
        this.author = author;
    }

    /**
     * Returns the alternative first name of an author.
     *
     * @return Alternative first name of an author.
     */
    @SuppressWarnings("unused")
    public String getFirstName() {
        return firstName;
    }

    /**
     * Sets the alternative first name of an author.
     *
     * @param firstName alternative first name
     */
    @SuppressWarnings("unused")
    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    /**
     * Returns the alternative last name of an author.
     *
     * @return Alternative last name of an author.
     */
    @SuppressWarnings("unused")
    public String getLastName() {
        return lastName;
    }

    /**
     * Sets the alternative last name of an author.
     *
     * @param lastName alternative last name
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
        if (!(object instanceof AuthorName))
            return false;

        AuthorName authorName = (AuthorName) object;
        return Objects.equals(uuid, authorName.getUuid());
    }

    /**
     * Returns a hash code value for an author name.
     *
     * @return A hash code value for an author name.
     */
    @Override
    public final int hashCode() {
        return uuid.hashCode();
    }

    /**
     * Returns a string representation of an AuthorName object.
     *
     * @return A string value for an author name.
     */
    @Override
    public String toString() {
        return new StringJoiner(", ", AuthorName.class.getSimpleName() + "[", "]")
                .add("id=" + id)
                .add("uuid='" + uuid + "'")
                .add("version=" + version)
                .add("firstName='" + firstName + "'")
                .add("lastName='" + lastName + "'")
                .toString();
    }
}
