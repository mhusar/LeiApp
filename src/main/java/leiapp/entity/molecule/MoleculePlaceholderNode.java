package leiapp.entity.molecule;

import com.fasterxml.jackson.annotation.JsonIgnore;
import leiapp.data.DatedEntity;
import leiapp.entity.article.ArticlePlaceholder;
import org.hibernate.annotations.NaturalId;
import org.hibernate.annotations.OptimisticLockType;
import org.hibernate.annotations.OptimisticLocking;

import javax.persistence.*;
import java.io.Serializable;
import java.util.*;

/**
 * Represents a tree node to structure placeholder molecules.
 */
@Entity
@OptimisticLocking(type = OptimisticLockType.VERSION)
@Table(name = "molecule_placeholder_node")
public class MoleculePlaceholderNode extends DatedEntity implements Serializable {
    /**
     * ID associated with a node.
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    /**
     * A UUID used to distinguish nodes.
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
     * Classification of a node.
     */
    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "classifier_id")
    private MoleculeClassifier classifier;

    /**
     * Differentiator string for a node.
     */
    @Column(name = "differentiator")
    private String differentiator;

    /**
     * An index value used to order root nodes or child nodes of a node.
     */
    @Column(name = "index", nullable = false)
    private Integer index;

    /**
     * Determines if a node is a default node.
     */
    @Column(name = "is_default", nullable = false)
    private Boolean isDefault;

    /**
     * The article a molecule placeholder belongs to.
     */
    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "article_id")
    private ArticlePlaceholder article;

    /**
     * ID of the parent node. May be null for a root node.
     */
    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "parent_id")
    private MoleculePlaceholderNode parent;

    /**
     * Child nodes of a node.
     */
    @JsonIgnore
    @OneToMany(cascade = CascadeType.ALL, fetch = FetchType.LAZY, mappedBy = "parent")
    @OrderBy("index")
    private final List<MoleculePlaceholderNode> children = new ArrayList<>();

    /**
     * Molecule placeholders attached to a node.
     */
    @JsonIgnore
    @OneToMany(cascade = CascadeType.ALL, fetch = FetchType.LAZY, mappedBy = "node")
    @OrderBy("index")
    private final List<MoleculePlaceholder> moleculePlaceholders = new ArrayList<>();

    /**
     * Creates a node.
     */
    public MoleculePlaceholderNode() {
        uuid = UUID.randomUUID().toString();
    }

    /**
     * Returns the ID associated with a node.
     *
     * @return Primary key of a node.
     */
    public Integer getId() {
        return id;
    }

    /**
     * Sets the ID of a node.
     *
     * @param id the ID of node
     */
    @SuppressWarnings({"unused", "SameParameterValue"})
    void setId(Integer id) {
        this.id = id;
    }

    /**
     * Returns the UUID of a node.
     *
     * @return UUID of a node.
     */
    public String getUuid() {
        return uuid;
    }

    /**
     * Sets the UUID of a node.
     *
     * @param uuid the UUID of a node
     */
    @SuppressWarnings("unused")
    public void setUuid(String uuid) {
        this.uuid = uuid;
    }

    /**
     * Returns the version of a node.
     *
     * @return Version number of anode.
     */
    @SuppressWarnings("unused")
    Long getVersion() {
        return version;
    }

    /**
     * Sets the version number of a node.
     *
     * @param version version number of a node
     */
    @SuppressWarnings({"unused", "SameParameterValue"})
    void setVersion(Long version) {
        this.version = version;
    }

    /**
     * Returns the classifier of a node.
     *
     * @return A classifier.
     */
    public MoleculeClassifier getClassifier() {
        return classifier;
    }

    /**
     * Sets the classifier of a node.
     *
     * @param classifier classifier
     */
    public void setClassifier(MoleculeClassifier classifier) {
        this.classifier = classifier;
    }

    /**
     * Returns the differentiator string of a node.
     *
     * @return A differentiator string or null.
     */
    public String getDifferentiator() {
        return differentiator;
    }

    /**
     * Sets the differentiator string of a node.
     *
     * @param differentiator a differentiator string
     */
    public void setDifferentiator(String differentiator) {
        this.differentiator = differentiator;
    }

    /**
     * Returns the index of a node.
     *
     * @return Returns the index of a node.
     */
    public Integer getIndex() {
        return index;
    }

    /**
     * Sets the index of a node.
     *
     * @param index node index
     */
    public void setIndex(Integer index) {
        this.index = index;
    }

    /**
     * Returns the default state of a node.
     *
     * @return True or false.
     */
    public Boolean getDefault() {
        return isDefault;
    }

    /**
     * Sets the default state of a node.
     *
     * @param isDefault default state
     */
    public void setDefault(Boolean isDefault) {
        this.isDefault = isDefault;
    }

    /**
     * Returns the article of a molecule placeholder.
     *
     * @return An article.
     */
    public ArticlePlaceholder getArticle() {
        return article;
    }

    /**
     * Sets the article of a molecule placeholder.
     *
     * @param article an article
     */
    public void setArticle(ArticlePlaceholder article) {
        this.article = article;
    }

    /**
     * Returns the parent node.
     *
     * @return A node or null.
     */
    public MoleculePlaceholderNode getParent() {
        return parent;
    }

    /**
     * Sets the parent node.
     *
     * @param parent a parent node
     */
    public void setParent(MoleculePlaceholderNode parent) {
        this.parent = parent;
    }

    /**
     * Returns the children of a node.
     *
     * @return A list of child nodes.
     */
    public List<MoleculePlaceholderNode> getChildren() {
        return children;
    }

    /**
     * Returns a list of molecule placeholders attached to a node.
     *
     * @return A list of molecule placeholders.
     */
    public List<MoleculePlaceholder> getMoleculePlaceholders() {
        return moleculePlaceholders;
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
        if (!(object instanceof MoleculePlaceholderNode))
            return false;

        MoleculePlaceholderNode moleculePlaceholderNode = (MoleculePlaceholderNode) object;
        return Objects.equals(uuid, moleculePlaceholderNode.getUuid());
    }

    /**
     * Returns a hash code value for a node.
     *
     * @return A hash code value for a node.
     */
    @Override
    public final int hashCode() {
        return uuid.hashCode();
    }

    /**
     * Returns a string representation of a node.
     *
     * @return A string value for a node.
     */
    @Override
    public String toString() {
        return new StringJoiner(", ", MoleculePlaceholderNode.class.getSimpleName() + "[", "]")
                .add("id=" + id)
                .add("uuid='" + uuid + "'")
                .add("version=" + version)
                .add("classifier=" + classifier)
                .add("differentiator='" + differentiator + "'")
                .add("index=" + index)
                .add("parent=" + parent)
                .toString();
    }
}
