package leiapp.entity.diafasia;

import com.fasterxml.jackson.annotation.JsonIgnore;
import org.hibernate.annotations.NaturalId;

import javax.persistence.*;
import java.util.Objects;
import java.util.StringJoiner;
import java.util.UUID;

public class Diafasia {

    /**
     * ID associated with a diafasia.
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    /**
     * A UUID used to distinguish diafasia.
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
     * Full name of the diafasia.
     */
    @Column(name = "diafasia_type")
    private String diafasiaType;

    /**
     * Abreviation of the diafasia.
     */
    @Column(name = "diafasia_abreviation")
    private String diafasiaAbreviation;

    /**
     * Creates an instance of a diafasia.
     */
    public Diafasia() {
        uuid = UUID.randomUUID().toString();
    }

    /**
     * Returns the ID associated with a diafasia.
     *
     * @return Primary key of a diafasia.
     */
    public Integer getId() {
        return id;
    }

    /**
     * Sets the ID of a diafasia.
     *
     * @param id the ID of a diafasia
     */
    @SuppressWarnings({"unused", "SameParameterValue"})
    void setId(Integer id) {
        this.id = id;
    }

    /**
     * Returns the UUID of a diafasia.
     *
     * @return UUID of a diafasia.
     */
    public String getUuid() {
        return uuid;
    }

    /**
     * Sets the UUID of a diafasia.
     *
     * @param uuid the UUID of a diafasia
     */
    @SuppressWarnings("unused")
    public void setUuid(String uuid) {
        this.uuid = uuid;
    }

    /**
     * Returns the version of a diafasia.
     *
     * @return Version number of a diafasia.
     */
    @SuppressWarnings("unused")
    Long getVersion() {
        return version;
    }

    /**
     * Sets the version number of a diafasia.
     *
     * @param version version number of a diafasia
     */
    @SuppressWarnings({"unused", "SameParameterValue"})
    void setVersion(Long version) {
        this.version = version;
    }

    /**
     * Returns the end base order value.
     *
     * @return A String or null.
     */
    public String getDiafasiaType() {
        return diafasiaType;
    }

    /**
     * Returns the diafasia abreviation.
     *
     * @return A String or null.
     */
    public String getDiafasiaAbreviation() {
        return diafasiaAbreviation;
    }

    /**
     * Sets the diafasia type.
     *
     * @param diafasiaType base order value
     */
    public void setDiafasiaType(String diafasiaType) {
        this.diafasiaType = diafasiaType;
    }

    /**
     * Sets the diafasia abreviation.
     *
     * @param diafasiaAbreviation base order value
     */
    public void setDiafasiaAbreviation(String diafasiaAbreviation) {
        this.diafasiaAbreviation = diafasiaAbreviation;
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
        if (!(object instanceof Diafasia))
            return false;

        Diafasia diafasia = (Diafasia) object;
        return Objects.equals(uuid, diafasia.getUuid());
    }

    /**
     * Returns a hash code value for a diafasia.
     *
     * @return A hash code value for a diafasia.
     */
    @Override
    public final int hashCode() {
        return uuid.hashCode();
    }

    /**
     * Returns a string representation of a diafasia object.
     *
     * @return A string value for a diafasia.
     */
    @Override
    public String toString() {
        return new StringJoiner(", ", Diafasia.class.getSimpleName() + "[", "]")
                .add("id=" + id)
                .add("uuid='" + uuid + "'")
                .add("version=" + version)
                .add("diafasiaType=" + diafasiaType)
                .add("diafasiaAbreviation=" + diafasiaAbreviation)
                .toString();
    }
}
