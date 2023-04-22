package leiapp.entity.bibliography;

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
 * Represents information belonging to a bibliography datum.
 */
@Entity
@OptimisticLocking(type = OptimisticLockType.VERSION)
@Table(name = "bibliography_information")
public class BibliographyInformation extends DatedEntity implements Serializable {
    /**
     * ID associated with a bibliography information entity.
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    /**
     * A UUID used to distinguish information.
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
     * Information about datings.
     */
    @Column(name = "datings", length = 1000)
    private String datings;

    /**
     * Information about definitions.
     */
    @Column(name = "definitions", length = 1000)
    private String definitions;

    /**
     * Information about lexicography.
     */
    @Column(name = "lexicography", length = 1000)
    private String lexicography;

    /**
     * Information about localisations.
     */
    @Column(name = "localisations", length = 1000)
    private String localisations;

    /**
     * Information about observations.
     */
    @Column(name = "observations", length = 1000)
    private String observations;

    /**
     * Information about other editions.
     */
    @Column(name = "other_editions", length = 1000)
    private String otherEditions;

    /**
     * Information about phonetics.
     */
    @Column(name = "phonetics", length = 1000)
    private String phonetics;

    /**
     * Information about siglums.
     */
    @Column(name = "siglums", length = 1000)
    private String siglums;

    /**
     * Information about technical details.
     */
    @Column(name = "technical_details", length = 1000)
    private String technicalDetails;

    /**
     * Information about word classes.
     */
    @Column(name = "word_classes", length = 1000)
    private String wordClasses;

    /**
     * Creates an instance of a bibliography information entity.
     */
    public BibliographyInformation() {
        uuid = UUID.randomUUID().toString();
    }

    /**
     * Returns the ID associated with a bibliography information entity.
     *
     * @return Primary key of a bibliography information entity.
     */
    public Integer getId() {
        return id;
    }

    /**
     * Sets the ID of a bibliography information entity.
     *
     * @param id ID of a bibliography information entity
     */
    @SuppressWarnings({"unused", "SameParameterValue"})
    void setId(Integer id) {
        this.id = id;
    }

    /**
     * Returns the UUID of a bibliography information entity.
     *
     * @return UUID of a bibliography information entity.
     */
    public String getUuid() {
        return uuid;
    }

    /**
     * Sets the UUID of a bibliography information entity.
     *
     * @param uuid the UUID of a bibliography information entity
     */
    @SuppressWarnings("unused")
    public void setUuid(String uuid) {
        this.uuid = uuid;
    }

    /**
     * Returns the version of a bibliography information entity.
     *
     * @return Version number of a bibliography information entity.
     */
    @SuppressWarnings("unused")
    Long getVersion() {
        return version;
    }

    /**
     * Sets the version number of a bibliography information entity.
     *
     * @param version version number of a bibliography information entity
     */
    @SuppressWarnings({"unused", "SameParameterValue"})
    void setVersion(Long version) {
        this.version = version;
    }

    /**
     * Returns information about datings.
     *
     * @return A string or null.
     */
    public String getDatings() {
        return datings;
    }

    /**
     * Sets information about datings.
     *
     * @param datings information about datings
     */
    public void setDatings(String datings) {
        this.datings = datings;
    }

    /**
     * Returns information about definitions.
     *
     * @return A string or null.
     */
    public String getDefinitions() {
        return definitions;
    }

    /**
     * Sets information about definitions.
     *
     * @param definitions information about definitions
     */
    public void setDefinitions(String definitions) {
        this.definitions = definitions;
    }

    /**
     * Returns information about lexicography.
     *
     * @return A string or null.
     */
    public String getLexicography() {
        return lexicography;
    }

    /**
     * Sets information about lexicography.
     *
     * @param lexicography information about lexicography
     */
    public void setLexicography(String lexicography) {
        this.lexicography = lexicography;
    }

    /**
     * Returns information about localisations.
     *
     * @return A string or null.
     */
    public String getLocalisations() {
        return localisations;
    }

    /**
     * Sets information about localisations.
     *
     * @param localisations information about locations
     */
    public void setLocalisations(String localisations) {
        this.localisations = localisations;
    }

    /**
     * Returns information about observations.
     *
     * @return A string or null.
     */
    public String getObservations() {
        return observations;
    }

    /**
     * Sets information about observations.
     *
     * @param observations information about observations
     */
    public void setObservations(String observations) {
        this.observations = observations;
    }

    /**
     * Returns information about other editions.
     *
     * @return A string or null.
     */
    public String getOtherEditions() {
        return otherEditions;
    }

    /**
     * Sets information about other editions.
     *
     * @param otherEditions information about other editions
     */
    public void setOtherEditions(String otherEditions) {
        this.otherEditions = otherEditions;
    }

    /**
     * Returns information about phonetics.
     *
     * @return A string or null.
     */
    public String getPhonetics() {
        return phonetics;
    }

    /**
     * Sets information about phonetics.
     *
     * @param phonetics information about phonetics
     */
    public void setPhonetics(String phonetics) {
        this.phonetics = phonetics;
    }

    /**
     * Returns information about siglums.
     *
     * @return A string or null.
     */
    public String getSiglums() {
        return siglums;
    }

    /**
     * Sets information about siglums.
     *
     * @param siglums information about siglums
     */
    public void setSiglums(String siglums) {
        this.siglums = siglums;
    }

    /**
     * Returns information about technical details.
     *
     * @return A string or null.
     */
    public String getTechnicalDetails() {
        return technicalDetails;
    }

    /**
     * Sets information about technical details.
     *
     * @param technicalDetails information about technical details
     */
    public void setTechnicalDetails(String technicalDetails) {
        this.technicalDetails = technicalDetails;
    }

    /**
     * Returns information about word classes.
     *
     * @return A string or null.
     */
    public String getWordClasses() {
        return wordClasses;
    }

    /**
     *
     * @param wordClasses information about word classes
     */
    public void setWordClasses(String wordClasses) {
        this.wordClasses = wordClasses;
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
        if (!(object instanceof BibliographyInformation))
            return false;

        BibliographyInformation bibliographyInformation = (BibliographyInformation) object;
        return Objects.equals(uuid, bibliographyInformation.getUuid());
    }

    /**
     * Returns a hash code value for a bibliography information entity.
     *
     * @return A hash code value for a bibliography information entity.
     */
    @Override
    public final int hashCode() {
        return uuid.hashCode();
    }

    /**
     * Returns a string representation of a bibliography information entity.
     *
     * @return A string value for a bibliography information entity.
     */
    @Override
    public String toString() {
        return new StringJoiner(", ", BibliographyInformation.class.getSimpleName() + "[", "]")
                .add("id=" + id)
                .add("uuid='" + uuid + "'")
                .add("version=" + version)
                .add("datings='" + datings + "'")
                .add("definitions='" + definitions + "'")
                .add("lexicography='" + lexicography + "'")
                .add("localisations='" + localisations + "'")
                .add("observations='" + observations + "'")
                .add("otherEditions='" + otherEditions + "'")
                .add("siglums='" + siglums + "'")
                .add("technicalDetails='" + technicalDetails + "'")
                .add("wordClasses='" + wordClasses + "'")
                .toString();
    }
}
