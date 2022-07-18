package leiapp.entity.card;

import com.fasterxml.jackson.annotation.JsonIgnore;
import leiapp.data.DatedEntity;
import leiapp.entity.etymon.Etymon;
import org.hibernate.annotations.NaturalId;
import org.hibernate.annotations.OptimisticLockType;
import org.hibernate.annotations.OptimisticLocking;

import javax.persistence.*;
import java.io.Serializable;
import java.util.Objects;
import java.util.StringJoiner;
import java.util.UUID;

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
     * Context of word form.
     */
    @Column(name = "context", length = 1000)
    private String context;

    /**
     * Source folder of card.
     */
    @Column(name = "folder")
    private String folder;

    /**
     * Index of card in its folder.
     */
    @Column(name = "folder_index")
    private Integer folderIndex;

    /**
     * Source of the information on the card.
     */
    @Column(name = "source")
    private String source;

    /**
     * Etymon a card is assigned to.
     */
    @ManyToOne
    @JoinColumn(name = "etymon_id", nullable = false)
    private Etymon etymon;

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
     * Returns the context of the word form.
     *
     * @return A context string.
     */
    public String getContext() {
        return context;
    }

    /**
     * Sets the context of the word form.
     *
     * @param context a context string
     */
    public void setContext(String context) {
        this.context = context;
    }

    /**
     * Returns the source folder of the card.
     *
     * @return A folder path.
     */
    public String getFolder() {
        return folder;
    }

    /**
     * Sets the source folder of the card.
     *
     * @param folder a folder path
     */
    public void setFolder(String folder) {
        this.folder = folder;
    }

    /**
     * Returns the index of the card in its folder.
     *
     * @return A number.
     */
    public Integer getFolderIndex() {
        return folderIndex;
    }

    /**
     * Sets the index of the card in its folder.
     *
     * @param folderIndex a number
     */
    public void setFolderIndex(Integer folderIndex) {
        this.folderIndex = folderIndex;
    }

    /**
     * Returns source of the information on the card.
     *
     * @return A source string.
     */
    public String getSource() {
        return source;
    }

    /**
     * Sets source of the information on the card.
     *
     * @param source a source string
     */
    public void setSource(String source) {
        this.source = source;
    }

    /**
     * Returns the etymon of a card.
     *
     * @return An etymon object.
     */
    public Etymon getEtymon() {
        return etymon;
    }

    /**
     * Sets the etymon of a card.
     *
     * @param etymon an etymon object
     */
    public void setEtymon(Etymon etymon) {
        this.etymon = etymon;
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
                .add("context='" + context + "'")
                .add("folder='" + folder + "'")
                .add("folderIndex=" + folderIndex)
                .add("source='" + source + "'")
                .add("etymon='" + etymon + "'")
                .toString();
    }
}
