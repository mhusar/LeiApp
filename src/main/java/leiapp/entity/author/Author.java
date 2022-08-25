package leiapp.entity.author;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonIgnore;
import leiapp.data.DatedEntity;
import leiapp.entity.author.authorname.AuthorName;
import leiapp.entity.author.constraint.AuthorConstraint;
import org.hibernate.annotations.NaturalId;
import org.hibernate.annotations.OptimisticLockType;
import org.hibernate.annotations.OptimisticLocking;

import javax.persistence.*;
import java.io.Serializable;
import java.util.*;

/**
 * Represents an author.
 */
@AuthorConstraint
@Entity
@OptimisticLocking(type = OptimisticLockType.VERSION)
@Table(name = "author")
public class Author extends DatedEntity implements Serializable {
    /**
     * ID associated with an author.
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    /**
     * A UUID used to distinguish authors.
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
     * First byname.
     */
    @Column(name = "byname_1")
    private String byname1;

    /**
     * Second byname.
     */
    @Column(name = "byname_2")
    private String byname2;

    /**
     * Comment on an author.
     */
    @Column(name = "comment", length = 1000)
    private String comment;

    /**
     * Date of birth of an author.
     */
    @Column(name = "date_of_birth")
    private String dateOfBirth;

    /**
     * Date of death of an author.
     */
    @Column(name = "date_of_death")
    private String dateOfDeath;

    /**
     * First name of an author.
     */
    @Column(name = "first_name")
    private String firstName;

    /**
     * Information on an author.
     */
    @Column(name = "information", length = 1000)
    private String information;

    /**
     * Indicates if an author is an author.
     */
    @Column(name = "is_author", nullable = false)
    private Boolean isAuthor;

    /**
     * Indicates if an author is a dictionary author.
     */
    @Column(name = "is_dictionary_author", nullable = false)
    private Boolean isDictionaryAuthor;

    /**
     * Indicates if an author is an editor.
     */
    @Column(name = "is_editor", nullable = false)
    private Boolean isEditor;

    /**
     * Indicates if an author is an editor of records.
     */
    @Column(name = "is_editor_of_records", nullable = false)
    private Boolean isEditorOfRecords;

    /**
     * Indicates if an author is a LEI author.
     */
    @Column(name = "is_lei_author", nullable = false)
    private Boolean isLeiAuthor;

    /**
     * Label for an author.
     */
    @Column(name = "label", nullable = false, unique = true)
    private String label;

    /**
     * Last name of an author.
     */
    @Column(name = "last_name")
    private String lastName;

    /**
     * Link to external source of information.
     */
    @Column(name = "link")
    private String link;

    /**
     * Place of birth of an author.
     */
    @Column(name = "place_of_birth")
    private String placeOfBirth;

    /**
     * Place of death of an author.
     */
    @Column(name = "place_of_death")
    private String placeOfDeath;

    /**
     * A field used to mark authors as selected.
     */
    @Transient
    private boolean selected;

    /**
     * Sources where information about an author were found.
     */
    @Column(name = "sources")
    private String sources;

    /**
     * Alternative names of an author.
     */
    @JsonFormat(with = JsonFormat.Feature.ACCEPT_SINGLE_VALUE_AS_ARRAY)
    @OneToMany(cascade = CascadeType.ALL, fetch = FetchType.LAZY, mappedBy = "author", orphanRemoval = true)
    @OrderBy("first_name, last_name")
    private final List<AuthorName> authorNames = new ArrayList<>();

    /**
     * Creates an instance of an author.
     */
    public Author() {
        uuid = UUID.randomUUID().toString();
    }

    /**
     * Returns the ID associated with an author.
     *
     * @return Primary key of an author.
     */
    public Integer getId() {
        return id;
    }

    /**
     * Sets the ID of an author.
     *
     * @param id ID of an author
     */
    @SuppressWarnings({"unused", "SameParameterValue"})
    void setId(Integer id) {
        this.id = id;
    }

    /**
     * Returns the UUID of an author.
     *
     * @return UUID of an author.
     */
    public String getUuid() {
        return uuid;
    }

    /**
     * Sets the UUID of an author.
     *
     * @param uuid the UUID of an author
     */
    @SuppressWarnings("unused")
    public void setUuid(String uuid) {
        this.uuid = uuid;
    }

    /**
     * Returns the version of an author.
     *
     * @return Version number of an author.
     */
    @SuppressWarnings("unused")
    Long getVersion() {
        return version;
    }

    /**
     * Sets the version number of an author.
     *
     * @param version version number of an author
     */
    @SuppressWarnings({"unused", "SameParameterValue"})
    void setVersion(Long version) {
        this.version = version;
    }

    /**
     * Returns the first byname.
     *
     * @return A byname.
     */
    @SuppressWarnings("unused")
    public String getByname1() {
        return byname1;
    }

    /**
     * Sets the first byname.
     *
     * @param byname1 a byname
     */
    @SuppressWarnings("unused")
    public void setByname1(String byname1) {
        this.byname1 = byname1;
    }

    /**
     * Returns the second byname.
     *
     * @return A byname.
     */
    @SuppressWarnings("unused")
    public String getByname2() {
        return byname2;
    }

    /**
     * Sets the second byname.
     *
     * @param byname2 a byname
     */
    @SuppressWarnings("unused")
    public void setByname2(String byname2) {
        this.byname2 = byname2;
    }

    /**
     * Returns the comment on an author.
     *
     * @return Comment on an author.
     */
    @SuppressWarnings("unused")
    public String getComment() {
        return comment;
    }

    /**
     * Sets the comment on an author.
     *
     * @param comment comment on an author
     */
    @SuppressWarnings("unused")
    public void setComment(String comment) {
        this.comment = comment;
    }

    /**
     * Returns the date of birth of an author.
     *
     * @return Date of birth of an author.
     */
    @SuppressWarnings("unused")
    public String getDateOfBirth() {
        return dateOfBirth;
    }

    /**
     * Sets the date of birth of an author.
     *
     * @param dateOfBirth date of birth on an author
     */
    @SuppressWarnings("unused")
    public void setDateOfBirth(String dateOfBirth) {
        this.dateOfBirth = dateOfBirth;
    }

    /**
     * Returns the place of birth of an author.
     *
     * @return Place of birth of an author.
     */
    @SuppressWarnings("unused")
    public String getDateOfDeath() {
        return dateOfDeath;
    }

    /**
     * Sets the place of birth of an author.
     *
     * @param dateOfDeath date of death on an author
     */
    @SuppressWarnings("unused")
    public void setDateOfDeath(String dateOfDeath) {
        this.dateOfDeath = dateOfDeath;
    }

    /**
     * Returns the first name of an author.
     *
     * @return First name of an author.
     */
    @SuppressWarnings("unused")
    public String getFirstName() {
        return firstName;
    }

    /**
     * Sets the first name of an author.
     *
     * @param firstName first name
     */
    @SuppressWarnings("unused")
    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    /**
     * Returns the information about an author.
     *
     * @return Information about an author.
     */
    @SuppressWarnings("unused")
    public String getInformation() {
        return information;
    }

    /**
     * Sets the information about an author.
     *
     * @param information information about an author
     */
    @SuppressWarnings("unused")
    public void setInformation(String information) {
        this.information = information;
    }

    /**
     * Determines whether an author is an author.
     *
     * @return True or false.
     */
    @SuppressWarnings("unused")
    public Boolean getIsAuthor() {
        return isAuthor;
    }

    /**
     * Sets whether an author is an author.
     *
     * @param isAuthor of an author.
     */
    @SuppressWarnings("unused")
    public void setIsAuthor(Boolean isAuthor) {
        this.isAuthor = isAuthor;
    }

    /**
     * Determines whether an author is a dictionary author.
     *
     * @return True or false.
     */
    @SuppressWarnings("unused")
    public Boolean getIsDictionaryAuthor() {
        return isDictionaryAuthor;
    }

    /**
     * Sets whether an author is a dictionary author.
     *
     * @param isDictionaryAuthor of an author.
     */
    @SuppressWarnings("unused")
    public void setIsDictionaryAuthor(Boolean isDictionaryAuthor) {
        this.isDictionaryAuthor = isDictionaryAuthor;
    }

    /**
     * Determines whether an author is an editor.
     *
     * @return True if an author is an editor, false otherwise.
     */
    @SuppressWarnings("unused")
    public Boolean getIsEditor() {
        return isEditor;
    }

    /**
     * Sets whether an author is an editor.
     *
     * @param isEditor indicates if an author is an editor
     */
    @SuppressWarnings("unused")
    public void setIsEditor(Boolean isEditor) {
        this.isEditor = isEditor;
    }

    /**
     * Determines whether an author is an editor of records.
     *
     * @return True if an author is an editor of records, false otherwise.
     */
    @SuppressWarnings("unused")
    public Boolean getIsEditorOfRecords() {
        return isEditorOfRecords;
    }

    /**
     * Sets whether an author is an editor of records.
     *
     * @param isEditorOfRecords indicates if an author is an editor of records
     */
    @SuppressWarnings("unused")
    public void setIsEditorOfRecords(Boolean isEditorOfRecords) {
        this.isEditorOfRecords = isEditorOfRecords;
    }

    /**
     * Determines whether an author is a LEI author.
     *
     * @return True if n author is a LEI author, false otherwise.
     */
    @SuppressWarnings("unused")
    public Boolean getIsLeiAuthor() {
        return isLeiAuthor;
    }

    /**
     * Sets whether an author is a LEI author.
     *
     * @param isLeiAuthor indicates if an author is a LEI author
     */
    @SuppressWarnings("unused")
    public void setIsLeiAuthor(Boolean isLeiAuthor) {
        this.isLeiAuthor = isLeiAuthor;
    }

    /**
     * Returns the label for an author.
     *
     * @return A label.
     */
    @SuppressWarnings("unused")
    public String getLabel() {
        return label;
    }

    /**
     * Sets the label for an author.
     *
     * @param label a label
     */
    @SuppressWarnings("unused")
    public void setLabel(String label) {
        this.label = label;
    }

    /**
     * Returns the last name of an author.
     *
     * @return Last name of an author.
     */
    @SuppressWarnings("unused")
    public String getLastName() {
        return lastName;
    }

    /**
     * Sets the last name of an author.
     *
     * @param lastName last name
     */
    @SuppressWarnings("unused")
    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    /**
     * Returns a link to external sources.
     *
     * @return link to external sources.
     */
    @SuppressWarnings("unused")
    public String getLink() {
        return link;
    }

    /**
     * Sets a link to external sources.
     *
     * @param link link to external sources.
     */
    @SuppressWarnings("unused")
    public void setLink(String link) {
        this.link = link;
    }

    /**
     * Returns the date of death of an author.
     *
     * @return Date of death of an author.
     */
    @SuppressWarnings("unused")
    public String getPlaceOfBirth() {
        return placeOfBirth;
    }

    /**
     * Sets the place of birth of an author.
     *
     * @param placeOfBirth place of birth on an author
     */
    @SuppressWarnings("unused")
    public void setPlaceOfBirth(String placeOfBirth) {
        this.placeOfBirth = placeOfBirth;
    }

    /**
     * Returns the place of death of an author.
     *
     * @return Place of death of an author.
     */
    @SuppressWarnings("unused")
    public String getPlaceOfDeath() {
        return placeOfDeath;
    }

    /**
     * Sets the place of birth of an author.
     *
     * @param placeOfDeath place of birth on an author
     */
    @SuppressWarnings("unused")
    public void setPlaceOfDeath(String placeOfDeath) {
        this.placeOfDeath = placeOfDeath;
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
     * Returns sources where information about an author were found.
     *
     * @return sources about an author
     */
    @SuppressWarnings("unused")
    public String getSources() {
        return sources;
    }

    /**
     * Sets sources where information about an author were found.
     *
     * @param sources sources about an author
     */
    @SuppressWarnings("unused")
    public void setSources(String sources) {
        this.sources = sources;
    }

    /**
     * Returns alternative names of an author.
     */
    public List<AuthorName> getAuthorNames() {
        return authorNames;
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
        if (!(object instanceof Author))
            return false;

        Author author = (Author) object;
        return Objects.equals(uuid, author.getUuid());
    }

    /**
     * Returns a hash code value for an author.
     *
     * @return A hash code value for an author.
     */
    @Override
    public final int hashCode() {
        return uuid.hashCode();
    }

    /**
     * Returns a string representation of an Author object.
     *
     * @return A string value for an author.
     */
    @Override
    public String toString() {
        return new StringJoiner(", ", Author.class.getSimpleName() + "[", "]")
                .add("id=" + id)
                .add("uuid='" + uuid + "'")
                .add("version=" + version)
                .add("byname1='" + byname1 + "'")
                .add("byname2='" + byname2 + "'")
                .add("comment='" + comment + "'")
                .add("dateOfBirth='" + dateOfBirth + "'")
                .add("dateOfDeath='" + dateOfDeath + "'")
                .add("firstName='" + firstName + "'")
                .add("information='" + information + "'")
                .add("isAuthor=" + isAuthor)
                .add("isDictionaryAuthor=" + isDictionaryAuthor)
                .add("isEditor=" + isEditor)
                .add("isEditorOfRecords=" + isEditorOfRecords)
                .add("isLeiAuthor=" + isLeiAuthor)
                .add("label='" + label + "'")
                .add("lastName='" + lastName + "'")
                .add("link='" + link + "'")
                .add("placeOfBirth='" + placeOfBirth + "'")
                .add("placeOfDeath='" + placeOfDeath + "'")
                .add("sources='" + sources + "'")
                .toString();
    }
}
