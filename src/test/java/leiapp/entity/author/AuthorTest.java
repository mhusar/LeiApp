package leiapp.entity.author;

import leiapp.entity.author.authorname.AuthorName;
import nl.jqno.equalsverifier.EqualsVerifier;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

/**
 * Tests for class Author.
 */
public class AuthorTest {
    /**
     * Tests equals and hashCode contract.
     */
    @Test
    public void testEqualsAndHashCodeContract() {
        AuthorName authorName1 = new AuthorName();
        AuthorName authorName2 = new AuthorName();

        authorName1.setFirstName("John Doe");
        authorName1.setLastName("John Doe");

        EqualsVerifier.forClass(Author.class).withNonnullFields("uuid")
                .withPrefabValues(AuthorName.class, authorName1, authorName2)
                .verify();
    }

    /**
     * Tests getters and setters.
     */
    @Test
    public void testGettersAndSetters() {
        Author author = new Author();

        author.setId(1);
        author.setUuid("5945c961-e74d-478f-8afe-da53cf4189e3");
        author.setVersion(0L);

        author.setByname1("Johnny");
        author.setByname2("Jigsaw");
        author.setComment("No comment");
        author.setDateOfBirth("1.1.1970");
        author.setDateOfDeath(null);
        author.setFirstName("John");
        author.setInformation("No information");
        author.setLastName("Doe");
        author.setLink("https://www.google.com");
        author.setPlaceOfBirth("Berlin");
        author.setPlaceOfDeath("Berlin");
        author.setSources("Wikipedia");
        author.setIsAuthor(Boolean.TRUE);
        author.setIsDictionaryAuthor(Boolean.FALSE);
        author.setIsEditor(Boolean.FALSE);
        author.setIsEditorOfRecords(Boolean.FALSE);
        author.setIsLeiAuthor(Boolean.TRUE);

        assertEquals(1, author.getId());
        assertEquals("5945c961-e74d-478f-8afe-da53cf4189e3", author.getUuid());
        assertEquals(0L, author.getVersion());

        assertEquals("Johnny", author.getByname1());
        assertEquals("Johnny", author.getByname1());
        assertEquals("Jigsaw", author.getByname2());
        assertEquals("No comment", author.getComment());
        assertEquals("1.1.1970", author.getDateOfBirth());
        assertNull(author.getDateOfDeath());
        assertEquals("John", author.getFirstName());
        assertEquals("No information", author.getInformation());
        assertEquals("Doe", author.getLastName());
        assertEquals("https://www.google.com", author.getLink());
        assertEquals("Berlin", author.getPlaceOfBirth());
        assertEquals("Berlin", author.getPlaceOfDeath());
        assertEquals("Wikipedia", author.getSources());
        assertEquals(Boolean.TRUE, author.getIsAuthor());
        assertEquals(Boolean.FALSE, author.getIsDictionaryAuthor());
        assertEquals(Boolean.FALSE, author.getIsEditor());
        assertEquals(Boolean.FALSE, author.getIsEditorOfRecords());
        assertEquals(Boolean.TRUE, author.getIsLeiAuthor());
    }
}
