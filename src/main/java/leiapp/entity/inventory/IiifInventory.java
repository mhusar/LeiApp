package leiapp.entity.inventory;

import leiapp.entity.geography.LangGeo;
import leiapp.entity.sector.Sector;
import org.hibernate.annotations.OptimisticLockType;
import org.hibernate.annotations.OptimisticLocking;

import javax.persistence.*;
import java.io.Serializable;
import java.util.*;

/**
 * Represents an inventory for IIIF services.
 */
@Entity
@OptimisticLocking(type = OptimisticLockType.VERSION)
@Table(name = "iiif_inventory", uniqueConstraints = {@UniqueConstraint(columnNames = {"path"})})
public class IiifInventory extends Inventory implements Serializable {
    /**
     * Name of an inventory.
     */
    @Column(name = "name", nullable = false)
    private String name;

    /**
     * The number of images per path.
     */
    @Column(name = "number_of_images", nullable = false)
    private Integer numberOfImages;

    /**
     * The path of the original PDF.
     */
    @Column(name = "original_path", nullable = false)
    private String originalPath;

    /**
     * Manifest path in IIIF service.
     */
    @Column(name = "path", nullable = false)
    private String path;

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
    public IiifInventory() {
        super();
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
     * Returns the number of images per path.
     *
     * @return The number of images.
     */
    public Integer getNumberOfImages() {
        return numberOfImages;
    }

    /**
     * Sets the number of images per path.
     *
     * @param numberOfImages number of images
     */
    public void setNumberOfImages(Integer numberOfImages) {
        this.numberOfImages = numberOfImages;
    }

    /**
     * Returns the path of the original PDF.
     *
     * @return The original path.
     */
    public String getOriginalPath() {
        return originalPath;
    }

    /**
     * Sets the path of the original PDF.
     *
     * @param originalPath original path
     */
    public void setOriginalPath(String originalPath) {
        this.originalPath = originalPath;
    }

    /**
     * Returns the manifest path in IIIF service.
     *
     * @return An item path.
     */
    public String getPath() {
        return path;
    }

    /**
     * Sets the manifest path in IIIF service.
     *
     * @param path item path
     */
    public void setPath(String path) {
        this.path = path;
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
     * Returns a string representation of an inventory object.
     *
     * @return A string value for an inventory.
     */
    @Override
    public String toString() {
        return new StringJoiner(", ", IiifInventory.class.getSimpleName() + "[", "]")
                .add("name='" + name + "'")
                .add("numberOfImages=" + numberOfImages)
                .add("originalPath='" + originalPath + "'")
                .add("path='" + path + "'")
                .add("reconstructed=" + reconstructed)
                .add("selected=" + selected)
                .add("langGeo=" + langGeo)
                .add("sector=" + sector)
                .add("id=" + id)
                .add("uuid='" + uuid + "'")
                .add("version=" + version)
                .add("synced=" + synced)
                .toString();
    }
}
