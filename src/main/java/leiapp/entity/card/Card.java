package leiapp.entity.card;

import com.fasterxml.jackson.annotation.JsonIgnore;
import leiapp.data.DatedEntity;
import leiapp.entity.etymon.Etymon;
import org.hibernate.annotations.NaturalId;
import org.hibernate.annotations.OptimisticLockType;
import org.hibernate.annotations.OptimisticLocking;

import javax.persistence.*;
import java.io.Serializable;
import java.util.*;

/**
 * A card with information belonging to an etymon.
 */
@Entity
@OptimisticLocking(type = OptimisticLockType.VERSION)
@Table(name = "card")
public class Card extends DatedEntity implements Serializable {
    /**
     * ID associated with a card.
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    /**
     * A UUID used to distinguish cards.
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
     * A collection of a IIIF service.
     */
    private String collection;

    /**
     * Image or item number in IIIF manifest.
     */
    private Integer number;

    /**
     * Item path inside a IIIF collection.
     */
    private String path;

    /**
     * Etymon objects a card belongs to.
     */
    @ManyToMany(mappedBy = "cards", fetch = FetchType.LAZY)
    @OrderBy("name")
    private final List<Etymon> etymons = new ArrayList<>();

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
     * Returns a collection of a IIIF service.
     *
     * @return A collection.
     */
    public String getCollection() {
        return collection;
    }

    /**
     * Sets a collection of a IIIF service.
     *
     * @param collection a collection.
     */
    public void setCollection(String collection) {
        this.collection = collection;
    }

    /**
     * Returns the image or item number in IIIF manifest.
     *
     * @return Number of image.
     */
    public Integer getNumber() {
        return number;
    }

    /**
     * Sets the image or item number in IIIF manifest.
     *
     * @param number number of image.
     */
    public void setNumber(Integer number) {
        this.number = number;
    }

    /**
     * Returns the item path inside a IIIF collection.
     *
     * @return An item path.
     */
    public String getPath() {
        return path;
    }

    /**
     * Sets the item path inside a IIIF collection.
     *
     * @param path item path
     */
    public void setPath(String path) {
        this.path = path;
    }

    /**
     * Returns the etymons a card belongs to.
     *
     * @return A list of etymon objects.
     */
    public List<Etymon> getEtymons() {
        return etymons;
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
        if (!(object instanceof Card))
            return false;

        Card card = (Card) object;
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

    /**
     * Returns a string representation of a card object.
     *
     * @return A string value for a card.
     */
    @Override
    public String toString() {
        return new StringJoiner(", ", Card.class.getSimpleName() + "[", "]")
                .add("id=" + id)
                .add("uuid='" + uuid + "'")
                .add("version=" + version)
                .add("collection='" + collection + "'")
                .add("number=" + number)
                .add("path='" + path + "'")
                .toString();
    }
}
