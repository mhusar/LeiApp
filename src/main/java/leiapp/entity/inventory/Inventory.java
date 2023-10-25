package leiapp.entity.inventory;

import com.fasterxml.jackson.annotation.JsonIgnore;
import leiapp.data.DatedEntity;
import leiapp.entity.article.Article;
import leiapp.entity.geography.LangGeo;
import leiapp.entity.grammcat.GrammCat;
import leiapp.entity.sector.Sector;
import org.hibernate.annotations.NaturalId;
import org.hibernate.annotations.OptimisticLockType;
import org.hibernate.annotations.OptimisticLocking;

import javax.persistence.*;
import java.io.Serializable;
import java.util.*;

/**
 * Represents an inventory.
 */
@Entity
@OptimisticLocking(type = OptimisticLockType.VERSION)
@Table(name = "inventory")
public class Inventory extends DatedEntity implements Serializable {
    /**
     * ID associated with an inventory.
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    /**
     * A UUID used to distinguish inventories.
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
     * Collection or letter and inventory comes from.
     */
    @Column(name = "collection", nullable = false)
    private String collection;

    /**
     * Definition of an inventory.
     */
    @Column(name = "definition", length = 1000)
    private String definition;

    /**
     * Name of an inventory.
     */
    @Column(name = "name", nullable = false)
    private String name;

    /**
     * Determines if an inventory is reconstructed.
     */
    @Column(name = "reconstructed", nullable = false)
    private Boolean reconstructed;

    /**
     * A field used to mark authors as selected.
     */
    @Transient
    private boolean selected;

    /**
     * The article an inventory belongs to.
     */
    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "article_id")
    private Article article;

    /**
     * Grammatical category of an inventory.
     */
    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "gramm_cat_id")
    private GrammCat grammCat;

    /**
     * Language geography entity of an inventory.
     */
    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "lang_geo_id")
    private LangGeo langGeo;

    /**
     * Sector of an inventory.
     */
    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "sector_id", nullable = false)
    private Sector sector;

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
     * Returns the collection or letter and inventory comes from.
     *
     * @return An inventory collection.
     */
    public String getCollection() {
        return collection;
    }

    /**
     * Sets the collection or letter and inventory comes from.
     *
     * @param collection an inventory collection
     */
    public void setCollection(String collection) {
        this.collection = collection;
    }

    /**
     * Returns the definition of an inventory.
     *
     * @return A definition string.
     */
    public String getDefinition() {
        return definition;
    }

    /**
     * Sets the definition of an inventory.
     *
     * @param definition a definition string
     */
    public void setDefinition(String definition) {
        this.definition = definition;
    }

    /**
     * Returns the name of an inventory.
     *
     * @return An inventory name.
     */
    public String getName() {
        return name;
    }

    /**
     * Sets the name of an inventory.
     *
     * @param name an inventory name
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * Returns the reconstructed status of an inventory.
     *
     * @return A boolean value.
     */
    public Boolean getReconstructed() {
        return reconstructed;
    }

    /**
     * Sets the reconstructed status of an inventory.
     *
     * @param reconstructed a boolean value
     */
    public void setReconstructed(Boolean reconstructed) {
        this.reconstructed = reconstructed;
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
     * Returns the article an inventory belongs to.
     *
     * @return An article.
     */
    public Article getArticle() {
        return article;
    }

    /**
     * Sets the article an inventory belongs to.
     *
     * @param article an article
     */
    public void setArticle(Article article) {
        this.article = article;
    }

    /**
     * Returns the grammatical category of an inventory.
     *
     * @return Grammatical category of an inventory.
     */
    public GrammCat getGrammCat() {
        return grammCat;
    }

    /**
     * Sets the grammatical category of an inventory.
     *
     * @param grammCat grammatical category of an inventory
     */
    public void setGrammCat(GrammCat grammCat) {
        this.grammCat = grammCat;
    }

    /**
     * Returns the language geography entity of an inventory.
     *
     * @return A language geography entity.
     */
    public LangGeo getLangGeo() {
        return langGeo;
    }

    /**
     * Sets the language geography entity of an inventory.
     *
     * @param langGeo a language geography entity
     */
    public void setLangGeo(LangGeo langGeo) {
        this.langGeo = langGeo;
    }

    /**
     * Returns the sector of an inventory.
     *
     * @return An inventory sector.
     */
    public Sector getSector() {
        return sector;
    }

    /**
     * Sets the sector of an inventory.
     *
     * @param sector an inventory sector
     */
    public void setSector(Sector sector) {
        this.sector = sector;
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
        if (!(object instanceof Inventory))
            return false;

        Inventory inventory = (Inventory) object;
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

    /**
     * Returns a string representation of an inventory object.
     *
     * @return A string value for an inventory.
     */
    @Override
    public String toString() {
        return new StringJoiner(", ", Inventory.class.getSimpleName() + "[", "]")
                .add("id=" + id)
                .add("uuid='" + uuid + "'")
                .add("version=" + version)
                .add("collection='" + collection + "'")
                .add("definition='" + definition + "'")
                .add("name='" + name + "'")
                .add("reconstructed=" + reconstructed)
                .add("article=" + article)
                .add("grammCat=" + grammCat)
                .add("langGeo=" + langGeo)
                .add("sector=" + sector)
                .toString();
    }
}
