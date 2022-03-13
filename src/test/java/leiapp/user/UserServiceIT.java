package leiapp.user;

import org.junit.jupiter.api.Test;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;

import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Integration tests for class UserService.
 */
public class UserServiceIT {
    /**
     * The entity manager factory.
     */
    private static final EntityManagerFactory entityManagerFactory = Persistence.
            createEntityManagerFactory("persistence-test-unit");

    /**
     * Extended UserService class to use a different EntityManagerFactory.
     */
    private static class UserService extends leiapp.user.UserService {
        /**
         * {@inheritDoc}
         */
        @Override
        public EntityManager getEntityManager() {
            return entityManagerFactory.createEntityManager();
        }
    }

    /**
     * Tests method isTransient(User).
     *
     * @see leiapp.user.UserService#isTransient(User) 
     */
    @Test
    public void testIsTransient() {
        assertTrue(new UserService().isTransient(new User()));
    }
}
