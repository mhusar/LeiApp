package leiapp.entity.sector;

import com.fasterxml.jackson.annotation.JsonIgnore;
import leiapp.data.DatedEntity;
import leiapp.entity.geography.LangGeo;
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
     * Types of sectors.
     */
    public enum Type {
        DEFAULT, NORMAL, ROOT
    }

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
     * Determines if a sector is available in a dropdown menu.
     */
    @Column(name = "available", nullable = false)
    private Boolean available;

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
     * A field used to mark a sector as selected.
     */
    @Transient
    private boolean selected;

    /**
     * Type of sector.
     */
    @Enumerated(EnumType.STRING)
    @Column(name = "type", nullable = false)
    private Type type;

    /**
     * Child sectors of a sector.
     */
    @OneToMany(cascade = { CascadeType.MERGE, CascadeType.PERSIST }, fetch = FetchType.LAZY, mappedBy = "parent")
    private final List<Sector> children = new ArrayList<>();

    /**
     * Language geography entities attached to a sector.
     */
    @OneToMany(cascade = { CascadeType.MERGE, CascadeType.PERSIST }, fetch = FetchType.LAZY, mappedBy = "sector")
    private final List<LangGeo> langGeos = new ArrayList<>();

    /**
     * Parent sector of a sector.
     */
    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "parent_id")
    private Sector parent;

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
     * Returns the available status of a sector.
     *
     * @return A boolean value.
     */
    public Boolean getAvailable() {
        return available;
    }

    /**
     * Determines if a sector is available.
     *
     * @param available a boolean value
     */
    public void setAvailable(Boolean available) {
        this.available = available;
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
     * Returns the selected state.
     *
     * @return True or false.
     */
    public boolean getSelected() {
        return selected;
    }

    /**
     * Sets the selected state.
     *
     * @param selected selected state
     */
    public void setSelected(boolean selected) {
        this.selected = selected;
    }

    /**
     * Returns the sector type.
     *
     * @return A sector type.
     */
    public Type getType() {
        return type;
    }

    /**
     * Sets a sector type.
     *
     * @param type a sector type
     */
    public void setType(Type type) {
        this.type = type;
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
     * Returns a list of language geography entities attached to a sector.
     *
     * @return A list of language geography entities.
     */
    public List<LangGeo> getLangGeos() {
        return langGeos;
    }

    /**
     * Returns the parent sector of a sector.
     *
     * @return A parent sector.
     */
    public Sector getParent() {
        return parent;
    }

    /**
     * Sets the parent sector of a sector.
     *
     * @param parent a parent sector
     */
    public void setParent(Sector parent) {
        this.parent = parent;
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
                .add("isAvailable=" + available)
                .add("name='" + name + "'")
                .add("path='" + path + "'")
                .add("selected=" + selected)
                .add("type=" + type)
                .toString();
    }
}
