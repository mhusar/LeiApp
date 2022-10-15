package leiapp.entity.bibliography;

import leiapp.entity.geography.LangGeo;
import org.hibernate.annotations.Immutable;
import org.hibernate.annotations.Subselect;
import org.hibernate.annotations.Synchronize;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.IdClass;
import java.io.Serializable;
import java.util.Objects;

@Entity
@IdClass(CompositeBibliography.CompositeBibliographyId.class)
@Immutable
@Subselect(value = "SELECT b.id AS bibliography_id, l.id AS lang_geo_id FROM bibliography b "
        + "INNER JOIN bibliography__lang_geo bl ON b.id = bl.bibliography_id "
        + "INNER JOIN lang_geo l ON bl.lang_geo_id = l.id")
@Synchronize({"Bibliography", "LangGeo"})
public class CompositeBibliography {
    /**
     * A bibliography object.
     */
    @Id
    @Column(name = "bibliography_id")
    private Bibliography bibliography;

    /**
     * One of the allowed language geography objects.
     */
    @Id
    @Column(name = "lang_geo_id")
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

    /**
     * A composite primary ID for the parent composite bibliography class.
     */
    public static class CompositeBibliographyId implements Serializable {
        /**
         * A bibliography object.
         */
        Bibliography bibliography;

        /**
         * One of the allowed language geography objects.
         */
        private LangGeo langGeo;

        @Override
        public boolean equals(Object o) {
            if (this == o) return true;
            if (o == null || getClass() != o.getClass()) return false;
            CompositeBibliographyId that = (CompositeBibliographyId) o;
            return Objects.equals(bibliography, that.bibliography) && Objects.equals(langGeo, that.langGeo);
        }

        @Override
        public int hashCode() {
            return Objects.hash(bibliography, langGeo);
        }
    }
}
