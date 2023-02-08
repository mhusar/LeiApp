package leiapp.entity.sector;

import com.fasterxml.jackson.annotation.JsonIgnore;
import leiapp.data.DatedEntity;
import org.hibernate.annotations.NaturalId;
import org.hibernate.annotations.OptimisticLockType;
import org.hibernate.annotations.OptimisticLocking;

import javax.persistence.*;
import java.io.Serializable;
import java.util.*;

/**
 * Represents a sector of an etymon.
 */
@Entity
@OptimisticLocking(type = OptimisticLockType.VERSION)
@Table(name = "sector")
public class Sector extends DatedEntity implements Serializable {
    /**
     * ID associated with a sector.
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    /**
     * A UUID used to distinguish etymons.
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
     * Abbreviation of a sector.
     */
    @Column(name = "abbreviation", nullable = false)
    private String abbreviation;

    /**
     * Description of a sector.
     */
    @Column(name = "description", nullable = false)
    private String description;

    /**
     * Determines if the language of a sector is exotic.
     */
    @Column(name = "is_exotic_language", nullable = false)
    private Boolean isExoticLanguage;

    /**
     * Determines if the language of a sector is “another” language.
     */
    @Column(name = "is_other_language", nullable = false)
    private Boolean isOtherLanguage;

    /**
     * Determines if a sector is available in a dropdown menu.
     */
    @Column(name = "is_selectable", nullable = false)
    private Boolean isSelectable;

    /**
     * Name of a sector.
     */
    @Column(name = "name", nullable = false)
    private String name;

    /**
     * Path of a sector in the hierarchy of sectors.
     *
     * Example: 0001-0006-0002-0002-0011-0001
     */
    @Column(name = "path", nullable = false)
    private String path;

    /**
     * Child sectors of a sector.
     */
    @JsonIgnore
    @OneToMany(fetch = FetchType.LAZY)
    @JoinTable(name = "sector__sector",
            joinColumns = {@JoinColumn(name = "parent_id")},
            inverseJoinColumns = {@JoinColumn(name = "child_id")})
    @OrderColumn(name = "index")
    private final List<Sector> children = new ArrayList<>();

    /**
     * Creates a sector.
     */
    public Sector() {
        uuid = UUID.randomUUID().toString();
    }

    /**
     * Returns the ID associated with a sector.
     *
     * @return Primary key of a sector.
     */
    public Integer getId() {
        return id;
    }

    /**
     * Sets the ID of a sector.
     *
     * @param id ID of a sector
     */
    @SuppressWarnings({"unused", "SameParameterValue"})
    void setId(Integer id) {
        this.id = id;
    }

    /**
     * Returns the UUID of a sector.
     *
     * @return UUID of a sector.
     */
    public String getUuid() {
        return uuid;
    }

    /**
     * Sets the UUID of a sector.
     *
     * @param uuid the UUID of a sector
     */
    @SuppressWarnings("unused")
    public void setUuid(String uuid) {
        this.uuid = uuid;
    }

    /**
     * Returns the version of a sector.
     *
     * @return Version number of a sector.
     */
    @SuppressWarnings("unused")
    Long getVersion() {
        return version;
    }

    /**
     * Sets the version number of a sector.
     *
     * @param version version number of a sector
     */
    @SuppressWarnings({"unused", "SameParameterValue"})
    void setVersion(Long version) {
        this.version = version;
    }

    /**
     * Returns the abbreviation of a sector.
     *
     * @return An abbreviation string.
     */
    public String getAbbreviation() {
        return abbreviation;
    }

    /**
     * Sets the abbreviation of a sector.
     *
     * @param abbreviation an abbreviation string
     */
    public void setAbbreviation(String abbreviation) {
        this.abbreviation = abbreviation;
    }

    /**
     * Returns the description of a sector.
     *
     * @return a description string
     */
    public String getDescription() {
        return description;
    }

    /**
     * Sets the description of a sector.
     *
     * @param description a description string
     */
    public void setDescription(String description) {
        this.description = description;
    }

    /**
     * Returns the exotic language status of a sector.
     *
     * @return A boolean value.
     */
    public Boolean getExoticLanguage() {
        return isExoticLanguage;
    }

    /**
     * Determines if a sector is an exotic language.
     *
     * @param isExoticLanguage a boolean value
     */
    public void setExoticLanguage(Boolean isExoticLanguage) {
        this.isExoticLanguage = isExoticLanguage;
    }

    /**
     * Returns the other language status of a sector.
     *
     * @return A boolean value.
     */
    public Boolean getOtherLanguage() {
        return isOtherLanguage;
    }

    /**
     * Determines if a sector is another language.
     *
     * @param isOtherLanguage a boolean value
     */
    public void setOtherLanguage(Boolean isOtherLanguage) {
        this.isOtherLanguage = isOtherLanguage;
    }

    /**
     * Returns the selectable status of a sector.
     *
     * @return A boolean value.
     */
    public Boolean getSelectable() {
        return isSelectable;
    }

    /**
     * Determines if a sector is selectable.
     *
     * @param isSelectable a boolean value
     */
    public void setSelectable(Boolean isSelectable) {
        this.isSelectable = isSelectable;
    }

    /**
     * Returns the name of a sector.
     *
     * @return A sector name.
     */
    public String getName() {
        return name;
    }

    /**
     * Sets the name of a sector.
     *
     * @param name a sector name
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * Returns the path of a sector.
     *
     * @return A path string.
     */
    public String getPath() {
        return path;
    }

    /**
     * Sets the path of a string.
     *
     * @param path a path string
     */
    public void setPath(String path) {
        this.path = path;
    }

    /**
     * Returns the children of a sector.
     *
     * @return A list of child sectors.
     */
    public List<Sector> getChildren() {
        return children;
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
        if (!(object instanceof Sector))
            return false;

        Sector sector = (Sector) object;
        return Objects.equals(uuid, sector.getUuid());
    }

    /**
     * Returns a hash code value for a sector.
     *
     * @return A hash code value for a sector.
     */
    @Override
    public final int hashCode() {
        return uuid.hashCode();
    }

    /**
     * Returns a string representation of a sector object.
     *
     * @return A string value for a sector.
     */
    @Override
    public String toString() {
        return new StringJoiner(", ", Sector.class.getSimpleName() + "[", "]")
                .add("id=" + id)
                .add("uuid='" + uuid + "'")
                .add("version=" + version)
                .add("abbreviation='" + abbreviation + "'")
                .add("description='" + description + "'")
                .add("isExoticLanguage=" + isExoticLanguage)
                .add("isOtherLanguage=" + isOtherLanguage)
                .add("isSelectable=" + isSelectable)
                .add("name='" + name + "'")
                .add("path='" + path + "'")
                .toString();
    }
}
