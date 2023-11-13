package leiapp.entity.inventory;

import com.fasterxml.jackson.annotation.JsonIgnore;
import leiapp.data.DatedEntity;
import leiapp.entity.card.Card;
import org.hibernate.annotations.NaturalId;

import javax.persistence.*;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.UUID;

/**
 * Represents an inventory.
 */
@Entity
@Inheritance(strategy = InheritanceType.JOINED)
@Table(name = "inventory")
public abstract class Inventory extends DatedEntity implements Serializable {
    /**
     * ID associated with an inventory.
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    protected Integer id;

    /**
     * A UUID used to distinguish inventories.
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
     * Determines if all cards of an inventory are linked to articles.
     */
    @Column(name = "synced", nullable = false)
    protected Boolean synced;

    /**
     * Cards of an inventory.
     */
    @JsonIgnore
    @OneToMany(cascade = { CascadeType.PERSIST }, fetch = FetchType.LAZY, mappedBy = "inventory")
    private final List<Card> cards = new ArrayList<>();

    /**
     * Creates an inventory.
     */
    public Inventory() {
        uuid = UUID.randomUUID().toString();
    }

    /**
     * Returns the ID associated with an inventory.
     *
     * @return Primary key of an inventory.
     */
    public Integer getId() {
        return id;
    }

    /**
     * Sets the ID of an inventory.
     *
     * @param id ID of an inventory
     */
    @SuppressWarnings({"unused", "SameParameterValue"})
    void setId(Integer id) {
        this.id = id;
    }

    /**
     * Returns the UUID of an inventory.
     *
     * @return UUID of an inventory.
     */
    public String getUuid() {
        return uuid;
    }

    /**
     * Sets the UUID of an inventory.
     *
     * @param uuid the UUID of an inventory
     */
    @SuppressWarnings("unused")
    public void setUuid(String uuid) {
        this.uuid = uuid;
    }

    /**
     * Returns the version of an inventory.
     *
     * @return Version number of an inventory.
     */
    @SuppressWarnings("unused")
    Long getVersion() {
        return version;
    }

    /**
     * Sets the version number of an inventory.
     *
     * @param version version number of an inventory
     */
    @SuppressWarnings({"unused", "SameParameterValue"})
    void setVersion(Long version) {
        this.version = version;
    }

    /**
     * Determines if all cards of an inventory are linked to articles.
     *
     * @return A boolean value.
     */
    public Boolean getSynced() {
        return synced;
    }

    /**
     * Sets that all cards of an inventory are linked to articles.
     *
     * @param synced a boolean value
     */
    public void setSynced(Boolean synced) {
        this.synced = synced;
    }

    /**
     * Returns the list of cards of an inventory.
     *
     * @return A list of cards.
     */
    public List<Card> getCards() {
        return cards;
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
        if (!(object instanceof IiifInventory))
            return false;

        IiifInventory inventory = (IiifInventory) object;
        return Objects.equals(uuid, inventory.getUuid());
    }

    /**
     * Returns a hash code value for an inventory.
     *
     * @return A hash code value for an inventory.
     */
    @Override
    public final int hashCode() {
        return uuid.hashCode();
    }
}
