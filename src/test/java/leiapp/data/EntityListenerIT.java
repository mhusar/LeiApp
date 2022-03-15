package leiapp.data;

import leiapp.auth.UserRoles;
import leiapp.user.User;
import org.junit.jupiter.api.Test;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

/**
 * Integration tests for class EntityListener.
 */
public class EntityListenerIT {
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
     * Tests method getEntityName(Object).
     *
     * @see EntityListener#getEntityName(Object)
     */
    @Test
    public void testGetEntityName() {
        assertEquals(new EntityListener().getEntityName(new Object()), "java.lang.Object");
    }

    /**
     * Tests method getEntityIdentifier(Object).
     *
     * @see EntityListener#getEntityIdentifier(Object)
     */
    @Test
    public void testGetEntityIdentifier() {
        UserService userService = new UserService();
        User user = userService.createUser("John Doe", "john", "password", UserRoles.Role.STUDENT);
        EntityListener entityListener = new EntityListener();

        assertNull(entityListener.getEntityIdentifier(new Object()));
        assertEquals(entityListener.getEntityIdentifier(user), "null");

        userService.persist(user);
        assertEquals(entityListener.getEntityIdentifier(user), String.valueOf(user.getId()));
    }
}
