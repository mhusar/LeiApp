package leiapp.entity.bibliography;

import leiapp.entity.geography.LangGeo;
import org.hibernate.annotations.Immutable;
import org.hibernate.annotations.Subselect;
import org.hibernate.annotations.Synchronize;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.OneToOne;
import java.io.Serializable;

@Entity
@Immutable
@Subselect(value = "SELECT gen_random_uuid() as id, b.id AS bibliography_id, l.id AS lang_geo_id FROM bibliography b "
        + "LEFT JOIN bibliography__lang_geo bl ON b.id = bl.bibliography_id "
        + "LEFT JOIN lang_geo l ON bl.lang_geo_id = l.id")
@Synchronize({"Bibliography", "LangGeo"})
public class CompositeBibliography implements Serializable {
    /**
     * Artificial ID.
     */
    @Id
    private String id;

    /**
     * A bibliography object.
     */
    @OneToOne
    @JoinColumn(name = "bibliography_id")
    private Bibliography bibliography;

    /**
     * One of the allowed language geography objects.
     */
    @OneToOne
    @JoinColumn(name = "lang_geo_id")
    private LangGeo langGeo;

    /**
     * Constructs a composite bibliography object.
     */
    public CompositeBibliography() {}

    /**
     * Returns a bibliography object.
     *
     * @return A bibliography object.
     */
    public Bibliography getBibliography() {
        return bibliography;
    }

    /**
     * Returns a language geography object.
     *
     * @return A language geography object.
     */
    public LangGeo getLangGeo() {
        return langGeo;
    }
}
