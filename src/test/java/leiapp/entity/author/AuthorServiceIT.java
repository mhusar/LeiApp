package leiapp.entity.author;

import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Integration tests for class AuthorService.
 */
public class AuthorServiceIT {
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
     * Tests method isTransient(Author).
     * 
     * @see leiapp.entity.author.AuthorService#isTransient(Author) 
     */
    @Test
    public void testIsTransient() {
        AuthorService authorService = new AuthorService();
        Author author1 = new Author();
        Author author2 = new Author();

        author2.setFirstName("John");
        author2.setFullName("John Doe");
        author2.setLastName("Doe");

        assertTrue(authorService.isTransient(author1));
        authorService.persist(author2);
        assertFalse(authorService.isTransient(author2));
    }
}
