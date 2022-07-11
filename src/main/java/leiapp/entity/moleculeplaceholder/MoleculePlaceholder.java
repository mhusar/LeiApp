package leiapp.entity.moleculeplaceholder;

import com.fasterxml.jackson.annotation.JsonIgnore;
import leiapp.data.DatedEntity;
import leiapp.entity.article.ArticlePlaceholder;
import leiapp.entity.moleculeplaceholder.classifier.MoleculeClassifier;
import leiapp.entity.moleculeplaceholder.node.MoleculePlaceholderNode;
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
     * Types of molecules.
     */
    public enum Type {
        NORMAL, DEFAULT
    }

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
     * A language geography code.
     */
    @Column(name = "code", nullable = false)
    private String code;

    /**
     * A dating string.
     */
    @Column(name = "dating", nullable = false)
    private String dating;

    /**
     * A definition string.
     */
    @Column(name = "definition", length = 1000, nullable = false)
    private String definition;

    /**
     * A grammatical category.
     */
    @Column(name = "gramm_cat", nullable = false)
    private String grammCat;

    /**
     * An identifier string used to identify real molecules.
     */
    @Column(name = "identifier", nullable = false)
    private String identifier;

    /**
     * The classifier of a node a molecule placeholder will be attached to.
     */
    @Transient
    private MoleculeClassifier nextClassifier;

    /**
     * A field used to mark molecules as selected.
     */
    @Transient
    private boolean selected;

    /**
     * Type of node.
     */
    @Enumerated(EnumType.STRING)
    @Column(name = "type", nullable = false)
    private Type type;

    /**
     * The article a molecule placeholder belongs to.
     */
    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "article_id", nullable = false)
    private ArticlePlaceholder article;

    /**
     * The node a molecule placeholder is attached to.
     */
    @ManyToOne(fetch = FetchType.EAGER)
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
     * Returns the language geography code.
     *
     * @return A language geography code.
     */
    public String getCode() {
        return code;
    }

    /**
     * Sets the language geography code.
     *
     * @param code a language geography code
     */
    public void setCode(String code) {
        this.code = code;
    }

    /**
     * Returns the dating string.
     *
     * @return A dating string.
     */
    public String getDating() {
        return dating;
    }

    /**
     * Sets the dating string.
     *
     * @param dating a dating string
     */
    public void setDating(String dating) {
        this.dating = dating;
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
     * Returns the grammatical category string.
     *
     * @return A string.
     */
    public String getGrammCat() {
        return grammCat;
    }

    /**
     * Sets the grammatical category string.
     *
     * @param grammCat a grammatical category string
     */
    public void setGrammCat(String grammCat) {
        this.grammCat = grammCat;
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
                .add("code=" + code)
                .add("dating=" + dating)
                .add("definition=" + definition)
                .add("grammCat=" + grammCat)
                .add("identifier='" + identifier + "'")
                .add("type=" + type)
                .toString();
    }
}
