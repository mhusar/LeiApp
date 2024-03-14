package leiapp.entity.atom;

import com.fasterxml.jackson.annotation.JsonIgnore;
import leiapp.data.DatedEntity;
import leiapp.entity.article.Article;
import leiapp.entity.bibliography.BibliographyDatum;
import leiapp.entity.card.Card;
import leiapp.entity.dating.Dating;
import leiapp.entity.diaphasia.Diaphasia;
import leiapp.entity.geography.LangGeo;
import leiapp.entity.grammcat.GrammCat;
import leiapp.entity.molecule.Molecule;
import leiapp.entity.sense.Sense;
import org.hibernate.annotations.NaturalId;
import org.hibernate.annotations.OptimisticLockType;
import org.hibernate.annotations.OptimisticLocking;

import javax.persistence.*;
import java.io.Serializable;
import java.util.Objects;
import java.util.StringJoiner;
import java.util.UUID;

import static javax.persistence.CascadeType.MERGE;
import static javax.persistence.CascadeType.PERSIST;

/**
 * A class for atoms.
 */
@Entity
@OptimisticLocking(type = OptimisticLockType.VERSION)
@Table(name = "atom")
public class Atom extends DatedEntity implements Cloneable, Serializable {
    /**
     * ID associated with an atom.
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    /**
     * A UUID used to distinguish atoms.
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
     * Footnote of an atom.
     */
    @Column(name = "atom_fn", length = 1000)
    private String atomFootnote;

    /**
     * Word form of atom.
     */
    @Column(name = "form", nullable = false)
    private String form;

    /**
     * Footnote of word form of an atom.
     */
    @Column(name = "form_fn", length = 1000)
    private String formFootnote;

    /**
     * Footnote of grammatical category of an atom.
     */
    @Column(name = "gramm_cat_fn", length = 1000)
    private String grammCatFootnote;

    /**
     * Footnote of language geography of an atom.
     */
    @Column(name = "lang_geo_fn", length = 1000)
    private String langGeoFootnote;

    /**
     * Notes of an atom.
     */
    @Column(name = "notes", length = 1000)
    private String notes;

    /**
     * Obsolete state of an atom.
     */
    @Column(name = "obsolete", nullable = false, columnDefinition = "boolean default false")
    private boolean obsolete;

    /**
     * Normalized word form of an atom used for ordering.
     */
    @Column(name = "order_form_1")
    private String orderForm1;

    /**
     * Normalized word form of an atom used for ordering.
     */
    @Column(name = "order_form_2")
    private String orderForm2;

    /**
     * A field used to mark atoms as selected.
     */
    @Transient
    private boolean selected;

    /**
     * Footnote of siglum of an atom.
     */
    @Column(name = "siglum_fn", length = 1000)
    private String siglumFootnote;

    /**
     * Text passage (e.g. page or column) in source text.
     */
    @Column(name = "text_passage")
    private String textPassage;

    /**
     * Footnote of siglum of an atom.
     */
    @Column(name = "text_passage_fn", length = 1000)
    private String textPassageFootnote;

    /**
     * Alternative dating of an atom.
     */
    @OneToOne(cascade = { MERGE, PERSIST }, fetch = FetchType.EAGER)
    @JoinColumn(name = "alternative_dating_id")
    private Dating alternativeDating;

    /**
     * The article an atom belongs to.
     */
    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "article_id", nullable = false)
    private Article article;

    /**
     * Bibliography datum of an atom.
     */
    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "bibliography_datum_id")
    private BibliographyDatum bibliographyDatum;

    /**
     * Card of an atom.
     */
    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "card_id")
    private Card card;

    /**
     * Dating of an atom.
     */
    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "dating_id")
    private Dating dating;

    /**
     * Diaphasia of an atom.
     */
    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "diaphasia_id")
    private Diaphasia diaphasia;

    /**
     * Grammatical category of an atom.
     */
    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "gramm_cat_id")
    private GrammCat grammCat;

    /**
     * Language geography of an atom.
     */
    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "lang_geo_id")
    private LangGeo langGeo;

    /**
     * The molecule an atom is attached to.
     */
    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "molecule_id", nullable = false)
    private Molecule molecule;

    /**
     * The sense an atom is attached to.
     */
    @ManyToOne(cascade = {PERSIST}, fetch = FetchType.EAGER)
    @JoinColumn(name = "sense_id", nullable = false)
    private Sense sense;

    /**
     * Creates an instance of an atom.
     */
    public Atom() {
        uuid = UUID.randomUUID().toString();
    }

    /**
     * Clones an atom.
     *
     * @return A clone of an atom.
     */
    @Override
    public Atom clone() {
        try {
            Atom clone = (Atom) super.clone();

            clone.setId(null);
            clone.setUuid(UUID.randomUUID().toString());
            clone.setVersion(null);

            if (getAlternativeDating() != null) {
                clone.setAlternativeDating(getAlternativeDating().clone());
            }

            return clone;
        } catch (CloneNotSupportedException e) {
            throw new AssertionError();
        }
    }

    /**
     * Returns the ID associated with an atom.
     *
     * @return Primary key of an atom.
     */
    public Integer getId() {
        return id;
    }

    /**
     * Sets the ID of an atom.
     *
     * @param id ID of an atom
     */
    @SuppressWarnings({"unused", "SameParameterValue"})
    void setId(Integer id) {
        this.id = id;
    }

    /**
     * Returns the UUID of an atom.
     *
     * @return UUID of an atom.
     */
    public String getUuid() {
        return uuid;
    }

    /**
     * Sets the UUID of an atom.
     *
     * @param uuid the UUID of an atom
     */
    @SuppressWarnings("unused")
    public void setUuid(String uuid) {
        this.uuid = uuid;
    }

    /**
     * Returns the version of an atom.
     *
     * @return Version number of an atom.
     */
    @SuppressWarnings("unused")
    Long getVersion() {
        return version;
    }

    /**
     * Sets the version number of an atom.
     *
     * @param version version number of an atom
     */
    @SuppressWarnings({"unused", "SameParameterValue"})
    void setVersion(Long version) {
        this.version = version;
    }

    /**
     * Returns the atom footnote string of an atom.
     *
     * @return A footnote string.
     */
    public String getAtomFootnote() {
        return atomFootnote;
    }

    /**
     * Sets the atom footnote string of an atom.
     *
     * @param atomFootnote a footnote string
     */
    public void setAtomFootnote(String atomFootnote) {
        this.atomFootnote = atomFootnote;
    }

    /**
     * Returns the word form of the atom.
     *
     * @return A word form string.
     */
    public String getForm() {
        return form;
    }

    /**
     * Sets the word form of the atom.
     *
     * @param form a word form string
     */
    public void setForm(String form) {
        this.form = form;
    }

    /**
     * Returns the form footnote string of an atom.
     *
     * @return A footnote string.
     */
    public String getFormFootnote() {
        return formFootnote;
    }

    /**
     * Sets the form footnote string of an atom.
     *
     * @param formFootnote a footnote string
     */
    public void setFormFootnote(String formFootnote) {
        this.formFootnote = formFootnote;
    }

    /**
     * Returns the grammatical category footnote string of an atom.
     *
     * @return A footnote string.
     */
    public String getGrammCatFootnote() {
        return grammCatFootnote;
    }

    /**
     * Sets the grammatical category footnote string of an atom.
     *
     * @param grammCatFootnote a footnote string
     */
    public void setGrammCatFootnote(String grammCatFootnote) {
        this.grammCatFootnote = grammCatFootnote;
    }

    /**
     * Returns the language geography footnote string of an atom.
     *
     * @return A footnote string.
     */
    public String getLangGeoFootnote() {
        return langGeoFootnote;
    }

    /**
     * Sets the language geography footnote string of an atom.
     *
     * @param langGeoFootnote a footnote string
     */
    public void setLangGeoFootnote(String langGeoFootnote) {
        this.langGeoFootnote = langGeoFootnote;
    }

    /**
     * Returns the notes of an atom.
     *
     * @return A notes string.
     */
    public String getNotes() {
        return notes;
    }

    /**
     * Sets the notes of an atom.
     *
     * @param notes a notes string
     */
    public void setNotes(String notes) {
        this.notes = notes;
    }

    /**
     * Returns the obsolete state of an atom.
     *
     * @return Obsolete state.
     */
    public boolean getObsolete() {
        return obsolete;
    }

    /**
     * Sets the obsolete state of an atom.
     *
     * @param obsolete obsolete state
     */
    public void setObsolete(boolean obsolete) {
        this.obsolete = obsolete;
    }

    /**
     * Returns the first order form.
     *
     * @return A form or null.
     */
    public String getOrderForm1() {
        return orderForm1;
    }

    /**
     * Sets the first order form.
     *
     * @param orderForm1 order form 1
     */
    public void setOrderForm1(String orderForm1) {
        this.orderForm1 = orderForm1;
    }

    /**
     * Returns the second order form.
     *
     * @return A form or null.
     */
    public String getOrderForm2() {
        return orderForm2;
    }

    /**
     * Sets the second order form.
     *
     * @param orderForm2 order form 2
     */
    public void setOrderForm2(String orderForm2) {
        this.orderForm2 = orderForm2;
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
     * Returns the siglum footnote string of an atom.
     *
     * @return A footnote string.
     */
    public String getSiglumFootnote() {
        return siglumFootnote;
    }

    /**
     * Sets the siglum footnote string of an atom.
     *
     * @param siglumFootnote a footnote string
     */
    public void setSiglumFootnote(String siglumFootnote) {
        this.siglumFootnote = siglumFootnote;
    }

    /**
     * Returns the text passage in the source text.
     *
     * @return A text passage.
     */
    public String getTextPassage() {
        return textPassage;
    }

    /**
     * Sets the text passage in the source text.
     *
     * @param textPassage a text passage
     */
    public void setTextPassage(String textPassage) {
        this.textPassage = textPassage;
    }

    /**
     * Returns the text passage footnote string of an atom.
     *
     * @return A footnote string.
     */
    public String getTextPassageFootnote() {
        return textPassageFootnote;
    }

    /**
     * Sets the text passage footnote string of an atom.
     *
     * @param textPassageFootnote a footnote string
     */
    public void setTextPassageFootnote(String textPassageFootnote) {
        this.textPassageFootnote = textPassageFootnote;
    }

    /**
     * Returns the alternative dating of an atom.
     *
     * @return A dating object.
     */
    public Dating getAlternativeDating() {
        return alternativeDating;
    }

    /**
     * Sets the alternative dating of an atom.
     *
     * @param alternativeDating a dating object
     */
    public void setAlternativeDating(Dating alternativeDating) {
        this.alternativeDating = alternativeDating;
    }

    /**
     * Returns the article an atom belongs to.
     *
     * @return An article.
     */
    public Article getArticle() {
        return article;
    }

    /**
     * Sets the article an atom belongs to.
     *
     * @param article an article
     */
    public void setArticle(Article article) {
        this.article = article;
    }

    /**
     * Returns the bibliography object of an atom.
     *
     * @return A bibliography datum object.
     */
    public BibliographyDatum getBibliographyDatum() {
        return bibliographyDatum;
    }

    /**
     * Sets the bibliography datum object of an atom.
     *
     * @param bibliographyDatum a bibliography datum object
     */
    public void setBibliographyDatum(BibliographyDatum bibliographyDatum) {
        this.bibliographyDatum = bibliographyDatum;
    }

    /**
     * Returns the dating of an atom.
     *
     * @return A dating object.
     */
    public Dating getDating() {
        return dating;
    }

    /**
     * Sets the dating of an atom.
     *
     * @param dating a dating object
     */
    public void setDating(Dating dating) {
        this.dating = dating;
    }

    /**
     * Returns the diaphasia of an atom.
     *
     * @return A diaphasia object.
     */
    public Diaphasia getDiaphasia() {
        return diaphasia;
    }

    /**
     * Sets the diaphasia of an atom.
     *
     * @param diaphasia a diaphasia object
     */
    public void setDiaphasia(Diaphasia diaphasia) {
        this.diaphasia = diaphasia;
    }

    /**
     * Returns the card of an atom.
     *
     * @return A card.
     */
    public Card getCard() {
        return card;
    }

    /**
     * Sets the card of an atom.
     *
     * @param card a card
     */
    public void setCard(Card card) {
        this.card = card;
    }

    /**
     * Sets the card of an atom.
     *
     * @param card a card
     */
    public void setInventory(Card card) {
        this.card = card;
    }

    /**
     * Returns the grammatical category of an atom.
     *
     * @return A grammatical category.
     */
    public GrammCat getGrammCat() {
        return grammCat;
    }

    /**
     * Sets the grammatical category of an atom.
     *
     * @param grammCat a grammatical category
     */
    public void setGrammCat(GrammCat grammCat) {
        this.grammCat = grammCat;
    }

    /**
     * Returns the language geography object of an atom.
     *
     * @return A language geography object.
     */
    public LangGeo getLangGeo() {
        return langGeo;
    }

    /**
     * Sets the language geography object of an atom.
     *
     * @param langGeo a language geography object
     */
    public void setLangGeo(LangGeo langGeo) {
        this.langGeo = langGeo;
    }

    /**
     * Returns the molecule an atom is attached to.
     *
     * @return A molecule.
     */
    public Molecule getMolecule() {
        return molecule;
    }

    /**
     * Sets the molecule an atom is attached to.
     *
     * @param molecule a molecule
     */
    public void setMolecule(Molecule molecule) {
        this.molecule = molecule;
    }

    /**
     * Returns the sense an atom is attached to.
     *
     * @return A sense.
     */
    public Sense getSense() {
        return sense;
    }

    /**
     * Sets the sense an atom is attached to.
     *
     * @param sense a sense
     */
    public void setSense(Sense sense) {
        this.sense = sense;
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
        if (!(object instanceof Atom))
            return false;

        Atom atom = (Atom) object;
        return Objects.equals(uuid, atom.getUuid());
    }

    /**
     * Returns a hash code value for an atom.
     *
     * @return A hash code value for an atom.
     */
    @Override
    public final int hashCode() {
        return uuid.hashCode();
    }

    /**
     * Returns a string representation of at atom object.
     *
     * @return A string value for an atom.
     */
    @Override
    public String toString() {
        return new StringJoiner(", ", Atom.class.getSimpleName() + "[", "]")
                .add("id=" + id)
                .add("uuid='" + uuid + "'")
                .add("version=" + version)
                .add("atomFootnote='" + atomFootnote + "'")
                .add("form='" + form + "'")
                .add("formFootnote='" + formFootnote + "'")
                .add("grammCatFootnote='" + grammCatFootnote + "'")
                .add("langGeoFootnote='" + langGeoFootnote + "'")
                .add("notes='" + notes + "'")
                .add("obsolete=" + obsolete)
                .add("orderForm1='" + orderForm1 + "'")
                .add("orderForm2='" + orderForm2 + "'")
                .add("selected=" + selected)
                .add("siglumFootnote='" + siglumFootnote + "'")
                .add("textPassage='" + textPassage + "'")
                .add("textPassageFootnote='" + textPassageFootnote + "'")
                .add("alternativeDating=" + alternativeDating)
                .add("article=" + article)
                .add("bibliography=" + bibliographyDatum)
                .add("card=" + card)
                .add("dating=" + dating)
                .add("diaphasia=" + diaphasia)
                .add("grammCat=" + grammCat)
                .add("langGeo=" + langGeo)
                .toString();
    }
}
