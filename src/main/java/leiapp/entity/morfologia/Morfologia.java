package leiapp.entity.morfologia;

import com.fasterxml.jackson.annotation.JsonIgnore;
import org.hibernate.annotations.NaturalId;

import javax.persistence.*;
import java.util.Objects;
import java.util.StringJoiner;
import java.util.UUID;

public class Morfologia {
    /**
     * ID associated with a morfologia.
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    /**
     * A UUID used to distinguish morfologia.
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
     * Full name of the morfologia.
     */
    @Column(name = "marca_morfologia")
    private String marcaMorfologica;

    /**
     * Abreviation of the morfologia.
     */
    @Column(name = "morfologia_abreviation")
    private String morfolgiaAbreviation;

    /**
     * Creates an instance of a morfologia.
     */
    public Morfologia() {
        uuid = UUID.randomUUID().toString();
    }

    /**
     * Returns the ID associated with a morfologia.
     *
     * @return Primary key of a morfologia.
     */
    public Integer getId() {
        return id;
    }

    /**
     * Sets the ID of a morfologia.
     *
     * @param id the ID of a morfologia
     */
    @SuppressWarnings({"unused", "SameParameterValue"})
    void setId(Integer id) {
        this.id = id;
    }

    /**
     * Returns the UUID of a morfologia.
     *
     * @return UUID of a morfologia.
     */
    public String getUuid() {
        return uuid;
    }

    /**
     * Sets the UUID of a morfologia.
     *
     * @param uuid the UUID of a morfologia
     */
    @SuppressWarnings("unused")
    public void setUuid(String uuid) {
        this.uuid = uuid;
    }

    /**
     * Returns the version of a morfologia.
     *
     * @return Version number of a morfologia.
     */
    @SuppressWarnings("unused")
    Long getVersion() {
        return version;
    }

    /**
     * Sets the version number of a morfologia.
     *
     * @param version version number of a morfologia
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
    public String getMarcaMorfologica() {
        return marcaMorfologica;
    }

    /**
     * Returns the morfologia abreviation.
     *
     * @return A String or null.
     */
    public String getMorfolgiaAbreviation() {
        return morfolgiaAbreviation;
    }

    /**
     * Sets the marca morfologia.
     *
     * @param marcaMorfologica base order value
     */
    public void setmarcaMorfologica(String marcaMorfologica) {
        this.marcaMorfologica = marcaMorfologica;
    }

    /**
     * Sets the morfologia abreviation.
     *
     * @param morfolgiaAbreviation base order value
     */
    public void setMorfolgiaAbreviation(String morfolgiaAbreviation) {
        this.morfolgiaAbreviation = morfolgiaAbreviation;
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
        if (!(object instanceof Morfologia))
            return false;

        Morfologia morfologia = (Morfologia) object;
        return Objects.equals(uuid, morfologia.getUuid());
    }

    /**
     * Returns a hash code value for a morfologia.
     *
     * @return A hash code value for a morfologia.
     */
    @Override
    public final int hashCode() {
        return uuid.hashCode();
    }

    /**
     * Returns a string representation of a morfologia object.
     *
     * @return A string value for a morfologia.
     */
    @Override
    public String toString() {
        return new StringJoiner(", ", leiapp.entity.morfologia.Morfologia.class.getSimpleName() + "[", "]")
                .add("id=" + id)
                .add("uuid='" + uuid + "'")
                .add("version=" + version)
                .add("marcaMorfologica=" + marcaMorfologica)
                .add("morfolgiaAbreviation=" + morfolgiaAbreviation)
                .toString();
    }
}

