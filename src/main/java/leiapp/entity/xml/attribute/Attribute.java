package leiapp.entity.xml.attribute;

import com.fasterxml.jackson.annotation.JsonIgnore;
import leiapp.data.DatedEntity;
import leiapp.entity.xml.tag.Tag;
import org.hibernate.annotations.NaturalId;
import org.hibernate.annotations.OptimisticLockType;
import org.hibernate.annotations.OptimisticLocking;

import javax.persistence.*;
import java.io.Serializable;
import java.util.Objects;
import java.util.StringJoiner;
import java.util.UUID;

/**
 * A class for XML attributes.
 */
@Entity
@OptimisticLocking(type = OptimisticLockType.VERSION)
@Table(name = "xml_attribute", uniqueConstraints = {
        @UniqueConstraint(columnNames = {"name", "tag_id"})
})
public class Attribute extends DatedEntity implements Comparable<Attribute>, Serializable {
    /**
     * ID associated with an attribute.
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    /**
     * A UUID used to distinguish attributes.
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
     * Java class of an attribute.
     */
    @Column(name = "attribute_class")
    private Class<?> attributeClass;

    /**
     * Name of an attribute.
     */
    @Column(name = "name", nullable = false)
    private String name;

    /**
     * Required status of an attribute.
     */
    @Column(name = "required", nullable = false)
    private Boolean required;

    /**
     * The parent tag.
     */
    @ManyToOne
    @JoinColumn(name = "tag_id", nullable = false)
    private Tag tag;

    /**
     * Creates an instance of an attribute.
     */
    public Attribute() {
        uuid = UUID.randomUUID().toString();
    }

    /**
     * Compares this attribute to another one.
     *
     * @param attribute another attribute
     * @return A value.
     */
    @Override
    public int compareTo(Attribute attribute) {
        return getName().compareTo(attribute.getName());
    }

    /**
     * Returns the ID associated with an attribute.
     *
     * @return Primary key of an attribute.
     */
    public Integer getId() {
        return id;
    }

    /**
     * Sets the ID of an attribute.
     *
     * @param id ID of an attribute
     */
    @SuppressWarnings({"unused", "SameParameterValue"})
    void setId(Integer id) {
        this.id = id;
    }

    /**
     * Returns the UUID of an attribute.
     *
     * @return UUID of an attribute.
     */
    public String getUuid() {
        return uuid;
    }

    /**
     * Sets the UUID of an attribute.
     *
     * @param uuid the UUID of an attribute
     */
    @SuppressWarnings("unused")
    public void setUuid(String uuid) {
        this.uuid = uuid;
    }

    /**
     * Returns the version of an attribute.
     *
     * @return Version number of an attribute.
     */
    @SuppressWarnings("unused")
    Long getVersion() {
        return version;
    }

    /**
     * Sets the version number of an attribute.
     *
     * @param version version number of an attribute
     */
    @SuppressWarnings({"unused", "SameParameterValue"})
    void setVersion(Long version) {
        this.version = version;
    }

    /**
     * Returns the Java class of an attribute.
     *
     * @return A Java class.
     */
    public Class<?> getAttributeClass() {
        return attributeClass;
    }

    /**
     * Sets the Java class of an attribute.
     *
     * @param attributeClass a Java class
     */
    public void setAttributeClass(Class<?> attributeClass) {
        this.attributeClass = attributeClass;
    }

    /**
     * Returns the name of an attribute.
     *
     * @return A name string.
     */
    public String getName() {
        return name;
    }

    /**
     * Sets the name of an attribute.
     *
     * @param name a name string
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * Returns the required status of an attribute.
     *
     * @return A boolean value.
     */
    public Boolean getRequired() {
        return required;
    }

    /**
     * Sets the required status of an attribute.
     *
     * @param required a boolean value
     */
    public void setRequired(Boolean required) {
        this.required = required;
    }

    /**
     * Returns the parent tag.
     *
     * @return A tag.
     */
    public Tag getTag() {
        return tag;
    }

    /**
     * Sets the parent tag.
     *
     * @param tag a tag
     */
    public void setTag(Tag tag) {
        this.tag = tag;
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
        if (!(object instanceof Attribute))
            return false;

        Attribute attribute = (Attribute) object;
        return Objects.equals(uuid, attribute.getUuid());
    }

    /**
     * Returns a hash code value for an attribute.
     *
     * @return A hash code value for an attribute.
     */
    @Override
    public final int hashCode() {
        return uuid.hashCode();
    }

    /**
     * Returns a string representation of an attribute object.
     *
     * @return A string value for an attribute.
     */
    @Override
    public String toString() {
        return new StringJoiner(", ", Attribute.class.getSimpleName() + "[", "]")
                .add("id=" + id)
                .add("uuid='" + uuid + "'")
                .add("version=" + version)
                .add("attributeClass='" + attributeClass + "'")
                .add("name='" + name + "'")
                .add("required=" + required)
                .add("tag=" + tag)
                .toString();
    }
}
