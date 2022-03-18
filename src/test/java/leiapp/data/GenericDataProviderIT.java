package leiapp.data;

import leiapp.auth.UserRoles;
import leiapp.user.User;
import org.apache.wicket.extensions.markup.html.repeater.util.SortParam;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * Integration tests for class GenericDataProvider.
 */
public class GenericDataProviderIT {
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
     * {@inheritDoc}
     */
    private static class GenericDataProvider extends leiapp.data.GenericDataProvider<User> {
        /**
         * {@inheritDoc}
         */
        public GenericDataProvider(Class<User> typeClass, SortParam<String> defaultSortParam) {
            super(typeClass, defaultSortParam);
        }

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
        entityManager.createQuery("DELETE FROM User").executeUpdate();
        transaction.commit();
        entityManager.close();
    }

    /**
     * Tests method updateFilter(String, String).
     * 
     * @see leiapp.data.GenericDataProvider#updateFilter(String, String)
     */
    @Test
    public void testUpdateFilter() {
        SortParam<String> defaultSortParam = new SortParam<>("firstName", true);
        GenericDataProvider dataProvider = new GenericDataProvider(User.class, defaultSortParam);
        UserService userService = new UserService();
        User user = userService.createUser("John Doe", "john", "password", UserRoles.Role.STUDENT);

        userService.persist(user);
        dataProvider.updateFilter(user.getUsername(), "username");
        assertEquals(dataProvider.size(), 1L);
        dataProvider.updateFilter("nobody", "username");
        assertEquals(dataProvider.size(), 0L);
    }
}