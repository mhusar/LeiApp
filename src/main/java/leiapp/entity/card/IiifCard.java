package leiapp.entity.card;

import com.fasterxml.jackson.annotation.JsonIgnore;
import org.hibernate.annotations.OptimisticLockType;
import org.hibernate.annotations.OptimisticLocking;

import javax.persistence.*;
import java.io.Serializable;
import java.util.*;

/**
 * A card with information belonging to an inventory.
 */
@Entity
@OptimisticLocking(type = OptimisticLockType.VERSION)
@Table(name = "iiif_card")
public class IiifCard extends Card implements Serializable {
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
     * Head of the IIIF card.
     */
    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "head_id")
    private IiifCard head;

    /**
     * Successors of a IIIF card. Collection and path have to be identical.
     */
    @JsonIgnore
    @OneToMany(fetch = FetchType.LAZY, mappedBy = "head")
    @OrderBy("number")
    private final List<IiifCard> successors = new ArrayList<>();

    /**
     * Creates an instance of a card.
     */
    public IiifCard() {
        super();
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
     * Returns the head of a IIIF card.
     *
     * @return A IIIF card.
     */
    public IiifCard getHead() {
        return head;
    }

    /**
     * Sets the head of a IIIF card.
     *
     * @param head a IIIF card.
     */
    public void setHead(IiifCard head) {
        this.head = head;
    }

    /**
     * Returns the successors of a IIIF card.
     *
     * @return A list of IIIF cards.
     */
    public List<IiifCard> getSuccessors() {
        return successors;
    }

    /**
     * Returns a string representation of a card object.
     *
     * @return A string value for a card.
     */
    @Override
    public String toString() {
        return new StringJoiner(", ", IiifCard.class.getSimpleName() + "[", "]")
                .add("id=" + id)
                .add("uuid='" + uuid + "'")
                .add("version=" + version)
                .add("collection='" + collection + "'")
                .add("number=" + number)
                .add("path='" + path + "'")
                .add("article=" + article)
                .add("inventory=" + inventory)
                .toString();
    }
}
