package leiapp.entity.article;

import com.fasterxml.jackson.annotation.JsonIgnore;
import leiapp.data.DatedEntity;
import leiapp.entity.author.Author;
import leiapp.entity.inventory.Inventory;
import leiapp.entity.molecule.Molecule;
import leiapp.entity.molecule.node.MoleculeNode;
import org.hibernate.annotations.*;

import javax.persistence.*;
import javax.persistence.CascadeType;
import javax.persistence.Entity;
import javax.persistence.Table;
import java.io.Serializable;
import java.util.*;

/**
 * Represents an article.
 */
@Entity
@OptimisticLocking(type = OptimisticLockType.VERSION)
@Table(name = "article")
public class Article extends DatedEntity implements Serializable {
    /**
     * ID associated with an article.
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    /**
     * A UUID used to distinguish molecules.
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
     * An identifier string used to identify an article.
     */
    @Column(name = "identifier", nullable = false)
    private String identifier;

    /**
     * Authors of an article.
     */
    @OneToMany(cascade = { CascadeType.MERGE, CascadeType.PERSIST }, fetch = FetchType.LAZY)
    @JoinTable(name = "article__author",
            joinColumns = {@JoinColumn(name = "article_id")},
            inverseJoinColumns = {@JoinColumn(name = "author_id")})
    @OrderColumn(name = "index")
    private List<Author> authors = new ArrayList<>();

    /**
     * Inventories of an article.
     */
    @OneToMany(cascade = { CascadeType.MERGE, CascadeType.PERSIST }, fetch = FetchType.LAZY, mappedBy = "article")
    private final List<Inventory> inventories = new ArrayList<>();

    /**
     * Molecules attached to an article.
     */
    @JsonIgnore
    @OneToMany(cascade = CascadeType.ALL, fetch = FetchType.LAZY, mappedBy = "article")
    private final List<Molecule> molecules = new ArrayList<>();

    /**
     * Molecule nodes attached to an article.
     */
    @JsonIgnore
    @OneToMany(cascade = CascadeType.ALL, fetch = FetchType.LAZY, mappedBy = "article")
    private final List<MoleculeNode> nodes = new ArrayList<>();

    /**
     * Creates an article.
     */
    public Article() {
        uuid = UUID.randomUUID().toString();
    }

    /**
     * Returns the ID associated with an article.
     *
     * @return Primary key of an article.
     */
    public Integer getId() {
        return id;
    }

    /**
     * Sets the ID of an article.
     *
     * @param id the ID of molecule
     */
    @SuppressWarnings({"unused", "SameParameterValue"})
    void setId(Integer id) {
        this.id = id;
    }

    /**
     * Returns the UUID of an article.
     *
     * @return UUID of an article.
     */
    public String getUuid() {
        return uuid;
    }

    /**
     * Sets the UUID of an article.
     *
     * @param uuid the UUID of an article
     */
    @SuppressWarnings("unused")
    public void setUuid(String uuid) {
        this.uuid = uuid;
    }

    /**
     * Returns the version of an article.
     *
     * @return Version number of a molecule.
     */
    @SuppressWarnings("unused")
    Long getVersion() {
        return version;
    }

    /**
     * Sets the version number of an article.
     *
     * @param version version number of an article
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
     * Returns the authors of an article.
     *
     * @return A list of authors.
     */
    public List<Author> getAuthors() {
        return authors;
    }

    /**
     * Sets the list of authors of an article.
     *
     * @param authors a list of authors
     */
    public void setAuthors(List<Author> authors) {
        this.authors = authors;
    }

    /**
     * Returns the inventories of an article.
     *
     * @return A list of inventories.
     */
    public List<Inventory> getInventories() {
        return inventories;
    }

    /**
     * Returns the molecules of an article.
     *
     * @return A list of molecules.
     */
    public List<Molecule> getMolecules() {
        return molecules;
    }

    /**
     * Returns the molecule nodes of an article.
     *
     * @return A list of nodes.
     */
    public List<MoleculeNode> getNodes() {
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
        if (!(object instanceof Article))
            return false;

        Article article = (Article) object;
        return Objects.equals(uuid, article.getUuid());
    }

    /**
     * Returns a hash code value for an article.
     *
     * @return A hash code value for an article.
     */
    @Override
    public final int hashCode() {
        return uuid.hashCode();
    }

    /**
     * Returns a string representation of an article.
     *
     * @return A string value for an article.
     */
    @Override
    public String toString() {
        return new StringJoiner(", ", Article.class.getSimpleName() + "[", "]")
                .add("id=" + id)
                .add("uuid='" + uuid + "'")
                .add("version=" + version)
                .add("identifier='" + identifier + "'")
                .toString();
    }
}
