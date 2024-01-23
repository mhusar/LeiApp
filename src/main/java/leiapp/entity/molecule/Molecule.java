package leiapp.entity.molecule;

import com.fasterxml.jackson.annotation.JsonIgnore;
import leiapp.data.DatedEntity;
import leiapp.entity.article.Article;
import leiapp.entity.atom.Atom;
import leiapp.entity.molecule.classifier.MoleculeClassifier;
import leiapp.entity.molecule.node.MoleculeNode;
import org.hibernate.annotations.NaturalId;
import org.hibernate.annotations.OptimisticLockType;
import org.hibernate.annotations.OptimisticLocking;

import javax.persistence.*;
import java.io.Serializable;
import java.util.*;

/**
 * Represents a molecule.
 */
@Entity
@OptimisticLocking(type = OptimisticLockType.VERSION)
@Table(name = "molecule")
public class Molecule extends DatedEntity implements Serializable {
    /**
     * Types of molecules.
     */
    public enum Type {
        NORMAL, DEFAULT
    }

    /**
     * ID associated with a molecule.
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    /**
     * A UUID used to distinguish molecule.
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
     * A definition string.
     */
    @Column(name = "definition", length = 1000, nullable = false)
    private String definition;

    /**
     * The classifier of a node a molecule will be attached to.
     */
    @Transient
    private MoleculeClassifier nextClassifier;

    /**
     * A field used to mark molecules as selected.
     */
    @Transient
    private boolean selected;

    /**
     * A short definition string.
     */
    @Column(name = "short_definition", length = 1000, nullable = false)
    private String shortDefinition;

    /**
     * Type of molecule.
     */
    @Enumerated(EnumType.STRING)
    @Column(name = "type", nullable = false)
    private Type type;

    /**
     * The article a molecule belongs to.
     */
    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "article_id", nullable = false)
    private Article article;

    /**
     * Atoms attached to a molecule.
     */
    @JsonIgnore
    @OneToMany(fetch = FetchType.LAZY, mappedBy = "molecule")
    private final List<Atom> atoms = new ArrayList<>();

    /**
     * The base atom of a molecule.
     */
    @OneToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "base_atom_id")
    private Atom baseAtom;

    /**
     * The node a molecule is attached to.
     */
    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "node_id", nullable = false)
    private MoleculeNode node;

    /**
     * Creates a molecule.
     */
    public Molecule() {
        uuid = UUID.randomUUID().toString();
    }

    /**
     * Returns the ID associated with a molecule.
     *
     * @return Primary key of a molecule.
     */
    public Integer getId() {
        return id;
    }

    /**
     * Sets the ID of a molecule.
     *
     * @param id the ID of molecule
     */
    @SuppressWarnings({"unused", "SameParameterValue"})
    void setId(Integer id) {
        this.id = id;
    }

    /**
     * Returns the UUID of a molecule.
     *
     * @return UUID of a molecule.
     */
    public String getUuid() {
        return uuid;
    }

    /**
     * Sets the UUID of a molecule.
     *
     * @param uuid the UUID of a molecule
     */
    @SuppressWarnings("unused")
    public void setUuid(String uuid) {
        this.uuid = uuid;
    }

    /**
     * Returns the version of a molecule.
     *
     * @return Version number of a molecule.
     */
    @SuppressWarnings("unused")
    Long getVersion() {
        return version;
    }

    /**
     * Sets the version number of a molecule.
     *
     * @param version version number of a molecule
     */
    @SuppressWarnings({"unused", "SameParameterValue"})
    void setVersion(Long version) {
        this.version = version;
    }

    /**
     * Returns the definition string.
     *
     * @return A definition string.
     */
    public String getDefinition() {
        return definition;
    }

    /**
     * Sets the definition string.
     *
     * @param definition a definition string
     */
    public void setDefinition(String definition) {
        this.definition = definition;
    }

    /**
     * Returns the classifier of the next node.
     *
     * @return A molecule classifier.
     */
    public MoleculeClassifier getNextClassifier() {
        return nextClassifier;
    }

    /**
     * Sets the classifier of the next node.
     *
     * @param nextClassifier the next classifier
     */
    public void setNextClassifier(MoleculeClassifier nextClassifier) {
        this.nextClassifier = nextClassifier;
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
     * Returns the short definition string.
     *
     * @return A short definition string.
     */
    public String getShortDefinition() {
        return shortDefinition;
    }

    /**
     * Sets the short definition string.
     *
     * @param shortDefinition a short definition string
     */
    public void setShortDefinition(String shortDefinition) {
        this.shortDefinition = shortDefinition;
    }

    /**
     * Returns the molecule type.
     *
     * @return A molecule type.
     */
    public Type getType() {
        return type;
    }

    /**
     * Sets a molecule type.
     *
     * @param type a molecule type
     */
    public void setType(Type type) {
        this.type = type;
    }

    /**
     * Returns the article a molecule belongs to.
     *
     * @return An article.
     */
    public Article getArticle() {
        return article;
    }

    /**
     * Sets the article a molecule belongs to.
     *
     * @param article an article
     */
    public void setArticle(Article article) {
        this.article = article;
    }

    /**
     * Returns a list of atoms attached to a molecule.
     *
     * @return A list of atoms.
     */
    public List<Atom> getAtoms() {
        return atoms;
    }

    /**
     * Returns the base atom of a molecule.
     *
     * @return An atom.
     */
    public Atom getBaseAtom() {
        return baseAtom;
    }

    /**
     * Sets the base atom of a molecule.
     *
     * @param baseAtom an atom
     */
    public void setBaseAtom(Atom baseAtom) {
        this.baseAtom = baseAtom;
    }

    /**
     * Returns the node a molecule is attached to.
     *
     * @return A node.
     */
    public MoleculeNode getNode() {
        return node;
    }

    /**
     * Sets the node a molecule is attached to.
     *
     * @param node a node
     */
    public void setNode(MoleculeNode node) {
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
        if (!(object instanceof Molecule))
            return false;

        Molecule molecule = (Molecule) object;
        return Objects.equals(uuid, molecule.getUuid());
    }

    /**
     * Returns a hash code value for a molecule.
     *
     * @return A hash code value for a molecule.
     */
    @Override
    public final int hashCode() {
        return uuid.hashCode();
    }

    /**
     * Returns a string representation of a molecule.
     *
     * @return A string value for a molecule.
     */
    @Override
    public String toString() {
        return new StringJoiner(", ", Molecule.class.getSimpleName() + "[", "]")
                .add("id=" + id)
                .add("uuid='" + uuid + "'")
                .add("version=" + version)
                .add("definition='" + definition + "'")
                .add("shortDefinition='" + shortDefinition + "'")
                .add("type=" + type)
                .toString();
    }
}
