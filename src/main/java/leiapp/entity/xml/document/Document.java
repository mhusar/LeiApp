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
     * Name of a document.
     */
    @Column(name = "name", nullable = false, unique = true)
    private String name;

    /**
     * Root element of a document.
     */
    @Column(name = "root_element", nullable = false)
    private String rootElement;

    /**
     * A schema string which describes the structure of a document.
     */
    @Column(name = "schema", nullable = false)
    private String schema;

    /**
     * Type of document.
     */
    @Enumerated(EnumType.STRING)
    @Column(name = "type", nullable = false, unique = true)
    DocumentType.Type type;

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
     * @param type  identifier of a document
     * @param name        name of a document
     * @param rootElement root element of a document
     * @param schema      schema string of a document
     */
    public Document(DocumentType.Type type, String name, String rootElement, String schema) {
        uuid = UUID.randomUUID().toString();
        this.name = name;
        this.rootElement = rootElement;
        this.schema = schema;
        this.type = type;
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
     * Return the root element of a document.
     *
     * @return Root element of a document.
     */
    public String getRootElement() {
        return rootElement;
    }

    /**
     * Sets the root element of a document.
     *
     * @param rootElement root element of a document
     */
    public void setRootElement(String rootElement) {
        this.rootElement = rootElement;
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
     * Returns the identifier of a document.
     *
     * @return Identifier of a document.
     */
    public DocumentType.Type getType() {
        return type;
    }

    /**
     * Sets the identifier of a document.
     *
     * @param type identifier of a document
     */
    public void setType(DocumentType.Type type) {
        this.type = type;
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
                .add("name='" + name + "'")
                .add("rootElement='" + rootElement + "'")
                .add("schema='" + schema + "'")
                .add("type='" + type + "'")
                .toString();
    }
}
