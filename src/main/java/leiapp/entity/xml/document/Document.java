package leiapp.entity.xml.document;

import com.fasterxml.jackson.annotation.JsonIgnore;
import leiapp.entity.xml.tag.Tag;
import org.hibernate.annotations.NaturalId;
import org.hibernate.annotations.OptimisticLockType;
import org.hibernate.annotations.OptimisticLocking;

import javax.persistence.*;
import java.io.Serializable;
import java.util.*;

/**
 * A class for XML documents.
 */
@Entity
@OptimisticLocking(type = OptimisticLockType.VERSION)
@Table(name = "xml_document")
public class Document implements Serializable {
    /**
     * ID associated with a document.
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    /**
     * A UUID used to distinguish documents.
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
     * Closing tag of root element.
     */
    @Column(name = "closing_tag", nullable = false)
    private String closingTag;

    /**
     * Name of a document.
     */
    @Column(name = "name", nullable = false, unique = true)
    private String name;

    /**
     * Opening tag of root element with attributes.
     */
    @Column(name = "opening_tag", nullable = false)
    private String openingTag;

    /**
     * Profile of a document.
     */
    @Enumerated(EnumType.STRING)
    @Column(name = "profile", nullable = false, unique = true)
    DocumentProfile.Profile profile;

    /**
     * A schema string which describes the structure of a document.
     */
    @Column(name = "schema", nullable = false)
    private String schema;

    /**
     * Tags of a document.
     */
    @OneToMany(mappedBy = "document", fetch = FetchType.LAZY, cascade = CascadeType.ALL)
    @OrderBy("name")
    private final List<Tag> tags = new ArrayList<>();

    /**
     * Creates an instance of a document.
     */
    public Document() {
        uuid = UUID.randomUUID().toString();
    }

    /**
     * Creates an instance of a document.
     *
     * @param profile    profile of a document
     * @param closingTag closing tag of a document
     * @param name       name of a document
     * @param openingTag opening tag of a document
     * @param schema     schema string of a document
     */
    public Document(DocumentProfile.Profile profile, String closingTag, String name, String openingTag, String schema) {
        uuid = UUID.randomUUID().toString();
        this.closingTag = closingTag;
        this.name = name;
        this.openingTag = openingTag;
        this.schema = schema;
        this.profile = profile;
    }

    /**
     * Returns the ID associated with a document.
     *
     * @return Primary key of a document.
     */
    public Integer getId() {
        return id;
    }

    /**
     * Sets the ID of a document.
     *
     * @param id ID of a document
     */
    @SuppressWarnings({"unused", "SameParameterValue"})
    void setId(Integer id) {
        this.id = id;
    }

    /**
     * Returns the UUID of a document.
     *
     * @return UUID of a document.
     */
    public String getUuid() {
        return uuid;
    }

    /**
     * Sets the UUID of a document.
     *
     * @param uuid the UUID of a document
     */
    @SuppressWarnings("unused")
    public void setUuid(String uuid) {
        this.uuid = uuid;
    }

    /**
     * Returns the version of a document.
     *
     * @return Version number of a document.
     */
    @SuppressWarnings("unused")
    Long getVersion() {
        return version;
    }

    /**
     * Sets the version number of a document.
     *
     * @param version version number of a document
     */
    @SuppressWarnings({"unused", "SameParameterValue"})
    void setVersion(Long version) {
        this.version = version;
    }

    /**
     * Returns the closing tag of an XML document.
     *
     * @return A string.
     */
    public String getClosingTag() {
        return closingTag;
    }

    /**
     * Sets the closing tag of an XML document.
     *
     * @param closingTag a string
     */
    public void setClosingTag(String closingTag) {
        this.closingTag = closingTag;
    }

    /**
     * Returns the name of a document.
     *
     * @return A name string.
     */
    public String getName() {
        return name;
    }

    /**
     * Sets the name of a document.
     *
     * @param name a name string
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * Returns the opening tag of an XML document.
     *
     * @return A string.
     */
    public String getOpeningTag() {
        return openingTag;
    }

    /**
     * Sets the opening tag of an XML document.
     *
     * @param openingTag a string
     */
    public void setOpeningTag(String openingTag) {
        this.openingTag = openingTag;
    }

    /**
     * Returns the profile of a document.
     *
     * @return Profile of a document.
     */
    public DocumentProfile.Profile getProfile() {
        return profile;
    }

    /**
     * Sets the profile of a document.
     *
     * @param profile profile of a document
     */
    public void setProfile(DocumentProfile.Profile profile) {
        this.profile = profile;
    }

    /**
     * Returns the schema of a document.
     *
     * @return Schema of a document.
     */
    public String getSchema() {
        return schema;
    }

    /**
     * Sets the schema of a document.
     *
     * @param schema schema of a document
     */
    public void setSchema(String schema) {
        this.schema = schema;
    }

    /**
     * Returns a list of tags.
     *
     * @return A list of tags.
     */
    public List<Tag> getTags() {
        return tags;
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
        if (!(object instanceof Document))
            return false;

        Document document = (Document) object;
        return Objects.equals(uuid, document.getUuid());
    }

    /**
     * Returns a hash code value for a document.
     *
     * @return A hash code value for a document.
     */
    @Override
    public final int hashCode() {
        return uuid.hashCode();
    }

    /**
     * Returns a string representation of a document object.
     *
     * @return A string value for a document.
     */
    @Override
    public String toString() {
        return new StringJoiner(", ", Document.class.getSimpleName() + "[", "]")
                .add("id=" + id)
                .add("uuid='" + uuid + "'")
                .add("version=" + version)
                .add("closingTag='" + closingTag + "'")
                .add("name='" + name + "'")
                .add("openingTag='" + openingTag + "'")
                .add("profile=" + profile)
                .add("schema='" + schema + "'")
                .toString();
    }
}
