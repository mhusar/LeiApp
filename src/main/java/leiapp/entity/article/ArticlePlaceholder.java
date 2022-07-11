package leiapp.entity.article;

import com.fasterxml.jackson.annotation.JsonIgnore;
import leiapp.data.DatedEntity;
import leiapp.entity.moleculeplaceholder.MoleculePlaceholder;
import leiapp.entity.moleculeplaceholder.node.MoleculePlaceholderNode;
import org.hibernate.annotations.NaturalId;
import org.hibernate.annotations.OptimisticLockType;
import org.hibernate.annotations.OptimisticLocking;

import javax.persistence.*;
import java.io.Serializable;
import java.util.*;

/**
 * Represents a placeholder for an article.
 */
@Entity
@OptimisticLocking(type = OptimisticLockType.VERSION)
@Table(name = "article_placeholder")
public class ArticlePlaceholder extends DatedEntity implements Serializable {
    /**
     * ID associated with an article placeholder.
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    /**
     * A UUID used to distinguish molecule placeholders.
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
     * An identifier string used to identify an article placeholder.
     */
    @Column(name = "identifier", nullable = false)
    private String identifier;

    /**
     * Molecule placeholders attached to an article.
     */
    @JsonIgnore
    @OneToMany(cascade = CascadeType.ALL, fetch = FetchType.LAZY, mappedBy = "article")
    private final List<MoleculePlaceholder> molecules = new ArrayList<>();

    /**
     * Molecule nodes attached to an article.
     */
    @JsonIgnore
    @OneToMany(cascade = CascadeType.ALL, fetch = FetchType.LAZY, mappedBy = "article")
    private final List<MoleculePlaceholderNode> nodes = new ArrayList<>();

    /**
     * Creates an article placeholder.
     */
    public ArticlePlaceholder() {
        uuid = UUID.randomUUID().toString();
    }

    /**
     * Returns the ID associated with an article placeholder.
     *
     * @return Primary key of an article placeholder.
     */
    public Integer getId() {
        return id;
    }

    /**
     * Sets the ID of an article placeholder.
     *
     * @param id the ID of molecule placeholder
     */
    @SuppressWarnings({"unused", "SameParameterValue"})
    void setId(Integer id) {
        this.id = id;
    }

    /**
     * Returns the UUID of an article placeholder.
     *
     * @return UUID of an article placeholder.
     */
    public String getUuid() {
        return uuid;
    }

    /**
     * Sets the UUID of an article placeholder.
     *
     * @param uuid the UUID of an article placeholder
     */
    @SuppressWarnings("unused")
    public void setUuid(String uuid) {
        this.uuid = uuid;
    }

    /**
     * Returns the version of an article placeholder.
     *
     * @return Version number of amolecule placeholder.
     */
    @SuppressWarnings("unused")
    Long getVersion() {
        return version;
    }

    /**
     * Sets the version number of an article placeholder.
     *
     * @param version version number of an article placeholder
     */
    @SuppressWarnings({"unused", "SameParameterValue"})
    void setVersion(Long version) {
        this.version = version;
    }

    /**
     * Returns the identifier string used to identify real molecules.
     *
     * @return Identifier string.
     */
    public String getIdentifier() {
        return identifier;
    }

    /**
     * Sets the identifier string used to identify real molecules.
     *
     * @param identifier identifier string
     */
    public void setIdentifier(String identifier) {
        this.identifier = identifier;
    }

    /**
     * Returns the molecule placeholders of an article.
     *
     * @return A list of molecule placeholders.
     */
    public List<MoleculePlaceholder> getMolecules() {
        return molecules;
    }

    /**
     * Returns the molecule nodes of an article.
     *
     * @return A list of nodes.
     */
    public List<MoleculePlaceholderNode> getNodes() {
        return nodes;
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
        if (!(object instanceof ArticlePlaceholder))
            return false;

        ArticlePlaceholder articlePlaceholder = (ArticlePlaceholder) object;
        return Objects.equals(uuid, articlePlaceholder.getUuid());
    }

    /**
     * Returns a hash code value for an article placeholder.
     *
     * @return A hash code value for an article placeholder.
     */
    @Override
    public final int hashCode() {
        return uuid.hashCode();
    }

    /**
     * Returns a string representation of an article placeholder.
     *
     * @return A string value for an article placeholder.
     */
    @Override
    public String toString() {
        return new StringJoiner(", ", ArticlePlaceholder.class.getSimpleName() + "[", "]")
                .add("id=" + id)
                .add("uuid='" + uuid + "'")
                .add("version=" + version)
                .add("identifier='" + identifier + "'")
                .toString();
    }
}
