package leiapp.entity.geoling;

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
 * Represents diaphasia.
 */
@Entity
@OptimisticLocking(type = OptimisticLockType.VERSION)
@Table(name = "geoling")

public class Geoling extends DatedEntity implements Serializable {
    /**
     * ID associated with diaphasia.
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    /**
     * A UUID used to distinguish diaphasia.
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
     * Comment on the Geoling.
     */
    @Column(name = "comment", nullable = false)
    private String comment;

    /**
     * Source of the Geoling.
     */
    @Column(name = "source", nullable = false)
    private String source;

    /**
     * original geolinguistic code.
     */
    @Column(name = "code_geolinguistico_original", nullable = false)
    private String code_geolinguistico_original;

    /**
     * current geolinguistic code.
     */
    @Column(name = "code_geolinguistico_current", nullable = false)
    private String code_geolinguistico_current;

    /**
     * Ex code 1 for the Geoling.
     */
    @Column(name = "ex_code1", nullable = false)
    private String ex_code1;

    /**
     * Ex code 2 for the Geoling.
     */
    @Column(name = "ex_code2", nullable = false)
    private String ex_code2;

    /**
     * Area of the Geoling.
     */
    @Column(name = "area", nullable = false)
    private String area;

    /**
     * Ex-Area of the Geoling.
     */
    @Column(name = "ex_area", nullable = false)
    private String ex_area;

    /**
     * Point of the Geoling.
     */
    @Column(name = "point", nullable = false)
    private String point;

    /**
     * Ex-Point of the Geoling.
     */
    @Column(name = "ex_point", nullable = false)
    private String ex_point;

    /**
     * Indication librogiallo2009 of the Geoling.
     */
    @Column(name = "indication_geolinguistica_librogiallo2009", nullable = false)
    private String indication_geolinguistica_librogiallo2009;

    /**
     * Glottonym of the Geoling.
     */
    @Column(name = "glottonym", nullable = false)
    private String glottonym;

    /**
     * Bibliography of the Geoling.
     */
    @Column(name = "bibliography", nullable = false)
    private String bibliography;

    /**
     * Creates an instance of diaphasia.
     */
    public Geoling() {
        uuid = UUID.randomUUID().toString();
    }

    /**
     * Returns the ID associated with geoling.
     *
     * @return Primary key of geoling.
     */
    public Integer getId() {
        return id;
    }

    /**
     * Sets the ID of geoling.
     *
     * @param id the ID of geoling.
     */
    @SuppressWarnings({"unused", "SameParameterValue"})
    void setId(Integer id) {
        this.id = id;
    }

    /**
     * Returns the UUID of diaphasia.
     *
     * @return UUID of diaphasia.
     */
    public String getUuid() {
        return uuid;
    }

    /**
     * Sets the UUID of diaphasia.
     *
     * @param uuid the UUID of diaphasia
     */
    @SuppressWarnings("unused")
    public void setUuid(String uuid) {
        this.uuid = uuid;
    }

    /**
     * Returns the version of diaphasia.
     *
     * @return Version number of diaphasia.
     */
    @SuppressWarnings("unused")
    Long getVersion() {
        return version;
    }

    /**
     * Sets the version number of diaphasia.
     *
     * @param version version number of diaphasia
     */
    @SuppressWarnings({"unused", "SameParameterValue"})
    void setVersion(Long version) {
        this.version = version;
    }

    /**
     * Returns the comment of Geoling.
     *
     * @return comment of Geoling.
     */
    public String getComment() {
        return comment;
    }

    /**
     * Sets the comment of Geoling.
     *
     * @param comment of Geoling.
     */
    public void setComment(String comment) {
        this.comment = comment;
    }

    /**
     * Returns the source of Geoling.
     *
     * @return source of Geoling.
     */
    public String getSource() {
        return source;
    }

    /**
     * Sets the source of Geoling.
     *
     * @param source of Geoling.
     */
    public void setSource(String source) {
        this.source = source;
    }

    /**
     * Returns the code_geolinguistico_original of Geoling.
     *
     * @return code_geolinguistico_original of Geoling.
     */
    public String getCode_geolinguistico_original() {
        return code_geolinguistico_original;
    }

    /**
     * Sets the source of Geoling.
     *
     * @param code_geolinguistico_original of Geoling.
     */
    public void setCode_geolinguistico_original(String code_geolinguistico_original) {
        this.code_geolinguistico_original = code_geolinguistico_original;
    }

    /**
     * Returns the code_geolinguistico_current of Geoling.
     *
     * @return code_geolinguistico_current of Geoling.
     */
    public String getCode_geolinguistico_current() {
        return code_geolinguistico_current;
    }

    /**
     * Sets the code_geolinguistico_current of Geoling.
     *
     * @param code_geolinguistico_current of Geoling.
     */
    public void setCode_geolinguistico_current(String code_geolinguistico_current) {
        this.code_geolinguistico_current = code_geolinguistico_current;
    }

    /**
     * Returns the ex_code1 of Geoling.
     *
     * @return ex_code1 of Geoling.
     */
    public String getEx_code1() {
        return ex_code1;
    }

    /**
     * Sets the ex_code1 of Geoling.
     *
     * @param ex_code1 of Geoling.
     */
    public void setEx_code1(String ex_code1) {
        this.ex_code1 = ex_code1;
    }

    /**
     * Returns the ex_code2 of Geoling.
     *
     * @return ex_code2 of Geoling.
     */
    public String getEx_code2() {
        return ex_code2;
    }

    /**
     * Sets the ex_code2 of Geoling.
     *
     * @param ex_code2 of Geoling.
     */
    public void setEx_code2(String ex_code2) {
        this.ex_code2 = ex_code2;
    }

    /**
     * Returns the area of Geoling.
     *
     * @return area of Geoling.
     */
    public String getArea() {
        return area;
    }

    /**
     * Sets the area of Geoling.
     *
     * @param area of Geoling.
     */
    public void setArea(String area) {
        this.area = area;
    }

    /**
     * Returns the ex_area of Geoling.
     *
     * @return ex_area of Geoling.
     */
    public String getEx_area() {
        return ex_area;
    }

    /**
     * Sets the ex_area of Geoling.
     *
     * @param ex_area of Geoling.
     */
    public void setEx_area(String ex_area) {
        this.ex_area = ex_area;
    }

    /**
     * Returns the point of Geoling.
     *
     * @return point of Geoling.
     */
    public String getPoint() {
        return point;
    }

    /**
     * Sets the point of Geoling.
     *
     * @param point of Geoling.
     */
    public void setPoint(String point) {
        this.point = point;
    }

    /**
     * Returns the ex_point of Geoling.
     *
     * @return ex_point of Geoling.
     */
    public String getEx_point() {
        return ex_point;
    }

    /**
     * Sets the ex_point of Geoling.
     *
     * @param ex_point of Geoling.
     */
    public void setEx_point(String ex_point) {
        this.ex_point = ex_point;
    }

    /**
     * Returns the indication_geolinguistica_librogiallo2009 of Geoling.
     *
     * @return indication_geolinguistica_librogiallo2009 of Geoling.
     */
    public String getIndication_geolinguistica_librogiallo2009() {
        return indication_geolinguistica_librogiallo2009;
    }

    /**
     * Sets the indication_geolinguistica_librogiallo2009 of Geoling.
     *
     * @param indication_geolinguistica_librogiallo2009 of Geoling.
     */
    public void setIndication_geolinguistica_librogiallo2009(String indication_geolinguistica_librogiallo2009) {
        this.indication_geolinguistica_librogiallo2009 = indication_geolinguistica_librogiallo2009;
    }

    /**
     * Returns the glottonym of Geoling.
     *
     * @return glottonym of Geoling.
     */
    public String getGlottonym() {
        return glottonym;
    }

    /**
     * Sets the glottonym of Geoling.
     *
     * @param glottonym of Geoling.
     */
    public void setGlottonym(String glottonym) {
        this.glottonym = glottonym;
    }

    /**
     * Returns the bibliography of Geoling.
     *
     * @return bibliography of Geoling.
     */
    public String getBibliography() {
        return bibliography;
    }

    /**
     * Sets the bibliography of Geoling.
     *
     * @param bibliography of Geoling.
     */
    public void setBibliography(String bibliography) {
        this.bibliography = bibliography;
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
        if (!(object instanceof Geoling))
            return false;

        Geoling geoling = (Geoling) object;
        return Objects.equals(uuid, geoling.getUuid());
    }

    /**
     * Returns a hash code value for Geoling.
     *
     * @return A hash code value for Geoling.
     */
    @Override
    public final int hashCode() {
        return uuid.hashCode();
    }

    /**
     * Returns a string representation of geoling.
     *
     * @return A string value for geoling.
     */
    @Override
    public String toString() {
        return new StringJoiner(", ", Geoling.class.getSimpleName() + "[", "]")
                .add("id=" + id)
                .add("uuid='" + uuid + "'")
                .add("version=" + version)
                .add("comment='" + comment + "'")
                .add("source='" + source + "'")
                .add("code_geolinguistico_original='" + code_geolinguistico_original + "'")
                .add("code_geolinguistico_current='" + code_geolinguistico_current + "'")
                .add("ex_code1='" + ex_code1 + "'")
                .add("ex_code2='" + ex_code2 + "'")
                .add("area='" + area + "'")
                .add("ex_area='" + ex_area + "'")
                .add("point='" + point + "'")
                .add("ex_point='" + ex_point + "'")
                .add("indication_geolinguistica_librogiallo2009='" + indication_geolinguistica_librogiallo2009 + "'")
                .add("glottonym='" + glottonym + "'")
                .add("bibliography='" + bibliography + "'")
                .toString();
    }
}

