package leiapp.entity.sense;

import com.fasterxml.jackson.annotation.JsonIgnore;
import leiapp.data.DatedEntity;
import leiapp.entity.article.Article;
import leiapp.entity.atom.Atom;
import org.hibernate.annotations.NaturalId;
import org.hibernate.annotations.OptimisticLockType;
import org.hibernate.annotations.OptimisticLocking;

import javax.persistence.*;
import java.io.Serializable;
import java.util.*;

/**
 * A class for senses.
 */
@Entity
@OptimisticLocking(type = OptimisticLockType.VERSION)
@Table(name = "sense")
public class Sense extends DatedEntity implements Cloneable, Serializable {
    /**
     * Types of senses.
     */
    public enum Type {
        NORMAL, DEFAULT
    }

    /**
     * ID associated with a sense.
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    /**
     * A UUID used to distinguish senses.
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
     * A field used to mark senses as selected.
     */
    @Transient
    private boolean selected;

    /**
     * A short definition string.
     */
    @Column(name = "short_definition", length = 1000, nullable = false)
    private String shortDefinition;

    /**
     * Type of sense.
     */
    @Enumerated(EnumType.STRING)
    @Column(name = "type", nullable = false)
    private Type type;

    /**
     * The article a sense belongs to.
     */
    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "article_id", nullable = false)
    private Article article;

    /**
     * Atoms attached to a sense.
     */
    @JsonIgnore
    @OneToMany(fetch = FetchType.LAZY, mappedBy = "sense")
    private final List<Atom> atoms = new ArrayList<>();

    /**
     * Creates an instance of a sense.
     */
    public Sense() {
        uuid = UUID.randomUUID().toString();
    }

    /**
     * Clones a sense.
     *
     * @return A clone of a sense.
     */
    @Override
    public Sense clone() {
        try {
            Sense clone = (Sense) super.clone();

            clone.setId(null);
            clone.setUuid(UUID.randomUUID().toString());
            clone.setVersion(null);

            return clone;
        } catch (CloneNotSupportedException e) {
            throw new AssertionError();
        }
    }

    /**
     * Returns the ID associated with a sense.
     *
     * @return Primary key of a sense.
     */
    public Integer getId() {
        return id;
    }

    /**
     * Sets the ID of a sense.
     *
     * @param id ID of a sense
     */
    @SuppressWarnings({"unused", "SameParameterValue"})
    void setId(Integer id) {
        this.id = id;
    }

    /**
     * Returns the UUID of a sense.
     *
     * @return UUID of a sense.
     */
    public String getUuid() {
        return uuid;
    }

    /**
     * Sets the UUID of a sense.
     *
     * @param uuid the UUID of a sense
     */
    @SuppressWarnings("unused")
    public void setUuid(String uuid) {
        this.uuid = uuid;
    }

    /**
     * Returns the version of a sense.
     *
     * @return Version number of a sense.
     */
    @SuppressWarnings("unused")
    Long getVersion() {
        return version;
    }

    /**
     * Sets the version number of a sense.
     *
     * @param version version number of a sense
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
     * Returns the sense type.
     *
     * @return A sense type.
     */
    public Type getType() {
        return type;
    }

    /**
     * Sets a sense type.
     *
     * @param type a sense type
     */
    public void setType(Type type) {
        this.type = type;
    }


    /**
     * Returns the article a sense belongs to.
     *
     * @return An article.
     */
    public Article getArticle() {
        return article;
    }

    /**
     * Sets the article a sense belongs to.
     *
     * @param article an article
     */
    public void setArticle(Article article) {
        this.article = article;
    }

    /**
     * Returns a list of atoms attached to a sense.
     *
     * @return A list of atoms.
     */
    public List<Atom> getAtoms() {
        return atoms;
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
        if (!(object instanceof Sense))
            return false;

        Sense atomDefinition = (Sense) object;
        return Objects.equals(uuid, atomDefinition.getUuid());
    }

    /**
     * Returns a hash code value for a sense.
     *
     * @return A hash code value for a sense.
     */
    @Override
    public final int hashCode() {
        return uuid.hashCode();
    }

    /**
     * Returns a string representation of a sense object.
     *
     * @return A string value for a sense.
     */
    @Override
    public String toString() {
        return new StringJoiner(", ", Sense.class.getSimpleName() + "[", "]")
                .add("id=" + id)
                .add("uuid='" + uuid + "'")
                .add("version=" + version)
                .add("definition='" + definition + "'")
                .add("selected=" + selected)
                .add("shortDefinition='" + shortDefinition + "'")
                .add("type=" + type)
                .add("article=" + article)
                .add("atoms=" + atoms)
                .toString();
    }
}
