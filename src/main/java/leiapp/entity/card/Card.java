package leiapp.entity.card;

import com.fasterxml.jackson.annotation.JsonIgnore;
import leiapp.entity.article.Article;
import leiapp.entity.atom.Atom;
import leiapp.entity.inventory.Inventory;
import org.hibernate.annotations.NaturalId;

import javax.persistence.*;
import java.util.List;
import java.util.Objects;
import java.util.UUID;

@Entity
@Inheritance(strategy = InheritanceType.JOINED)
@Table(name = "card")
public abstract class Card {
    /**
     * ID associated with a card.
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    protected Integer id;

    /**
     * A UUID used to distinguish cards.
     */
    @NaturalId
    @Column(name = "uuid", nullable = false, unique = true)
    @JsonIgnore
    protected String uuid;

    /**
     * Version number field used for optimistic locking.
     */
    @Column(name = "version")
    @Version
    protected Long version;

    /**
     * The article a card belongs to.
     */
    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "article_id")
    protected Article article;

    /**
     * The inventory a card is attached to.
     */
    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "inventory_id", nullable = false)
    protected Inventory inventory;

    /**
     * Atoms of a card.
     */
    @OneToMany(fetch = FetchType.LAZY, mappedBy = "card")
    private List<Atom> atoms;

    /**
     * Creates an instance of a card.
     */
    public Card() {
        uuid = UUID.randomUUID().toString();
    }

    /**
     * Returns the ID associated with a card.
     *
     * @return Primary key of a card.
     */
    public Integer getId() {
        return id;
    }

    /**
     * Sets the ID of a card.
     *
     * @param id ID of a card
     */
    @SuppressWarnings({"unused", "SameParameterValue"})
    void setId(Integer id) {
        this.id = id;
    }

    /**
     * Returns the UUID of a card.
     *
     * @return UUID of a card.
     */
    public String getUuid() {
        return uuid;
    }

    /**
     * Sets the UUID of a card.
     *
     * @param uuid the UUID of a card
     */
    @SuppressWarnings("unused")
    public void setUuid(String uuid) {
        this.uuid = uuid;
    }

    /**
     * Returns the version of a card.
     *
     * @return Version number of a card.
     */
    @SuppressWarnings("unused")
    Long getVersion() {
        return version;
    }

    /**
     * Sets the version number of a card.
     *
     * @param version version number of a card
     */
    @SuppressWarnings({"unused", "SameParameterValue"})
    void setVersion(Long version) {
        this.version = version;
    }

    /**
     * Returns the article a card belongs to.
     *
     * @return An article.
     */
    public Article getArticle() {
        return article;
    }

    /**
     * Sets the article a card belongs to.
     *
     * @param article an article
     */
    public void setArticle(Article article) {
        this.article = article;
    }

    /**
     * Returns the inventory a card is attached to.
     *
     * @return An inventory.
     */
    public Inventory getInventory() {
        return inventory;
    }

    /**
     * Sets the inventory a card is attached to.
     *
     * @param inventory an inventory
     */
    public void setInventory(Inventory inventory) {
        this.inventory = inventory;
    }

    /**
     * Returns the atoms of a card.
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
        if (!(object instanceof IiifCard))
            return false;

        IiifCard card = (IiifCard) object;
        return Objects.equals(uuid, card.getUuid());
    }

    /**
     * Returns a hash code value for a card.
     *
     * @return A hash code value for a card.
     */
    @Override
    public final int hashCode() {
        return uuid.hashCode();
    }
}
