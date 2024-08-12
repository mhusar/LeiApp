package leiapp.entity.xml.tag;

import com.fasterxml.jackson.annotation.JsonIgnore;
import leiapp.data.DatedEntity;
import leiapp.entity.xml.attribute.Attribute;
import leiapp.entity.xml.document.Document;
import org.hibernate.annotations.NaturalId;
import org.hibernate.annotations.OptimisticLockType;
import org.hibernate.annotations.OptimisticLocking;

import javax.persistence.*;
import java.io.Serializable;
import java.util.*;

/**
 * A class for XML tags.
 */
@Entity
@OptimisticLocking(type = OptimisticLockType.VERSION)
@Table(name = "xml_tag")
public class Tag extends DatedEntity implements Serializable {
    /**
     * ID associated with a tag.
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    /**
     * A UUID used to distinguish tags.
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
     * The parent document.
     */
    @ManyToOne
    @JoinColumn(name = "document_id", nullable = false)
    private Document document;

    /**
     * Name of a tag.
     */
    @Column(name = "name", nullable = false)
    private String name;

    /**
     * Self-closing status of a tag.
     */
    @Column(name = "self_closing", nullable = false)
    private Boolean selfClosing;

    /**
     * A list of attributes.
     */
    @OneToMany(mappedBy = "tag", fetch = FetchType.LAZY, cascade = CascadeType.ALL)
    @OrderBy("name")
    private final List<Attribute> attributes = new ArrayList<>();

    /**
     * Creates an instance of a tag.
     */
    public Tag() {
        uuid = UUID.randomUUID().toString();
    }

    /**
     * Returns the ID associated with a tag.
     *
     * @return Primary key of a tag.
     */
    public Integer getId() {
        return id;
    }

    /**
     * Sets the ID of a tag.
     *
     * @param id ID of a tag
     */
    @SuppressWarnings({"unused", "SameParameterValue"})
    void setId(Integer id) {
        this.id = id;
    }

    /**
     * Returns the UUID of a tag.
     *
     * @return UUID of a tag.
     */
    public String getUuid() {
        return uuid;
    }

    /**
     * Sets the UUID of a tag.
     *
     * @param uuid the UUID of a tag
     */
    @SuppressWarnings("unused")
    public void setUuid(String uuid) {
        this.uuid = uuid;
    }

    /**
     * Returns the version of a tag.
     *
     * @return Version number of a tag.
     */
    @SuppressWarnings("unused")
    Long getVersion() {
        return version;
    }

    /**
     * Sets the version number of a tag.
     *
     * @param version version number of a tag
     */
    @SuppressWarnings({"unused", "SameParameterValue"})
    void setVersion(Long version) {
        this.version = version;
    }

    /** Returns the parent document.
     *
     * @return A document.
     */
    public Document getDocument() {
        return document;
    }

    /**
     * Sets the parent document.
     *
     * @param document a document
     */
    public void setDocument(Document document) {
        this.document = document;
    }

    /**
     * Returns the name of a tag.
     *
     * @return A name string.
     */
    public String getName() {
        return name;
    }

    /**
     * Sets the name of a tag.
     *
     * @param name a name string
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * Returns the self-closing status of a tag.
     *
     * @return A boolean value
     */
    public Boolean getSelfClosing() {
        return selfClosing;
    }

    /**
     * Sets the self-closing status of a tag.
     *
     * @param selfClosing a boolean value
     */
    public void setSelfClosing(Boolean selfClosing) {
        this.selfClosing = selfClosing;
    }

    /**
     * Returns the attributes of a tag.
     *
     * @return A list of attributes.
     */
    public List<Attribute> getAttributes() {
        return attributes;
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
        if (!(object instanceof Tag))
            return false;

        Tag tag = (Tag) object;
        return Objects.equals(uuid, tag.getUuid());
    }

    /**
     * Returns a hash code value for a tag.
     *
     * @return A hash code value for a tag.
     */
    @Override
    public final int hashCode() {
        return uuid.hashCode();
    }

    /**
     * Returns a string representation of a tag object.
     *
     * @return A string value for a tag.
     */
    @Override
    public String toString() {
        return new StringJoiner(", ", Tag.class.getSimpleName() + "[", "]")
                .add("id=" + id)
                .add("uuid='" + uuid + "'")
                .add("version=" + version)
                .add("document=" + document)
                .add("name='" + name + "'")
                .add("selfClosing=" + selfClosing)
                .toString();
    }
}
