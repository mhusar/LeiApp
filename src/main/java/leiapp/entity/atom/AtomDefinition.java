package leiapp.entity.atom;

import com.fasterxml.jackson.annotation.JsonIgnore;
import leiapp.data.DatedEntity;
import leiapp.entity.article.Article;
import org.hibernate.annotations.NaturalId;
import org.hibernate.annotations.OptimisticLockType;
import org.hibernate.annotations.OptimisticLocking;

import javax.persistence.*;
import java.io.Serializable;
import java.util.Objects;
import java.util.StringJoiner;
import java.util.UUID;

/**
 * A class for atom definitions.
 */
@Entity
@OptimisticLocking(type = OptimisticLockType.VERSION)
@Table(name = "atom_definition")
public class AtomDefinition extends DatedEntity implements Cloneable, Serializable {
    /**
     * ID associated with an atom definition.
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    /**
     * A UUID used to distinguish atom definitions.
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
     * Definition of word form.
     */
    @Column(name = "definition", length = 1000, nullable = false)
    private String definition;

    /**
     * The article an atom definition belongs to.
     */
    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "article_id", nullable = false)
    private Article article;

    /**
     * Creates an instance of an atom definition.
     */
    public AtomDefinition() {
        uuid = UUID.randomUUID().toString();
    }

    /**
     * Clones an atom definition.
     *
     * @return A clone of an atom definition.
     */
    @Override
    public AtomDefinition clone() {
        try {
            AtomDefinition clone = (AtomDefinition) super.clone();

            clone.setId(null);
            clone.setUuid(UUID.randomUUID().toString());
            clone.setVersion(null);

            return clone;
        } catch (CloneNotSupportedException e) {
            throw new AssertionError();
        }
    }

    /**
     * Returns the ID associated with an atom definition.
     *
     * @return Primary key of an atom definition.
     */
    public Integer getId() {
        return id;
    }

    /**
     * Sets the ID of an atom definition.
     *
     * @param id ID of an atom definition
     */
    @SuppressWarnings({"unused", "SameParameterValue"})
    void setId(Integer id) {
        this.id = id;
    }

    /**
     * Returns the UUID of an atom definition.
     *
     * @return UUID of an atom definition.
     */
    public String getUuid() {
        return uuid;
    }

    /**
     * Sets the UUID of an atom definition.
     *
     * @param uuid the UUID of an atom definition
     */
    @SuppressWarnings("unused")
    public void setUuid(String uuid) {
        this.uuid = uuid;
    }

    /**
     * Returns the version of an atom definition.
     *
     * @return Version number of an atom definition.
     */
    @SuppressWarnings("unused")
    Long getVersion() {
        return version;
    }

    /**
     * Sets the version number of an atom definition.
     *
     * @param version version number of an atom definition
     */
    @SuppressWarnings({"unused", "SameParameterValue"})
    void setVersion(Long version) {
        this.version = version;
    }

    /**
     * Returns the definition of the word form.
     *
     * @return A definition string.
     */
    public String getDefinition() {
        return definition;
    }

    /**
     * Sets the definition of the word form.
     *
     * @param definition a definition string
     */
    public void setDefinition(String definition) {
        this.definition = definition;
    }

    /**
     * Returns the article an atom definition belongs to.
     *
     * @return An article.
     */
    public Article getArticle() {
        return article;
    }

    /**
     * Sets the article an atom definition belongs to.
     *
     * @param article an article
     */
    public void setArticle(Article article) {
        this.article = article;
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
        if (!(object instanceof AtomDefinition))
            return false;

        AtomDefinition atomDefinition = (AtomDefinition) object;
        return Objects.equals(uuid, atomDefinition.getUuid());
    }

    /**
     * Returns a hash code value for an atom definition.
     *
     * @return A hash code value for an atom definition.
     */
    @Override
    public final int hashCode() {
        return uuid.hashCode();
    }

    /**
     * Returns a string representation of at atom definition object.
     *
     * @return A string value for an atom definition.
     */
    @Override
    public String toString() {
        return new StringJoiner(", ", AtomDefinition.class.getSimpleName() + "[", "]")
                .add("id=" + id)
                .add("uuid='" + uuid + "'")
                .add("version=" + version)
                .add("definition='" + definition + "'")
                .add("article=" + article)
                .toString();
    }
}
