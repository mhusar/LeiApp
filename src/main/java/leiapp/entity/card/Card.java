package leiapp.entity.card;

import com.fasterxml.jackson.annotation.JsonIgnore;
import leiapp.data.DatedEntity;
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
     * Definition of word form.
     */
    @Column(name = "definition", length = 1000, nullable = false)
    private String definition;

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
     * Word form in source.
     */
    @Column(name = "form", nullable = false)
    private String form;

    /**
     * Grammatical category of word form.
     */
    @Column(name = "gramm_cat", nullable = false)
    private String grammCat;

    /**
     * Siglum of source text.
     */
    @Column(name = "siglum", nullable = false)
    private String siglum;

    /**
     * Text passage (e.g. page or column) in source text.
     */
    @Column(name = "textPassage")
    private String textPassage;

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
     * Returns the word form in the source.
     *
     * @return A word form string.
     */
    public String getForm() {
        return form;
    }

    /**
     * Sets the word form in the source.
     *
     * @param form a word form string
     */
    public void setForm(String form) {
        this.form = form;
    }

    /**
     * Returns the grammatical category of the word form.
     *
     * @return A grammatical category string.
     */
    public String getGrammCat() {
        return grammCat;
    }

    /**
     * Sets the grammatical category of the word form.
     *
     * @param grammCat a grammatical category string
     */
    public void setGrammCat(String grammCat) {
        this.grammCat = grammCat;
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
     * Returns the siglum of the source text.
     *
     * @return A siglum string.
     */
    public String getSiglum() {
        return siglum;
    }

    /**
     * Sets the siglum of the source text.
     *
     * @param siglum a siglum string
     */
    public void setSiglum(String siglum) {
        this.siglum = siglum;
    }

    /**
     * Returns the text passage in the source text.
     *
     * @return A text passage.
     */
    public String getTextPassage() {
        return textPassage;
    }

    /**
     * Sets the text passage in the source text.
     *
     * @param textPassage a text passage
     */
    public void setTextPassage(String textPassage) {
        this.textPassage = textPassage;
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
                .add("definition='" + definition + "'")
                .add("folder='" + folder + "'")
                .add("folderIndex=" + folderIndex)
                .add("form='" + form + "'")
                .add("grammCat='" + grammCat + "'")
                .add("siglum='" + siglum + "'")
                .add("textPassage='" + textPassage + "'")
                .toString();
    }
}
