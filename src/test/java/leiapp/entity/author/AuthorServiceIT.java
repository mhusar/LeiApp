package leiapp.entity.author;

import leiapp.entity.author.authorname.AuthorName;
import leiapp.test.TestCase;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;

import javax.persistence.*;
import javax.validation.ConstraintViolationException;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

/**
 * Integration tests for class AuthorService.
 */
public class AuthorServiceIT extends TestCase {
    /**
     * Executed after each test.
     */
    @AfterEach
    public void cleanup() {
        AuthorService authorService = new AuthorService();
        authorService.getAll().forEach(authorService::remove);
    }

    /**
     * Creates an Author object.
     *
     * @param firstName first Name
     * @param lastName  last Name
     * @return An Author object.
     */
    private static Author createAuthor(String firstName, String lastName, String label) {
        Author author = new Author();

        author.setFirstName(firstName);
        author.setLastName(lastName);
        author.setLabel(label);
        author.setIsAuthor(Boolean.FALSE);
        author.setIsDictionaryAuthor(Boolean.FALSE);
        author.setIsLeiAuthor(Boolean.FALSE);
        author.setIsEditor(Boolean.FALSE);
        author.setIsEditorOfRecords(Boolean.FALSE);

        return author;
    }

    /**
     * A method source for Author objects with non-allowed properties.
     *
     * @return A stream of Author objects.
     */
    // TODO: Fix this.
    static Stream<Author> authorMethodSource() {
        Author author1 = createAuthor(null, null, "John Doe");

        return Stream.of(author1);
    }

    /**
     * Tests method batchPersist(List).
     *
     * @see leiapp.entity.author.AuthorService#batchPersist(List)
     */
    @Test
    public void testBatchPersist() {
        AuthorService authorService = new AuthorService();
        List<Author> authors = new ArrayList<>();
        int numberOfAuthors = 50;

        for (int i = 0; i < numberOfAuthors; i++) {
            authors.add(createAuthor("John", "Doe", "John Doe (" + i + ")" ));
        }

        assertDoesNotThrow(() -> authorService.batchPersist(authors));
    }

    /**
     * Tests method batchPersist(List) for the appearance of a PersistenceException.
     *
     * @see leiapp.entity.author.AuthorService#batchPersist(List) 
     */
    @Test
    public void testBatchPersistPersistenceException() {
        AuthorService authorService = new AuthorService();
        List<Author> authors = new ArrayList<>();
        int numberOfAuthors = 50;

        for (int i = 0; i < numberOfAuthors; i++) {
            authors.add(createAuthor("John", "Doe", "John Doe (" + i + ")" ));
        }

        authorService.persist(authors.get(25));

        loggingOff();

        try {
            assertThrows(PersistenceException.class, () -> authorService.batchPersist(authors));
        } catch (Exception ignored) {
        }

        loggingOn();
    }

    /**
     * Tests method find(Integer).
     *
     * @see leiapp.entity.author.AuthorService#find(Integer)
     */
    @Test
    public void testFind() {
        AuthorService authorService = new AuthorService();
        Author author = createAuthor("John", "Doe", "John Doe");

        authorService.persist(author);
        assertEquals(author, authorService.find(author.getId()));
        assertNull(authorService.find(-1));
    }

    /**
     * Tests method find().
     *
     * @see leiapp.entity.author.AuthorService#find(Integer)
     */
    @Test
    public void testFind2() {
        AuthorService spyAuthorService = spy(new AuthorService());
        Author author = createAuthor("John", "Doe", "John Doe");
        EntityManager spyEntityManager = spy(spyAuthorService.getEntityManager());

        spyAuthorService.persist(author);
        // will throw IllegalArgumentException
        doThrow(IllegalArgumentException.class).when(spyEntityManager).find(eq(Author.class), anyInt());
        when(spyAuthorService.getEntityManager()).thenReturn(spyEntityManager);
        assertThrows(IllegalArgumentException.class, () -> spyAuthorService.find(author.getId()));
    }

    /**
     * Tests method getAll().
     *
     * @see leiapp.entity.author.AuthorService#getAll()
     */
    @Test
    public void testGetAll() {
        AuthorService authorService = new AuthorService();
        Author author1 = createAuthor("John", "Doe", "John Doe");
        Author author2 = createAuthor("Jane", "Doe", "Jane Doe");

        assertEquals(0, authorService.getAll().size());
        authorService.persist(author1);
        assertEquals(1, authorService.getAll().size());
        authorService.persist(author2);
        assertEquals(2, authorService.getAll().size());
    }

    /**
     * Tests method getAll().
     *
     * @see leiapp.entity.author.AuthorService#getAll()
     */
    @Test
    public void testGetAll2() {
        AuthorService spyAuthorService = spy(new AuthorService());
        EntityManager spyEntityManager = spy(spyAuthorService.getEntityManager());

        // will throw IllegalArgumentException
        doThrow(IllegalArgumentException.class).when(spyEntityManager).createQuery(anyString(), eq(Author.class));
        when(spyAuthorService.getEntityManager()).thenReturn(spyEntityManager);
        assertThrows(IllegalArgumentException.class, spyAuthorService::getAll);
    }

    /**
     * Tests method initialize(Integer).
     *
     * @see leiapp.entity.author.AuthorService#initialize(Integer)
     */
    @Test
    public void testInitialize() {
        AuthorService authorService = new AuthorService();
        Author author = createAuthor("John", "Doe", "John Doe");
        AuthorName authorName = new AuthorName();

        authorName.setFirstName("Johnny");
        authorName.setLastName("Doe");
        author.getAuthorNames().add(authorName);
        authorName.setAuthor(author);
        authorService.persist(author);

        Author initializedAuthor = authorService.initialize(author.getId());

        assertEquals(author.getId(), initializedAuthor.getId());
        assertEquals(author.getAuthorNames().size(), initializedAuthor.getAuthorNames().size());
    }

    /**
     * Tests method isTransient(Author).
     *
     * @see leiapp.entity.author.AuthorService#isTransient(Author)
     */
    @Test
    public void testIsTransient() {
        AuthorService authorService = new AuthorService();
        Author author1 = new Author();
        Author author2 = createAuthor("John", "Doe", "John Doe");

        assertTrue(authorService.isTransient(author1));
        authorService.persist(author2);
        assertFalse(authorService.isTransient(author2));
    }

    /**
     * Tests method merge(Author).
     *
     * @param author an author object
     * @see leiapp.entity.author.AuthorService#merge(Author)
     */
    @MethodSource("authorMethodSource")
    @ParameterizedTest
    public void testMerge(Author author) {
        AuthorService authorService = new AuthorService();
        Author johnDoe = createAuthor("John", "Doe", "John Doe");

        assertNull(johnDoe.getId());
        authorService.persist(johnDoe);

        Author mergedJohnDoe = authorService.merge(johnDoe);

        assertEquals(johnDoe.getId(), mergedJohnDoe.getId());
        authorService.remove(mergedJohnDoe);
        loggingOff();

        try {
            assertThrows(IllegalArgumentException.class, () -> authorService.merge(mergedJohnDoe));
            assertThrows(IllegalArgumentException.class, () -> authorService.merge(author));
            assertNull(authorService.merge(author));
        } catch (Exception ignored) {
        }

        loggingOn();
    }

    /**
     * Tests method merge(Author) for the appearance of a OptimisticLockException.
     *
     * @see leiapp.entity.author.AuthorService#merge(Author)
     */
    @Test
    public void testMergeOptimisticLockException() {
        AuthorService authorService = new AuthorService();
        Author author = createAuthor("John", "Doe", "John Doe");

        authorService.persist(author);
        loggingOff();

        try {
            author.setFirstName("John 2");
            assertDoesNotThrow(() -> authorService.merge(author));
            author.setFirstName("John 3");

            assertThrows(OptimisticLockException.class, () -> authorService.merge(author));
        } catch (Exception ignored) {
        }

        loggingOn();
    }

    /**
     * Tests method persist(Author).
     *
     * @param author an author object
     * @see leiapp.entity.author.AuthorService#persist(Author)
     */
    @MethodSource("authorMethodSource")
    @ParameterizedTest
    public void testPersist(Author author) {
        AuthorService authorService = new AuthorService();
        Author johnDoe = createAuthor("John", "Doe", "John Doe");
        authorService.persist(johnDoe);

        assertNotNull(johnDoe.getId());
        assertNotNull(johnDoe.getCreated());
        assertNotNull(johnDoe.getModified());

        loggingOff();

        try {
            System.err.println(author);
            assertThrows(ConstraintViolationException.class, () -> authorService.persist(author));
        } catch (Exception ignored) {
        }

        loggingOn();
    }

    /**
     * Tests method persist(Author) for the appearance of a PersistenceException.
     *
     * @see leiapp.entity.author.AuthorService#persist(Author)
     */
    @Test
    public void testPersistPersistenceException() {
        AuthorService authorService = new AuthorService();
        Author author = createAuthor("John", "Doe", "John Doe");

        authorService.persist(author);
        loggingOff();

        try {
            assertThrows(PersistenceException.class, () -> authorService.persist(author));
        } catch (Exception ignored) {
        }

        loggingOn();
    }

    /**
     * Tests method refresh(Author).
     *
     * @see leiapp.entity.author.AuthorService#refresh(Author)
     */
    @Test
    public void testRefresh() {
        AuthorService authorService = new AuthorService();
        Author author = createAuthor("John", "Doe", "John Doe");

        loggingOff();
        try {
            assertThrows(IllegalArgumentException.class, () -> authorService.refresh(author));
        } catch (Exception ignored) {
        }
        loggingOn();

        authorService.persist(author);
        assertDoesNotThrow(() -> authorService.refresh(author));
        authorService.remove(author);

        loggingOff();
        try {
            assertThrows(IllegalArgumentException.class, () -> authorService.refresh(author));
        } catch (Exception ignored) {
        }
        loggingOn();
    }

    /**
     * Tests method remove(Author).
     *
     * @see leiapp.entity.author.AuthorService#remove(Author)
     */
    @Test
    public void testRemove() {
        AuthorService authorService = new AuthorService();
        Author author = createAuthor("John", "Doe", "John Doe");

        loggingOff();
        try {
            assertThrows(IllegalArgumentException.class, () -> authorService.remove(author));
        } catch (Exception ignored) {
        }
        loggingOn();

        authorService.persist(author);
        assertDoesNotThrow(() -> authorService.remove(author));

        loggingOff();
        try {
            assertThrows(IllegalArgumentException.class, () -> authorService.remove(author));
        } catch (Exception ignored) {
        }
        loggingOn();
    }

    /**
     * Tests getters and setters before/after persisting data.
     */
    @Test
    public void testGettersAndSetters() {
        AuthorService authorService = new AuthorService();
        Author author = new Author();

        author.setByname1("Johnny");
        author.setByname2("Jigsaw");
        author.setComment("No comment");
        author.setDateOfBirth("1.1.1970");
        author.setDateOfDeath(null);
        author.setFirstName("John");
        author.setInformation("No information");
        author.setLabel("John Doe");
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

        authorService.persist(author);
        Author databaseAuthor = authorService.find(author.getId());

        assertEquals("Johnny", databaseAuthor.getByname1());
        assertEquals("Johnny", databaseAuthor.getByname1());
        assertEquals("Jigsaw", databaseAuthor.getByname2());
        assertEquals("No comment", databaseAuthor.getComment());
        assertEquals("1.1.1970", databaseAuthor.getDateOfBirth());
        assertNull(databaseAuthor.getDateOfDeath());
        assertEquals("John", databaseAuthor.getFirstName());
        assertEquals("No information", databaseAuthor.getInformation());
        assertEquals("John Doe", databaseAuthor.getLabel());
        assertEquals("Doe", databaseAuthor.getLastName());
        assertEquals("https://www.google.com", databaseAuthor.getLink());
        assertEquals("Berlin", databaseAuthor.getPlaceOfBirth());
        assertEquals("Berlin", databaseAuthor.getPlaceOfDeath());
        assertEquals("Wikipedia", databaseAuthor.getSources());
        assertEquals(Boolean.TRUE, databaseAuthor.getIsAuthor());
        assertEquals(Boolean.FALSE, databaseAuthor.getIsDictionaryAuthor());
        assertEquals(Boolean.FALSE, databaseAuthor.getIsEditor());
        assertEquals(Boolean.FALSE, databaseAuthor.getIsEditorOfRecords());
        assertEquals(Boolean.TRUE, databaseAuthor.getIsLeiAuthor());
    }
}
