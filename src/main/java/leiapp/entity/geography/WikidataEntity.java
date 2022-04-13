package leiapp.entity.geography;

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

/**
 * Represents a Wikidata entity.
 */
@Entity
@OptimisticLocking(type = OptimisticLockType.VERSION)
@Table(name = "wikidata_entity")
public class WikidataEntity extends DatedEntity implements Serializable {
    /**
     * ID associated with an entity.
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
     * ID of the parent language geography entity.
     */
    @ManyToOne
    @JoinColumn(name="language_geography_id", nullable=false)
    private LanguageGeography languageGeography;

    /**
     * Wikidata class.
     */
    @Enumerated(EnumType.STRING)
    @Column(name = "wikidata_class", nullable = false)
    private WikidataClass.Class wikidataClass;

    /**
     * Wikidata identifier.
     */
    @Column(name="wikidata_id", nullable = false)
    private String wikidataId;

    /**
     * Wikidata label.
     */
    @Column(name="wikidata_label", nullable = false)
    private String wikidataLabel;

    /**
     * Creates an instance of a Wikidata entity.
     */
    public WikidataEntity() {
        uuid = UUID.randomUUID().toString();
    }

    /**
     * Returns the ID associated with an entity.
     *
     * @return Primary key of an entity.
     */
    public Integer getId() {
        return id;
    }

    /**
     * Sets the ID of an entity.
     *
     * @param id the ID of entity
     */
    @SuppressWarnings({"unused", "SameParameterValue"})
    void setId(Integer id) {
        this.id = id;
    }

    /**
     * Returns the UUID of an entity.
     *
     * @return UUID of an entity.
     */
    public String getUuid() {
        return uuid;
    }

    /**
     * Sets the UUID of an entity.
     *
     * @param uuid the UUID of an entity
     */
    @SuppressWarnings("unused")
    public void setUuid(String uuid) {
        this.uuid = uuid;
    }

    /**
     * Returns the version of an entity.
     *
     * @return Version number of an entity.
     */
    @SuppressWarnings("unused")
    Long getVersion() {
        return version;
    }

    /**
     * Sets the version number of an entity.
     *
     * @param version version number of an entity
     */
    @SuppressWarnings({"unused", "SameParameterValue"})
    void setVersion(Long version) {
        this.version = version;
    }

    /**
     * Returns the parent language geography entity.
     *
     * @return A language geography object.
     */
    public LanguageGeography getLanguageGeography() {
        return languageGeography;
    }

    /**
     * Sets the parent language geography entity.
     *
     * @param languageGeography a language geography object
     */
    public void setLanguageGeography(LanguageGeography languageGeography) {
        this.languageGeography = languageGeography;
    }

    /**
     * Returns the Wikidata class.
     *
     * @return A string or null.
     */
    public WikidataClass.Class getWikidataClass() {
        return wikidataClass;
    }

    /**
     * Sets the Wikidata class.
     *
     * @param wikidataClass wikidata class
     */
    public void setWikidataClass(WikidataClass.Class wikidataClass) {
        this.wikidataClass = wikidataClass;
    }

    /**
     * Returns the Wikidata identifier.
     *
     * @return A string or null.
     */
    public String getWikidataId() {
        return wikidataId;
    }

    /**
     * Sets the Wikidata identifier.
     *
     * @param wikidataId Wikidata identifier
     */
    public void setWikidataId(String wikidataId) {
        this.wikidataId = wikidataId;
    }

    /**
     * Returns the Wikidata label.
     *
     * @return A string or null.
     */
    public String getWikidataLabel() {
        return wikidataLabel;
    }

    /**
     * Sets the Wikidata label.
     *
     * @param wikidataLabel wikidata label
     */
    public void setWikidataLabel(String wikidataLabel) {
        this.wikidataLabel = wikidataLabel;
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
        if (!(object instanceof WikidataEntity))
            return false;

        WikidataEntity wikidataEntity = (WikidataEntity) object;
        return Objects.equals(uuid, wikidataEntity.getUuid());
    }

    /**
     * Returns a hash code value for an entity.
     *
     * @return A hash code value for an entity.
     */
    @Override
    public final int hashCode() {
        return uuid.hashCode();
    }

    /**
     * Returns a string representation of an entity.
     *
     * @return A string value for an entity.
     */
    @Override
    public String toString() {
        return new StringJoiner(", ", WikidataEntity.class.getSimpleName() + "[", "]")
                .add("id=" + id)
                .add("uuid='" + uuid + "'")
                .add("version=" + version)
                .add("wikidataClass=" + wikidataClass)
                .add("wikidataId='" + wikidataId + "'")
                .add("wikidataLabel='" + wikidataLabel + "'")
                .toString();
    }
}
