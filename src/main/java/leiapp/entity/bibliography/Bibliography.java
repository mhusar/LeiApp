package leiapp.entity.bibliography;

import com.fasterxml.jackson.annotation.JsonIgnore;
import leiapp.data.DatedEntity;
import leiapp.entity.bibliography.supplement.Supplement;
import org.hibernate.annotations.NaturalId;
import org.hibernate.annotations.OptimisticLockType;
import org.hibernate.annotations.OptimisticLocking;

import javax.persistence.*;
import java.io.Serializable;
import java.util.*;

/**
 * Represents a bibliography entity.
 */
@Entity
@OptimisticLocking(type = OptimisticLockType.VERSION)
@Table(name = "bibliography", uniqueConstraints = {
        @UniqueConstraint(columnNames = {"description", "siglum", "origin"})
})
public class Bibliography extends DatedEntity implements Cloneable, Serializable {
    /**
     * ID associated with a bibliography entity.
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    /**
     * A UUID used to distinguish entities.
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
     * Categories of cards.
     */
    @Enumerated(EnumType.STRING)
    @Column(name = "category")
    private CardCategory.Category category;

    /**
     * Description of a bibliography entity. May be null.
     *
     * TODO: Use description of supplement if description is null.
     */
    @Column(name = "description", length = 3000)
    private String description;

    /**
     * Origin of bibliography entity.
     */
    @Enumerated(EnumType.STRING)
    @Column(name = "origin", nullable = false)
    private BibliographyOrigin.Origin origin;

    /**
     * A LEI siglum.
     */
    @Column(name = "siglum", nullable = false)
    private String siglum;

    /**
     * Bibliography data of a bibliography entity.
     */
    @OneToMany(cascade = { CascadeType.MERGE, CascadeType.PERSIST }, fetch = FetchType.LAZY, mappedBy = "bibliography",
            orphanRemoval = true)
    @OrderBy("sourceSiglum, id")
    private final List<BibliographyDatum> bibliographyData = new ArrayList<>();

    /**
     * The supplement a bibliography entity is attached to.
     */
    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "supplement_id", nullable = false)
    private Supplement supplement;

    /**
     * Creates an instance of a bibliography entity.
     */
    public Bibliography() {
        uuid = UUID.randomUUID().toString();
    }

    /**
     * Returns the ID associated with a bibliography entity.
     *
     * @return Primary key of a bibliography entity.
     */
    public Integer getId() {
        return id;
    }

    /**
     * Sets the ID of a bibliography entity.
     *
     * @param id ID of a bibliography entity
     */
    @SuppressWarnings({"unused", "SameParameterValue"})
    void setId(Integer id) {
        this.id = id;
    }

    /**
     * Returns the UUID of a bibliography entity.
     *
     * @return UUID of a bibliography entity.
     */
    public String getUuid() {
        return uuid;
    }

    /**
     * Sets the UUID of a bibliography entity.
     *
     * @param uuid the UUID of a bibliography entity
     */
    @SuppressWarnings("unused")
    public void setUuid(String uuid) {
        this.uuid = uuid;
    }

    /**
     * Returns the version of a bibliography entity.
     *
     * @return Version number of a bibliography entity.
     */
    @SuppressWarnings("unused")
    Long getVersion() {
        return version;
    }

    /**
     * Sets the version number of a bibliography entity.
     *
     * @param version version number of a bibliography entity
     */
    @SuppressWarnings({"unused", "SameParameterValue"})
    void setVersion(Long version) {
        this.version = version;
    }

    /**
     * Returns the card category.
     *
     * @return A category of cards or none.
     */
    public CardCategory.Category getCategory() {
        return category;
    }

    /**
     * Sets the category of cards.
     *
     * @param category a card category
     */
    public void setCategory(CardCategory.Category category) {
        this.category = category;
    }

    /**
     * Returns the description of a bibliography entity.
     *
     * @return A description string.
     */
    public String getDescription() {
        return description;
    }

    /**
     * Sets the description of a bibliography entity.
     *
     * @param description a description string
     */
    public void setDescription(String description) {
        this.description = description;
    }

    /**
     * Returns the bibliography entity origin.
     *
     * @return A bibliography entity origin.
     */
    public BibliographyOrigin.Origin getOrigin() {
        return origin;
    }

    /**
     * Sets a bibliography entity origin.
     *
     * @param origin a bibliography entity origin
     */
    public void setOrigin(BibliographyOrigin.Origin origin) {
        this.origin = origin;
    }

    /**
     * Returns the LEI siglum.
     *
     * @return An siglum string.
     */
    public String getSiglum() {
        return siglum;
    }

    /**
     * Sets the LEI siglum.
     *
     * @param siglum a siglum string
     */
    public void setSiglum(String siglum) {
        this.siglum = siglum;
    }

    /**
     * Returns bibliography data of a bibliography entity.
     *
     * @return A list of bibliography datum entities.
     */
    public List<BibliographyDatum> getBibliographyData() {
        return bibliographyData;
    }

    /**
     * Returns the supplement a bibliography entity is attached to.
     *
     * @return A supplement.
     */
    public Supplement getSupplement() {
        return supplement;
    }

    /**
     * Sets the supplement a bibliography entity is attached to.
     *
     * @param supplement a supplement
     */
    public void setSupplement(Supplement supplement) {
        this.supplement = supplement;
    }

    /**
     * Clones the bibliography entity.
     *
     * @return A clone of the object.
     * @throws CloneNotSupportedException If cloning is not supported.
     */
    @Override
    protected Object clone() throws CloneNotSupportedException {
        Bibliography bibliographyClone = (Bibliography) super.clone();
        bibliographyClone.id = null;
        bibliographyClone.uuid = UUID.randomUUID().toString();
        bibliographyClone.version = null;

        List<BibliographyDatum> data = bibliographyClone.bibliographyData;

        for (int i = 0; i < data.size(); i++) {
            BibliographyDatum bibliographyDatumClone = (BibliographyDatum) data.get(i).clone();

            data.set(i, bibliographyDatumClone);
        }

        return bibliographyClone;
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
        if (!(object instanceof Bibliography))
            return false;

        Bibliography bibliography = (Bibliography) object;
        return Objects.equals(uuid, bibliography.getUuid());
    }

    /**
     * Returns a hash code value for a bibliography entity.
     *
     * @return A hash code value for a bibliography entity.
     */
    @Override
    public final int hashCode() {
        return uuid.hashCode();
    }

    /**
     * Returns a string representation of a bibliography entity.
     *
     * @return A string value for a bibliography entity.
     */
    @Override
    public String toString() {
        return new StringJoiner(", ", Bibliography.class.getSimpleName() + "[", "]")
                .add("id=" + id)
                .add("uuid='" + uuid + "'")
                .add("version=" + version)
                .add("category=" + category)
                .add("description='" + description + "'")
                .add("origin=" + origin)
                .add("siglum='" + siglum + "'")
                .toString();
    }
}
