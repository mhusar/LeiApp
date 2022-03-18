package leiapp.data;

import com.fasterxml.jackson.annotation.JsonIgnore;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import javax.persistence.Column;
import javax.persistence.MappedSuperclass;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import java.util.Date;

/**
 * A base entity class with created and modified fields.
 */
@MappedSuperclass
@SuppressWarnings("unused")
public class DatedEntity {
    /**
     * Creation timestamp of the containing entity.
     */
    @Column(name = "created")
    @Temporal(TemporalType.TIMESTAMP)
    @CreationTimestamp
    @JsonIgnore
    private Date created;

    /**
     * Update timestamp of the containing entity.
     */
    @Column(name = "modified")
    @Temporal(TemporalType.TIMESTAMP)
    @UpdateTimestamp
    @JsonIgnore
    private Date modified;

    /**
     * Returns the creation timestamp of the containing entity.
     *
     * @return A timestamp.
     */
    public Date getCreated() {
        return created;
    }

    /**
     * Returns the update timestamp of the containing entity.
     *
     * @return A timestamp.
     */
    public Date getModified() {
        return modified;
    }
}
