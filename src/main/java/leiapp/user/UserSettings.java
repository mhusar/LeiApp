package leiapp.user;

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
 * Represents settings of a user.
 */
@Entity
@OptimisticLocking(type = OptimisticLockType.VERSION)
@Table(name = "user_settings")
public class UserSettings extends DatedEntity implements Serializable {
    /**
     * ID associated with user settings.
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    /**
     * A UUID used to distinguish user settings.
     */
    @NaturalId
    @Column(name = "uuid", nullable = false, unique = true)
    private String uuid;

    /**
     * Version number field used for optimistic locking.
     */
    @Column(name = "version")
    @Version
    private Long version;

    /**
     * User owning the settings.
     */
    @OneToOne(mappedBy = "settings")
    private User user;

    /**
     * Rows per page displayed in data tables.
     */
    @Column(name = "rows_per_page")
    private Long rowsPerPage;

    /**
     * Creates an instance of user settings.
     */
    public UserSettings() {
        uuid = UUID.randomUUID().toString();
        rowsPerPage = 12L;
    }

    /**
     * Returns the ID associated with user settings.
     *
     * @return Primary key of user settings.
     */
    public Integer getId() {
        return id;
    }

    /**
     * Sets the ID of user settings.
     *
     * @param id ID of user settings
     */
    @SuppressWarnings({"unused", "SameParameterValue"})
    void setId(Integer id) {
        this.id = id;
    }

    /**
     * Returns the UUID of user settings.
     *
     * @return UUID of user settings.
     */
    public String getUuid() {
        return uuid;
    }

    /**
     * Sets the UUID of user settings.
     *
     * @param uuid the UUID of user settings
     */
    @SuppressWarnings({"unused", "SameParameterValue"})
    public void setUuid(String uuid) {
        this.uuid = uuid;
    }

    /**
     * Returns the version of user settings.
     *
     * @return Version number of user settings.
     */
    @SuppressWarnings("unused")
    Long getVersion() {
        return version;
    }

    /**
     * Sets the version number of user settings.
     *
     * @param version version number of user settings
     */
    @SuppressWarnings({"unused", "SameParameterValue"})
    void setVersion(Long version) {
        this.version = version;
    }

    /**
     * Returns the user.
     *
     * @return A user object.
     */
    public User getUser() {
        return user;
    }

    /**
     * Sets the user
     *
     * @param user a user object
     */
    public void setUser(User user) {
        this.user = user;
    }

    /**
     * Returns rows per page displayed in data tables.
     */
    public Long getRowsPerPage() {
        return rowsPerPage;
    }

    /**
     * Sets rows per page displayed in data tables.
     *
     * @param rowsPerPage rows per page
     */
    @SuppressWarnings("unused")
    public void setRowsPerPage(Long rowsPerPage) {
        this.rowsPerPage = rowsPerPage;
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
        if (!(object instanceof UserSettings))
            return false;

        UserSettings userSettings = (UserSettings) object;
        return Objects.equals(uuid, userSettings.getUuid());
    }

    /**
     * Returns a hash code value for user settings.
     *
     * @return A hash code value for user settings.
     */
    @Override
    public final int hashCode() {
        return uuid.hashCode();
    }

    /**
     * Returns a string representation of a UserSettings object.
     *
     * @return A string value for user settings.
     */
    @Override
    public String toString() {
        return new StringJoiner(", ", UserSettings.class.getSimpleName() + "[", "]")
                .add("id=" + id)
                .add("uuid='" + uuid + "'")
                .add("version=" + version)
                .add("user=" + user)
                .add("rowsPerPage=" + rowsPerPage)
                .toString();
    }
}
