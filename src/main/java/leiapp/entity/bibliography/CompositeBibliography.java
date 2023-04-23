package leiapp.entity.bibliography;

import leiapp.entity.dating.Dating;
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
@Subselect(value = "SELECT gen_random_uuid() AS id, b.id AS bibliography_id, bd.id AS bibliography_datum_id, "
        + "d.id AS dating_id, lg.id AS lang_geo_id "
        + "FROM bibliography b "
        + "JOIN bibliography_datum bd ON b.id = bd.bibliography_id "
        + "LEFT JOIN bibliography_datum__dating bd__d ON bd.id = bd__d.bibliography_datum_id "
        + "LEFT JOIN dating d ON bd__d.dating_id = d.id "
        + "LEFT JOIN bibliography_datum__lang_geo bd__lg ON bd.id = bd__lg.bibliography_datum_id "
        + "LEFT JOIN lang_geo lg ON bd__lg.lang_geo_id = lg.id")
@Synchronize({"bibliography", "bibliography_datum", "bibliography_datum__dating", "bibliography_datum__lang_geo",
        "dating", "lang_geo"})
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
     * A linked bibliography datum entity.
     */
    @OneToOne
    @JoinColumn(name = "bibliography_datum_id")
    private BibliographyDatum bibliographyDatum;

    /**
     * A linked dating object.
     */
    @OneToOne
    @JoinColumn(name = "dating_id")
    private Dating dating;

    /**
     * A linked language geography object.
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
     * Returns a bibliography datum entity.
     *
     * @return A bibliography datum entity.
     */
    public BibliographyDatum getBibliographyDatum() {
        return bibliographyDatum;
    }

    /**
     * Returns a dating object.
     *
     * @return A dating object.
     */
    public Dating getDating() {
        return dating;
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
