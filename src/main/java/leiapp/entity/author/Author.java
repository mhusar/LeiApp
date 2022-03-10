package leiapp.entity.author;

import leiapp.data.DatedEntity;

import javax.persistence.*;
import java.io.Serializable;
import java.util.UUID;

/**
 * Represents an author.
 */
@Entity
@Table(name = "author")
public class Author extends DatedEntity implements Serializable {
    /**
     * ID associated with anm author.
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    /**
     * A UUID used to distinguish users.
     */
    @Column(name = "uuid")
    private String uuid;

    /**
     * Version number field used for optimistic locking.
     */
    @Column(name = "version")
    @Version
    private Long version;

    @Column(name = "first_name")
    private String firstName;

    @Column(name = "last_name")
    private String lastName;

    @Column(name = "full_name")
    private String fullName;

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

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }
}
