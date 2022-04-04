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
 * Represents Geoinfo.
 */
@Entity
@OptimisticLocking(type = OptimisticLockType.VERSION)
@Table(name = "geoling")

public class GeoInfo extends DatedEntity implements Serializable {
    /**
     * ID associated with GeoInfo.
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    /**
     * A UUID used to distinguish GeoInfo.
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
     * Istat code on the GeoInfo.
     */
    @Column(name = "istat_code", nullable = false)
    private Integer istat_code;

    /**
     * Coordinate Dot of the Geoinfo.
     */
    @Column(name = "coordinate_dot", nullable = false)
    private String coordinate_dot;

    /**
     * fraction of the Geoinfo.
     */
    @Column(name = "fraction", nullable = false)
    private String fraction;

    /**
     * common's name of the Geoinfo.
     */
    @Column(name = "common", nullable = false)
    private String common;

    /**
     * French Region's name of the Geoinfo.
     */
    @Column(name = "region_fr", nullable = false)
    private String region_fr;

    /**
     * French District's name of the Geoinfo.
     */
    @Column(name = "district_fr", nullable = false)
    private String district_fr;

    /**
     * province for the Geoinfo.
     */
    @Column(name = "province", nullable = false)
    private String province;

    /**
     * region_regionfr_ch of the Geoinfo.
     */
    @Column(name = "region_regionfr_ch", nullable = false)
    private String region_regionfr_ch;

    /**
     * state of the Geoinfo.
     */
    @Column(name = "state", nullable = false)
    private String state;

    /**
     * Latitude of the Geoinfo.
     */
    @Column(name = "latitude", nullable = false)
    private Float latitude;

    /**
     * Longitude of the Geoinfo.
     */
    @Column(name = "longitude", nullable = false)
    private Float longitude;

    /**
     * radius of the Geoinfo.
     */
    @Column(name = "radius", nullable = false)
    private String radius;

    /**
     * tel_prefix of the Geoinfo.
     */
    @Column(name = "tel_prefix", nullable = false)
    private String tel_prefix;

    /**
     * fiscal_code of the Geoinfo.
     */
    @Column(name = "fiscal_code", nullable = false)
    private String fiscal_code;

    /**
     * postal_code of the Geoinfo.
     */
    @Column(name = "postal_code", nullable = false)
    private String postal_code;

    /**
     * surface of the Geoinfo.
     */
    @Column(name = "surface", nullable = false)
    private Float surface;

    /**
     * n_residents of the Geoinfo.
     */
    @Column(name = "n_residents", nullable = false)
    private Integer n_residents;

    /**
     * ind_city_hall of the Geoinfo.
     */
    @Column(name = "ind_city_hall", nullable = false)
    private String ind_city_hall;

    /**
     * ind_city_hall of the Geoinfo.
     */
    @Column(name = "patron", nullable = false)
    private String patron;

    /**
     * ind_city_hall of the Geoinfo.
     */
    @Column(name = "patronal_feast", nullable = false)
    private String patronal_feast;

    /**
     * Creates an instance of GeoInfo.
     */
    public GeoInfo() {
        uuid = UUID.randomUUID().toString();
    }

    /**
     * Returns the ID associated with GeoInfo.
     *
     * @return Primary key of GeoInfo.
     */
    public Integer getId() {
        return id;
    }

    /**
     * Sets the ID of GeoInfo.
     *
     * @param id the ID of GeoInfo.
     */
    @SuppressWarnings({"unused", "SameParameterValue"})
    void setId(Integer id) {
        this.id = id;
    }

    /**
     * Returns the UUID of GeoInfo.
     *
     * @return UUID of GeoInfo.
     */
    public String getUuid() {
        return uuid;
    }

    /**
     * Sets the UUID of GeoInfo.
     *
     * @param uuid the UUID of GeoInfo.
     */
    @SuppressWarnings("unused")
    public void setUuid(String uuid) {
        this.uuid = uuid;
    }

    /**
     * Returns the version of GeoInfo.
     *
     * @return Version number of GeoInfo.
     */
    @SuppressWarnings("unused")
    Long getVersion() {
        return version;
    }

    /**
     * Sets the version number of GeoInfo.
     *
     * @param version version number of GeoInfo.
     */
    @SuppressWarnings({"unused", "SameParameterValue"})
    void setVersion(Long version) {
        this.version = version;
    }

    /**
     * Returns the comment of GeoInfo.
     *
     * @return comment of GeoInfo.
     */
    public Integer getIstat_code() {
        return istat_code;
    }

    /**
     * Sets the comment of GeoInfo.
     *
     * @param istat_code of GeoInfo.
     */
    public void setIstat_code(Integer istat_code) {
        this.istat_code = istat_code;
    }

    /**
     * Returns the source of GeoInfo.
     *
     * @return source of GeoInfo.
     */
    public String getCoordinate_dot() {
        return coordinate_dot;
    }

    /**
     * Sets the source of GeoInfo.
     *
     * @param coordinate_dot of GeoInfo.
     */
    public void setCoordinate_dot(String coordinate_dot) {
        this.coordinate_dot = coordinate_dot;
    }

    /**
     * Returns the fraction of GeoInfo.
     *
     * @return fraction of GeoInfo.
     */
    public String getFraction() {
        return fraction;
    }

    /**
     * Sets the source of GeoInfo.
     *
     * @param fraction of GeoInfo.
     */
    public void setFraction(String fraction) { this.fraction = fraction; }

    /**
     * Returns the common of GeoInfo.
     *
     * @return common of GeoInfo.
     */
    public String getCommon() {
        return common;
    }

    /**
     * Sets the common of GeoInfo.
     *
     * @param common of GeoInfo.
     */
    public void setCommon(String common) { this.fraction = common; }

    /**
     * Returns the region_fr of GeoInfo.
     *
     * @return region_fr of GeoInfo.
     */
    public String getRegion_fr() {
        return region_fr;
    }

    /**
     * Sets the region_fr of GeoInfo.
     *
     * @param region_fr of GeoInfo.
     */
    public void setRegion_fr(String region_fr) { this.region_fr = region_fr; }

    /**
     * Returns the region_fr of GeoInfo.
     *
     * @return region_fr of GeoInfo.
     */
    public String getDistrict_fr() {
        return district_fr;
    }

    /**
     * Sets the district_fr of GeoInfo.
     *
     * @param district_fr of GeoInfo.
     */
    public void setDistrict_fr(String district_fr) { this.district_fr = district_fr; }

    /**
     * Returns the province of GeoInfo.
     *
     * @return province of GeoInfo.
     */
    public String getProvince() {
        return province;
    }

    /**
     * Sets the province of GeoInfo.
     *
     * @param province of GeoInfo.
     */
    public void setProvince(String province) { this.province = province; }

    /**
     * Returns the region_regionfr_ch of GeoInfo.
     *
     * @return region_regionfr_ch of GeoInfo.
     */
    public String getRegion_regionfr_ch() {
        return region_regionfr_ch;
    }

    /**
     * Sets the region_regionfr_ch of GeoInfo.
     *
     * @param region_regionfr_ch of GeoInfo.
     */
    public void setRegion_regionfr_ch(String region_regionfr_ch) { this.region_regionfr_ch = region_regionfr_ch; }

    /**
     * Returns the state of GeoInfo.
     *
     * @return state of GeoInfo.
     */
    public String getState() {
        return state;
    }

    /**
     * Sets the state of GeoInfo.
     *
     * @param state of GeoInfo.
     */
    public void setState(String state) { this.state = state; }

    /**
     * Returns the state of GeoInfo.
     *
     * @return state of GeoInfo.
     */
    public Float getLatitude() {
        return latitude;
    }

    /**
     * Sets the state of GeoInfo.
     *
     * @param latitude of GeoInfo.
     */
    public void setState(Float latitude) { this.latitude = latitude; }

    /**
     * Returns the state of GeoInfo.
     *
     * @return state of GeoInfo.
     */
    public Float getLongitude() {
        return longitude;
    }

    /**
     * Sets the state of GeoInfo.
     *
     * @param longitude of GeoInfo.
     */
    public void setLatitude(Float longitude) { this.longitude = longitude; }

    /**
     * Returns the radius of GeoInfo.
     *
     * @return radius of GeoInfo.
     */
    public String getRadius() {
        return radius;
    }

    /**
     * Sets the radius of GeoInfo.
     *
     * @param radius of GeoInfo.
     */
    public void setRadius(String radius) { this.radius = radius; }

    /**
     * Returns the tel_prefix of GeoInfo.
     *
     * @return tel_prefix of GeoInfo.
     */
    public String getTel_prefix() {
        return tel_prefix;
    }

    /**
     * Sets the tel_prefix of GeoInfo.
     *
     * @param tel_prefix of GeoInfo.
     */
    public void setTel_prefix(String tel_prefix) { this.tel_prefix = tel_prefix; }

    /**
     * Returns the tel_prefix of GeoInfo.
     *
     * @return tel_prefix of GeoInfo.
     */
    public String getFiscal_code() {
        return fiscal_code;
    }

    /**
     * Sets the fiscal_code of GeoInfo.
     *
     * @param fiscal_code of GeoInfo.
     */
    public void setFiscal_code(String fiscal_code) { this.fiscal_code = fiscal_code; }

    /**
     * Returns the postal_code of GeoInfo.
     *
     * @return postal_code of GeoInfo.
     */
    public String getPostal_code() {
        return postal_code;
    }

    /**
     * Sets the postal_code of GeoInfo.
     *
     * @param postal_code of GeoInfo.
     */
    public void setPostal_code(String postal_code) { this.postal_code = postal_code; }

    /**
     * Returns the surface of GeoInfo.
     *
     * @return surface of GeoInfo.
     */
    public Float getSurface() {
        return surface;
    }

    /**
     * Sets the surface of GeoInfo.
     *
     * @param surface of GeoInfo.
     */
    public void setSurface(Float surface) { this.surface = surface; }

    /**
     * Returns the n_residents of GeoInfo.
     *
     * @return n_residents of GeoInfo.
     */
    public Integer getN_residents() {
        return n_residents;
    }

    /**
     * Sets the n_residents of GeoInfo.
     *
     * @param n_residents of GeoInfo.
     */
    public void setN_residents(Integer n_residents) { this.n_residents = n_residents; }

    /**
     * Returns the ind_city_hall of GeoInfo.
     *
     * @return ind_city_hall of GeoInfo.
     */
    public String getInd_city_hall() {
        return ind_city_hall;
    }

    /**
     * Sets the ind_city_hall of GeoInfo.
     *
     * @param ind_city_hall of GeoInfo.
     */
    public void setInd_city_hall(String ind_city_hall) { this.ind_city_hall = ind_city_hall; }

    /**
     * Returns the patron of GeoInfo.
     *
     * @return patron of GeoInfo.
     */
    public String getPatron() {
        return patron;
    }

    /**
     * Sets the patron of GeoInfo.
     *
     * @param patron of GeoInfo.
     */
    public void setPatron(String patron) { this.patron = patron; }

    /**
     * Returns the patronal_feast of GeoInfo.
     *
     * @return patronal_feast of GeoInfo.
     */
    public String getPatronal_feast() {
        return patronal_feast;
    }

    /**
     * Sets the patronal_feast of GeoInfo.
     *
     * @param patronal_feast of GeoInfo.
     */
    public void setPatronal_feast(String patronal_feast) { this.patronal_feast = patronal_feast; }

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
        if (!(object instanceof GeoInfo))
            return false;

        GeoInfo geoinfo = (GeoInfo) object;
        return Objects.equals(uuid, geoinfo.getUuid());
    }

    /**
     * Returns a hash code value for GeoInfo.
     *
     * @return A hash code value for GeoInfo.
     */
    @Override
    public final int hashCode() {
        return uuid.hashCode();
    }

    /**
     * Returns a string representation of GeoInfo.
     *
     * @return A string value for GeoInfo.
     */
    @Override
    public String toString() {
        return new StringJoiner(", ", GeoInfo.class.getSimpleName() + "[", "]")
                .add("id=" + id)
                .add("uuid='" + uuid + "'")
                .add("version=" + version)
                .add("istat_code='" + istat_code + "'")
                .add("coordinate_dot='" + coordinate_dot + "'")
                .add("fraction='" + fraction + "'")
                .add("common='" + common + "'")
                .add("region_fr='" + region_fr + "'")
                .add("district_fr='" + district_fr + "'")
                .add("province='" + province + "'")
                .add("region_regionfr_ch='" + region_regionfr_ch + "'")
                .add("state='" + state + "'")
                .add("latitude='" + latitude + "'")
                .add("longitude='" + longitude + "'")
                .add("radius='" + radius + "'")
                .add("tel_prefix='" + tel_prefix + "'")
                .add("fiscal_code='" + fiscal_code + "'")
                .add("postal_code='" + postal_code + "'")
                .add("surface='" + surface + "'")
                .add("surface='" + n_residents + "'")
                .add("surface='" + ind_city_hall + "'")
                .add("surface='" + patron + "'")
                .add("surface='" + patronal_feast + "'")
                .toString();
    }
}

