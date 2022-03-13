package leiapp.entity.author;

import org.junit.jupiter.api.Test;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;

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

    /**
     * Tests method isTransient(Author).
     * 
     * @see leiapp.entity.author.AuthorService#isTransient(Author) 
     */
    @Test
    public void testIsTransient() {
        assertTrue(new AuthorService().isTransient(new Author()));
    }
}
