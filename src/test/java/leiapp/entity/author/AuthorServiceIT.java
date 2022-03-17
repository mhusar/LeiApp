package leiapp.entity.author;

import leiapp.test.TestCase;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;

import javax.persistence.*;
import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

/**
 * Integration tests for class AuthorService.
 */
public class AuthorServiceIT extends TestCase {
    /**
     * The entity manager factory.
     */
    private static final EntityManagerFactory entityManagerFactory = Persistence.
            createEntityManagerFactory("persistence-test-unit");

    /**
     * Extended AuthorService class to use a different EntityManagerFactory.
     */
    private static class AuthorService extends leiapp.entity.author.AuthorService {
        /**
         * {@inheritDoc}
         */
        @Override
        public EntityManager getEntityManager() {
            return entityManagerFactory.createEntityManager();
        }
    }

    /***
     * Executed after all tests.
     */
    @AfterAll
    public static void teardown() {
        entityManagerFactory.close();
    }

    /**
     * Executed after each test.
     */
    @AfterEach
    public void cleanup() {
        EntityManager entityManager = entityManagerFactory.createEntityManager();
        EntityTransaction transaction = entityManager.getTransaction();

        transaction.begin();
        entityManager.createQuery("DELETE FROM Author").executeUpdate();
        transaction.commit();
        entityManager.close();
    }

    /**
     * Creates an Author object.
     *
     * @param firstName first Name
     * @param fullName  full Name
     * @param lastName  last Name
     * @return An Author object.
     */
    private static Author createAuthor(String firstName, String fullName, String lastName) {
        Author author = new Author();

        author.setFirstName(firstName);
        author.setFullName(fullName);
        author.setLastName(lastName);

        return author;
    }

    /**
     * A method source for Author objects with non-allowed properties.
     *
     * @return A stream of Author objects.
     */
    static Stream<Author> authorMethodSource() {
        Author author1 = createAuthor(null, "John Doe", "Doe");
        Author author2 = createAuthor("John", null, "Doe");
        Author author3 = createAuthor("John", "John Doe", null);
        Author author4 = createAuthor("John", "John Doe", "Doe");

        author4.setUuid(null);
        return Stream.of(author1, author2, author3);
    }

    /**
     * Tests method find(Integer).
     *
     * @see leiapp.entity.author.AuthorService#find(Integer)
     */
    @Test
    public void testFind() {
        AuthorService authorService = new AuthorService();
        Author author = createAuthor("John", "John Doe", "Doe");

        authorService.persist(author);
        assertEquals(authorService.find(author.getId()), author);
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
        Author author = createAuthor("John", "John Doe", "Doe");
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
        Author author1 = createAuthor("John", "John Doe", "Doe");
        Author author2 = createAuthor("Jane", "Jane Doe", "Doe");

        assertEquals(authorService.getAll().size(), 0);
        authorService.persist(author1);
        assertEquals(authorService.getAll().size(), 1);
        authorService.persist(author2);
        assertEquals(authorService.getAll().size(), 2);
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
     * Tests method isTransient(Author).
     *
     * @see leiapp.entity.author.AuthorService#isTransient(Author)
     */
    @Test
    public void testIsTransient() {
        AuthorService authorService = new AuthorService();
        Author author1 = new Author();
        Author author2 = createAuthor("John", "John Doe", "Doe");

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
        Author johnDoe = createAuthor("John", "John Doe", "Doe");

        assertNull(johnDoe.getId());
        authorService.persist(johnDoe);

        Author mergedJohnDoe = authorService.merge(johnDoe);

        assertEquals(mergedJohnDoe.getId(), johnDoe.getId());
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
        Author author = createAuthor("John", "John Doe", "Doe");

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
        Author johnDoe = createAuthor("John", "John Doe", "Doe");
        authorService.persist(johnDoe);

        assertNotNull(johnDoe.getId());
        assertNotNull(johnDoe.getCreated());
        assertNotNull(johnDoe.getModified());
        loggingOff();

        try {
            assertThrows(PersistenceException.class, () -> authorService.persist(author));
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
        Author author = createAuthor("John", "John Doe", "Doe");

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
        Author author = createAuthor("John", "John Doe", "Doe");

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
        Author author = createAuthor("John", "John Doe", "Doe");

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
}
