package leiapp.entity.molecule.node;

import com.fasterxml.jackson.annotation.JsonIgnore;
import leiapp.data.DatedEntity;
import leiapp.entity.article.Article;
import leiapp.entity.molecule.Molecule;
import leiapp.entity.molecule.classifier.MoleculeClassifier;
import org.hibernate.annotations.NaturalId;
import org.hibernate.annotations.OptimisticLockType;
import org.hibernate.annotations.OptimisticLocking;

import javax.persistence.*;
import java.io.Serializable;
import java.util.*;

/**
 * Represents a tree node to structure molecules.
 */
@Entity
@OptimisticLocking(type = OptimisticLockType.VERSION)
@Table(name = "molecule_node")
public class MoleculeNode extends DatedEntity implements Serializable {
    /**
     * Types of nodes.
     */
    public enum Type {
        NORMAL, DEFAULT, ROOT
    }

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
     * For numbering nodes which don’t have a classifier.
     */
    @Column(name = "numbering")
    private String numbering;

    /**
     * Type of node.
     */
    @Enumerated(EnumType.STRING)
    @Column(name = "type", nullable = false)
    private Type type;

    /**
     * The article a molecule belongs to.
     */
    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "article_id")
    private Article article;

    /**
     * Child nodes of a node.
     */
    @JsonIgnore
    @OneToMany(fetch = FetchType.LAZY, mappedBy = "parent")
    private final List<MoleculeNode> children = new ArrayList<>();

    /**
     * Molecules attached to a node.
     */
    @JsonIgnore
    @OneToMany(fetch = FetchType.LAZY, mappedBy = "node")
    private final List<Molecule> molecules = new ArrayList<>();

    /**
     * Parent node of a node.
     */
    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "parent_id")
    private MoleculeNode parent;

    /**
     * Creates a node.
     */
    public MoleculeNode() {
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
     * Returns the numbering of a node.
     *
     * @return A string or null.
     */
    public String getNumbering() {
        return numbering;
    }

    /**
     * Sets the numbering of a node.
     *
     * @param numbering node numbering
     */
    public void setNumbering(String numbering) {
        this.numbering = numbering;
    }

    /**
     * Returns the node type.
     *
     * @return A node type.
     */
    public Type getType() {
        return type;
    }

    /**
     * Sets a node type.
     *
     * @param type a node type
     */
    public void setType(Type type) {
        this.type = type;
    }

    /**
     * Returns the article of a molecule.
     *
     * @return An article.
     */
    public Article getArticle() {
        return article;
    }

    /**
     * Sets the article of a molecule.
     *
     * @param article an article
     */
    public void setArticle(Article article) {
        this.article = article;
    }

    /**
     * Returns the children of a node.
     *
     * @return A list of child nodes.
     */
    public List<MoleculeNode> getChildren() {
        return children;
    }

    /**
     * Returns a list of molecules attached to a node.
     *
     * @return A list of molecules.
     */
    public List<Molecule> getMolecules() {
        return molecules;
    }

    /**
     * Returns the parent node of a node.
     *
     * @return A parent node.
     */
    public MoleculeNode getParent() {
        return parent;
    }

    /**
     * Sets the parent node of a node.
     *
     * @param parent a parent node
     */
    public void setParent(MoleculeNode parent) {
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
        if (!(object instanceof MoleculeNode))
            return false;

        MoleculeNode moleculeNode = (MoleculeNode) object;
        return Objects.equals(uuid, moleculeNode.getUuid());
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
        return new StringJoiner(", ", MoleculeNode.class.getSimpleName() + "[", "]")
                .add("id=" + id)
                .add("uuid='" + uuid + "'")
                .add("version=" + version)
                .add("classifier=" + classifier)
                .add("differentiator='" + differentiator + "'")
                .add("numbering='" + numbering + "'")
                .add("type=" + type)
                .toString();
    }
}
