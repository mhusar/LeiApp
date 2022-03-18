package leiapp.entity.author;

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
 * Represents an author.
 */
@Entity
@OptimisticLocking(type = OptimisticLockType.VERSION)
@Table(name = "author")
public class Author extends DatedEntity implements Serializable {
    /**
     * ID associated with an author.
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @JsonIgnore
    private Integer id;

    /**
     * A UUID used to distinguish users.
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
     * Comment on the author (only visible for devs).
     */
    @Column(name = "comment")
    private String comment;

    /**
     * First name of a user.
     */
    @Column(name = "first_name", nullable = false)
    private String firstName;

    /**
     * Last name of a user.
     */
    @Column(name = "last_name", nullable = false)
    private String lastName;

    /**
     * date of birth of the author.
     */
    @Column(name = "date_of_birth")
    private String dateOfBirth;

    /**
     * place of birth of the author.
     */
    @Column(name = "place_of_birth")
    private String placeOfBirth;

    /**
     * date of death of the author.
     */
    @Column(name = "date_of_death")
    private String dateOfDeath;

    /**
     * place of death of the author.
     */
    @Column(name = "place_of_death")
    private String placeOfDeath;

    /**
     * link of the author (external source of information).
     */
    @Column(name = "link")
    private String link;

    /**
     * information of the author (added by users or database).
     */
    @Column(name = "information")
    private String information;

    /**
     * sources where we can find the author.
     */
    @Column(name = "sources")
    private String sources;

    /**
     * Boolean that indicates if the author is an author (?).
     */
    @Column(name = "is_author", nullable = false)
    private Boolean isAuthor;

    /**
     * Boolean that indicates if the author is an Editor (s/he adapted a text).
     */
    @Column(name = "is_editor", nullable = false)
    private Boolean isEditor;

    /**
     * Boolean that indicates if the author is an Editor (s/he adapted a text).
     */
    @Column(name = "is_dictionary_author", nullable = false)
    private Boolean isDictionaryAuthor;

    /**
     * Boolean that indicates if the author is an Editor (s/he adapted a text).
     */
    @Column(name = "is_editor_of_records", nullable = false)
    private Boolean isEditorOfRecords;

    /**
     * Boolean that indicates if the author is LEI author.
     */
    @Column(name = "is_lei_author", nullable = false)
    private Boolean isLeiAuthor;

    /**
     * Creates an instance of a user.
     */
    public Author() {
        uuid = UUID.randomUUID().toString();
    }

    /**
     * Returns the firts byname.
     *
     * @return A byname.
     */
    public String getByname1() {
        return byname1;
    }

    /**
     * Sets the first byname.
     *
     * @param byname1 a byname
     */
    public void setByname1(String byname1) {
        this.byname1 = byname1;
    }

    /**
     * Returns the second byname.
     *
     * @return A byname.
     */
    public String getByname2() {
        return byname2;
    }

    /**
     * Sets the second byname.
     *
     * @param byname2 a byname
     */
    public void setByname2(String byname2) {
        this.byname2 = byname2;
    }

    /**
     * Returns the comment on the user.
     *
     * @return comment on the user.
     */
    @SuppressWarnings("unused")
    public String getComment() {
        return comment;
    }

    /**
     * Sets the comment on the user.
     *
     * @param comment comment on the user.
     */
    @SuppressWarnings("unused")
    public void setComment(String comment) {
        this.comment = comment;
    }

    /**
     * Returns the ID associated with a user.
     *
     * @return Primary key of a user.
     */
    public Integer getId() {
        return id;
    }

    /**
     * Sets the ID of a user.
     *
     * @param id the ID of a user
     */
    @SuppressWarnings("unused")
    private void setId(Integer id) {
        this.id = id;
    }

    /**
     * Returns the UUID of a user.
     *
     * @return UUID of a user.
     */
    public String getUuid() {
        return uuid;
    }

    /**
     * Sets the UUID of a user.
     *
     * @param uuid the UUID of a user
     */
    @SuppressWarnings("unused")
    public void setUuid(String uuid) {
        this.uuid = uuid;
    }

    /**
     * Returns the version of a user.
     *
     * @return Version number of a user.
     */
    @SuppressWarnings("unused")
    private Long getVersion() {
        return version;
    }

    /**
     * Sets the version number of a user.
     *
     * @param version version number of a user
     */
    @SuppressWarnings("unused")
    private void setVersion(Long version) {
        this.version = version;
    }

    /**
     * Returns the first name of a user.
     *
     * @return First name of a user.
     */
    @SuppressWarnings("unused")
    public String getFirstName() {
        return firstName;
    }

    /**
     * Sets the first name of a user.
     *
     * @param firstName first name
     */
    @SuppressWarnings("unused")
    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    /**
     * Returns the last name of a user.
     *
     * @return Last name of a user.
     */
    @SuppressWarnings("unused")
    public String getLastName() {
        return lastName;
    }

    /**
     * Sets the last name of a user.
     *
     * @param lastName last name
     */
    @SuppressWarnings("unused")
    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    /**
     * Returns the date of birth of the author.
     *
     * @return date of birth of the user.
     */
    @SuppressWarnings("unused")
    public String getDateOfBirth() {
        return dateOfBirth;
    }

    /**
     * Sets the date of birth of the user.
     *
     * @param date_of_birth date of birth on the user.
     */
    @SuppressWarnings("unused")
    public void setDateOfBirth(String date_of_birth) {
        this.dateOfBirth = date_of_birth;
    }

    /**
     * Returns the date of death of the author.
     *
     * @return date of death of the user.
     */
    @SuppressWarnings("unused")
    public String getPlaceOfBirth() {
        return placeOfBirth;
    }

    /**
     * Sets the place of birth of the user.
     *
     * @param place_of_birth place of birth on the user.
     */
    @SuppressWarnings("unused")
    public void setPlaceOfBirth(String place_of_birth) {
        this.placeOfBirth = place_of_birth;
    }

    /**
     * Returns the place of birth of the author.
     *
     * @return place of birth of the user.
     */
    @SuppressWarnings("unused")
    public String getDateOfDeath() {
        return dateOfDeath;
    }

    /**
     * Sets the place of birth of the user.
     *
     * @param date_of_death place of birth on the user.
     */
    @SuppressWarnings("unused")
    public void setDateOfDeath(String date_of_death) {
        this.dateOfDeath = date_of_death;
    }

    /**
     * Returns the place of death of the author.
     *
     * @return place of death of the user.
     */
    @SuppressWarnings("unused")
    public String getPlaceOfDeath() {
        return placeOfDeath;
    }

    /**
     * Sets the place of birth of the user.
     *
     * @param place_of_death place of birth on the user.
     */
    @SuppressWarnings("unused")
    public void setPlaceOfDeath(String place_of_death) {
        this.placeOfDeath = place_of_death;
    }

    /**
     * Returns the link of the author to external sources.
     *
     * @return link of the author to external sources.
     */
    @SuppressWarnings("unused")
    public String getLink() {
        return link;
    }

    /**
     * Sets the link of the author to external sources.
     *
     * @param link of the author to external sources.
     */
    @SuppressWarnings("unused")
    public void setLink(String link) {
        this.link = link;
    }

    /**
     * Returns the information of the author.
     *
     * @return information of the author.
     */
    @SuppressWarnings("unused")
    public String getInformation() {
        return information;
    }

    /**
     * Sets the information of the author.
     *
     * @param information of the author.
     */
    @SuppressWarnings("unused")
    public void setInformation(String information) {
        this.information = information;
    }

    /**
     * Returns the sources of the author.
     *
     * @return sources of the author.
     */
    @SuppressWarnings("unused")
    public String getSources() {
        return sources;
    }

    /**
     * Sets the sources of the author.
     *
     * @param sources of the author.
     */
    @SuppressWarnings("unused")
    public void setSources(String sources) {
        this.sources = sources;
    }

    /**
     * Returns the is_author boolean.
     *
     * @return is_author of the author.
     */
    @SuppressWarnings("unused")
    public Boolean getIsAuthor() {
        return isAuthor;
    }

    /**
     * Sets the isAuthor of the author.
     *
     * @param isAuthor of the author.
     */
    @SuppressWarnings("unused")
    public void setIsAuthor(Boolean isAuthor) {
        this.isAuthor = isAuthor;
    }

    /**
     * Returns the is_editor boolean.
     *
     * @return is_editor of the author.
     */
    @SuppressWarnings("unused")
    public Boolean getIsEditor() {
        return isEditor;
    }

    /**
     * Sets the isEditor of the author.
     *
     * @param isEditor of the author.
     */
    @SuppressWarnings("unused")
    public void setIsEditor(Boolean isEditor) {
        this.isEditor = isEditor;
    }

    /**
     * Returns the is_dictionary_author boolean.
     *
     * @return is_dictionary_author of the author.
     */
    @SuppressWarnings("unused")
    public Boolean getIsDictionaryAuthor() {
        return isDictionaryAuthor;
    }

    /**
     * Sets the is_dictionary_author of the author.
     *
     * @param is_dictionary_author of the author.
     */
    @SuppressWarnings("unused")
    public void setIsDictionaryAuthor(Boolean is_dictionary_author) {
        this.isDictionaryAuthor = is_dictionary_author;
    }

    /**
     * Returns the is_editor_of_records boolean.
     *
     * @return is_editor_of_records of the author.
     */
    @SuppressWarnings("unused")
    public Boolean getIsEditorOfRecords() {
        return isEditorOfRecords;
    }

    /**
     * Sets the is_editor_of_records of the author.
     *
     * @param is_editor_of_records of the author.
     */
    @SuppressWarnings("unused")
    public void setIsEditorOfRecords(Boolean is_editor_of_records) {this.isEditorOfRecords = is_editor_of_records; }

    /**
     * Returns the is_lei_author boolean.
     *
     * @return is_lei_author of the author.
     */
    @SuppressWarnings("unused")
    public Boolean getIsLeiAuthor() {
        return isLeiAuthor;
    }

    /**
     * Sets the is_lei_author of the author.
     *
     * @param is_lei_author of the author.
     */
    @SuppressWarnings("unused")
    public void setIsLeiAuthor(Boolean is_lei_author) {this.isLeiAuthor = is_lei_author; }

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
                .add("firstName='" + firstName + "'")
                .add("lastName='" + lastName + "'")
                .add("dateOfBirth='" + dateOfBirth + "'")
                .add("placeOfBirth='" + placeOfBirth + "'")
                .add("dateOfBirth='" + dateOfDeath + "'")
                .add("placeOfDeath='" + placeOfDeath + "'")
                .add("link='" + link + "'")
                .add("information='" + information + "'")
                .add("sources='" + sources)
                .add("isAuthor=" + isAuthor)
                .add("isEditor=" + isEditor)
                .add("isDictionaryAuthor=" + isDictionaryAuthor)
                .add("isEditorOfRecords=" + isEditorOfRecords)
                .add("isLeiAuthor=" + isLeiAuthor)
                .toString();
    }
}
