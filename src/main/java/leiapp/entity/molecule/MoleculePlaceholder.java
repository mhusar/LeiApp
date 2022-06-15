package leiapp.entity.molecule;

import com.fasterxml.jackson.annotation.JsonIgnore;
import leiapp.data.DatedEntity;
import leiapp.entity.article.ArticlePlaceholder;
import org.hibernate.annotations.NaturalId;
import org.hibernate.annotations.OptimisticLockType;
import org.hibernate.annotations.OptimisticLocking;

import javax.persistence.*;
import java.io.Serializable;
import java.util.Objects;
import java.util.StringJoiner;
import java.util.UUID;

/**
 * Represents a placeholder for a real molecule.
 */
@Entity
@OptimisticLocking(type = OptimisticLockType.VERSION)
@Table(name = "molecule_placeholder")
public class MoleculePlaceholder extends DatedEntity implements Serializable {
    /**
     * ID associated with a molecule placeholder.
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
     * An identifier string used to identify real molecules.
     */
    @Column(name = "identifier", nullable = false)
    private String identifier;

    /**
     * An index value used to order molecule placeholders attached to a node.
     */
    @Column(name = "index", nullable = false)
    private Integer index;

    /**
     * Determines if a molecule is a default molecule.
     */
    @Column(name = "is_default", nullable = false)
    private Boolean isDefault;

    /**
     * The article a molecule placeholder belongs to.
     */
    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "article_id", nullable = false)
    private ArticlePlaceholder article;

    /**
     * The node a molecule placeholder is attached to.
     */
    @ManyToOne(fetch = FetchType.EAGER, optional = false)
    @JoinColumn(name = "node_id", nullable = false)
    private MoleculePlaceholderNode node;

    /**
     * Creates a molecule placeholder.
     */
    public MoleculePlaceholder() {
        uuid = UUID.randomUUID().toString();
    }

    /**
     * Returns the ID associated with a molecule placeholder.
     *
     * @return Primary key of a molecule placeholder.
     */
    public Integer getId() {
        return id;
    }

    /**
     * Sets the ID of a molecule placeholder.
     *
     * @param id the ID of molecule placeholder
     */
    @SuppressWarnings({"unused", "SameParameterValue"})
    void setId(Integer id) {
        this.id = id;
    }

    /**
     * Returns the UUID of a molecule placeholder.
     *
     * @return UUID of a molecule placeholder.
     */
    public String getUuid() {
        return uuid;
    }

    /**
     * Sets the UUID of a molecule placeholder.
     *
     * @param uuid the UUID of a molecule placeholder
     */
    @SuppressWarnings("unused")
    public void setUuid(String uuid) {
        this.uuid = uuid;
    }

    /**
     * Returns the version of a molecule placeholder.
     *
     * @return Version number of amolecule placeholder.
     */
    @SuppressWarnings("unused")
    Long getVersion() {
        return version;
    }

    /**
     * Sets the version number of a molecule placeholder.
     *
     * @param version version number of a molecule placeholder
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
     * Returns the index of a molecule placeholder.
     *
     * @return Returns the index of a molecule placeholder.
     */
    public Integer getIndex() {
        return index;
    }

    /**
     * Sets the index of a molecule placeholder.
     *
     * @param index molecule placeholder index
     */
    public void setIndex(Integer index) {
        this.index = index;
    }

    /**
     * Returns the default state of a molecule placeholder.
     *
     * @return True or false.
     */
    public Boolean getDefault() {
        return isDefault;
    }

    /**
     * Sets the default state of a molecule placeholder.
     *
     * @param isDefault default state
     */
    public void setDefault(Boolean isDefault) {
        this.isDefault = isDefault;
    }

    /**
     * Returns the article a molecule placeholder belongs to.
     *
     * @return An article.
     */
    public ArticlePlaceholder getArticle() {
        return article;
    }

    /**
     * Sets the article a molecule placeholder belongs to.
     *
     * @param article an article
     */
    public void setArticle(ArticlePlaceholder article) {
        this.article = article;
    }

    /**
     * Returns the node a molecule placeholder is attached to.
     *
     * @return A node.
     */
    public MoleculePlaceholderNode getNode() {
        return node;
    }

    /**
     * Sets the node a molecule placeholder is attached to.
     *
     * @param node a node
     */
    public void setNode(MoleculePlaceholderNode node) {
        this.node = node;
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
        if (!(object instanceof MoleculePlaceholder))
            return false;

        MoleculePlaceholder moleculePlaceholder = (MoleculePlaceholder) object;
        return Objects.equals(uuid, moleculePlaceholder.getUuid());
    }

    /**
     * Returns a hash code value for a molecule placeholder.
     *
     * @return A hash code value for a molecule placeholder.
     */
    @Override
    public final int hashCode() {
        return uuid.hashCode();
    }

    /**
     * Returns a string representation of a molecule placeholder.
     *
     * @return A string value for a molecule placeholder.
     */
    @Override
    public String toString() {
        return new StringJoiner(", ", MoleculePlaceholder.class.getSimpleName() + "[", "]")
                .add("id=" + id)
                .add("uuid='" + uuid + "'")
                .add("version=" + version)
                .add("identifier='" + identifier + "'")
                .add("index=" + index)
                .add("isDefault=" + isDefault)
                .toString();
    }
}
