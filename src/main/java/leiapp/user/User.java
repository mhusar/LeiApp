package leiapp.user;

import leiapp.auth.AuthUtil;
import leiapp.auth.UserRoles;
import leiapp.data.DatedEntity;
import org.hibernate.annotations.NaturalId;
import org.hibernate.annotations.OptimisticLockType;
import org.hibernate.annotations.OptimisticLocking;

import javax.persistence.*;
import java.io.Serializable;
import java.security.Principal;
import java.util.Arrays;
import java.util.Objects;
import java.util.StringJoiner;
import java.util.UUID;

/**
 * Represents a user.
 */
@Entity
@OptimisticLocking(type = OptimisticLockType.VERSION)
@Table(name = "\"user\"")
public class User extends DatedEntity implements Principal, Serializable {
    /**
     * ID associated with a user.
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    /**
     * A UUID used to distinguish users.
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
     * Defines if a user is able to log in.
     */
    @Column(name = "is_enabled", nullable = false)
    private Boolean enabled;

    /**
     * Hashed password of a user.
     *
     * @see AuthUtil#hashPassword(String, byte[])
     */
    @Column(name = "password", nullable = false)
    private String password;

    /**
     * Real name of a user.
     */
    @Column(name = "real_name", nullable = false, unique = true)
    private String realName;

    /**
     * Role of a user.
     */
    @Enumerated(EnumType.STRING)
    @Column(name = "role", nullable = false)
    private UserRoles.Role role;

    /**
     * Salt bytes used to hash a user’s password.
     *
     * @see AuthUtil#createRandomSaltBytes()
     */
    @Column(name = "salt", nullable = false)
    private byte[] salt;

    /**
     * Settings of a user.
     */
    @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "settings_id")
    private UserSettings settings;

    /**
     * The username associated with a user.
     */
    @Column(name = "username", nullable = false, unique = true)
    private String username;

    /**
     * Creates an instance of a user.
     */
    public User() {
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
     * @param id ID of a user
     */
    @SuppressWarnings({"unused", "SameParameterValue"})
    void setId(Integer id) {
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
    @SuppressWarnings({"unused", "SameParameterValue"})
    public void setUuid(String uuid) {
        this.uuid = uuid;
    }

    /**
     * Returns the version of a user.
     *
     * @return Version number of a user.
     */
    @SuppressWarnings("unused")
    Long getVersion() {
        return version;
    }

    /**
     * Sets the version number of a user.
     *
     * @param version version number of a user
     */
    @SuppressWarnings({"unused", "SameParameterValue"})
    void setVersion(Long version) {
        this.version = version;
    }

    /**
     * Returns the enabled status of a user.
     *
     * @return True if the user is enabled; false otherwise.
     */
    public Boolean getEnabled() {
        return enabled;
    }

    /**
     * Sets the enabled status of the user.
     *
     * @param enabled true or false
     */
    public void setEnabled(Boolean enabled) {
        this.enabled = enabled;
    }

    /**
     * Returns the username of the user.
     *
     * @return A string with the user’s username.
     * @see java.security.Principal
     */
    @Override
    public String getName() {
        return getUsername();
    }

    /**
     * Returns the username of a user.
     *
     * @return The user’s username.
     */
    public String getUsername() {
        return username;
    }

    /**
     * Sets the username of a user.
     *
     * @param username a username
     */
    public void setUsername(String username) {
        this.username = username;
    }

    /**
     * Returns the hashed password of a user.
     *
     * @return A user’s hashed password.
     */
    public String getPassword() {
        return password;
    }

    /**
     * Sets the hashed password of the user.
     *
     * @param password a hashed password
     * @see AuthUtil#hashPassword(String, byte[])
     */
    public void setPassword(String password) {
        this.password = password;
    }

    /**
     * Returns the real name of a user.
     *
     * @return A user’s real name.
     */
    public String getRealName() {
        return realName;
    }

    /**
     * Sets the real name of a user.
     *
     * @param realName a real name
     */
    public void setRealName(String realName) {
        this.realName = realName;
    }

    /**
     * Returns role of a user.
     *
     * @return The role of a user.
     */
    public UserRoles.Role getRole() {
        return role;
    }

    /**
     * Sets a user’s role.
     *
     * @param role the role of a user
     */
    public void setRole(UserRoles.Role role) {
        this.role = role;
    }

    /**
     * Salt bytes used to hash a user’s password.
     *
     * @return A salt byte array.
     */
    public byte[] getSalt() {
        return salt;
    }

    /**
     * Sets the salt used to hash a user’s password.
     *
     * @param salt a byte array
     * @see AuthUtil#createRandomSaltBytes()
     */
    public void setSalt(byte[] salt) {
        this.salt = salt;
    }

    /**
     * Returns the user’s settings.
     *
     * @return User settings.
     */
    public UserSettings getSettings() {
        return settings;
    }

    /**
     * Sets the user’s settings.
     *
     * @param settings user settings
     */
    public void setSettings(UserSettings settings) {
        this.settings = settings;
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
        if (!(object instanceof User))
            return false;

        User user = (User) object;
        return Objects.equals(uuid, user.getUuid());
    }

    /**
     * Returns a hash code value for a user.
     *
     * @return A hash code value for a user.
     */
    @Override
    public final int hashCode() {
        return uuid.hashCode();
    }

    /**
     * Returns a string representation of a User object.
     *
     * @return A string value for a user.
     */
    @Override
    public String toString() {
        return new StringJoiner(", ", User.class.getSimpleName() + "[", "]")
                .add("id=" + id)
                .add("uuid='" + uuid + "'")
                .add("version=" + version)
                .add("enabled=" + enabled)
                .add("password='" + password + "'")
                .add("realName='" + realName + "'")
                .add("role=" + role)
                .add("salt=" + Arrays.toString(salt))
                .add("settings=" + settings)
                .add("username='" + username + "'")
                .toString();
    }
}
