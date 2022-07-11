package leiapp.entity.moleculeplaceholder.classifier;

import com.fasterxml.jackson.annotation.JsonIgnore;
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
 * Represents a classifier for molecule nodes.
 */
@Entity
@OptimisticLocking(type = OptimisticLockType.VERSION)
@Table(name = "molecule_classifier")
public class MoleculeClassifier extends DatedEntity implements Serializable {
    /**
     * ID associated with a classifier.
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    /**
     * A UUID used to distinguish classifiers.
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
     * Description of a classifier.
     */
    @Column(name = "description", nullable = false, unique = true)
    private String description;

    /**
     * An identifier for classifiers.
     */
    @Column(name = "identifier", nullable = false, unique = true)
    private Integer identifier;

    /**
     * Description of a classifier.
     */
    @Column(name = "short_description", nullable = false, unique = true)
    private String shortDescription;

    /**
     * Creates a classifier.
     */
    public MoleculeClassifier() {
        uuid = UUID.randomUUID().toString();
    }

    /**
     * Returns the ID associated with a classifier.
     *
     * @return Primary key of a classifier.
     */
    public Integer getId() {
        return id;
    }

    /**
     * Sets the ID of a classifier.
     *
     * @param id the ID of classifier
     */
    @SuppressWarnings({"unused", "SameParameterValue"})
    void setId(Integer id) {
        this.id = id;
    }

    /**
     * Returns the UUID of a classifier.
     *
     * @return UUID of a classifier.
     */
    public String getUuid() {
        return uuid;
    }

    /**
     * Sets the UUID of a classifier.
     *
     * @param uuid the UUID of a classifier
     */
    @SuppressWarnings("unused")
    public void setUuid(String uuid) {
        this.uuid = uuid;
    }

    /**
     * Returns the version of a classifier.
     *
     * @return Version number of aclassifier.
     */
    @SuppressWarnings("unused")
    Long getVersion() {
        return version;
    }

    /**
     * Sets the version number of a classifier.
     *
     * @param version version number of a classifier
     */
    @SuppressWarnings({"unused", "SameParameterValue"})
    void setVersion(Long version) {
        this.version = version;
    }

    /**
     * Returns the description of a classifier.
     *
     * @return Description string.
     */
    public String getDescription() {
        return description;
    }

    /**
     * Sets the description of a classifier.
     *
     * @param description description string
     */
    public void setDescription(String description) {
        this.description = description;
    }

    /**
     * Returns the identifier of a classifier.
     *
     * @return Identifier string.
     */
    public Integer getIdentifier() {
        return identifier;
    }

    /**
     * Sets the identifier of a classifier.
     *
     * @param identifier identifier string
     */
    public void setIdentifier(Integer identifier) {
        this.identifier = identifier;
    }

    /**
     * Returns the short description of a classifier.
     *
     * @return Short description string.
     */
    public String getShortDescription() {
        return shortDescription;
    }

    /**
     * Sets the short description of a classifier.
     *
     * @param shortDescription short description string
     */
    public void setShortDescription(String shortDescription) {
        this.shortDescription = shortDescription;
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
        if (!(object instanceof MoleculeClassifier))
            return false;

        MoleculeClassifier classifier = (MoleculeClassifier) object;
        return Objects.equals(uuid, classifier.getUuid());
    }

    /**
     * Returns a hash code value for a classifier.
     *
     * @return A hash code value for a classifier.
     */
    @Override
    public final int hashCode() {
        return uuid.hashCode();
    }

    /**
     * Returns a string representation of a classifier.
     *
     * @return A string value for a classifier.
     */
    @Override
    public String toString() {
        return new StringJoiner(", ", MoleculeClassifier.class.getSimpleName() + "[", "]")
                .add("id=" + id)
                .add("uuid='" + uuid + "'")
                .add("version=" + version)
                .add("description='" + description + "'")
                .add("identifier=" + identifier)
                .add("shortDescription=" + shortDescription)
                .toString();
    }
}

