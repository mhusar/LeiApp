package leiapp.data;

import leiapp.auth.AuthUtil;
import leiapp.auth.UserRoles;
import leiapp.test.TestCase;
import leiapp.user.User;
import leiapp.user.UserService;
import org.apache.wicket.extensions.markup.html.repeater.util.SortParam;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentMatchers;

import javax.persistence.EntityManager;
import javax.persistence.EntityTransaction;
import javax.persistence.criteria.CriteriaQuery;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

/**
 * Integration tests for class GenericDataProvider.
 */
public class GenericDataProviderIT extends TestCase {
    /**
     * Executed after each test.
     */
    @AfterEach
    public void deleteAllUsers() {
        EntityManager entityManager = EntityManagerListener.createEntityManager();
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
        SortParam<String> defaultSortParam = new SortParam<>("username", true);
        GenericDataProvider<User> dataProvider = new GenericDataProvider<>(User.class, defaultSortParam);
        UserService userService = new UserService();
        User user = AuthUtil.createUser("John Doe", "john", "password", UserRoles.Role.STUDENT);

        userService.persist(user);
        dataProvider.updateFilter(user.getUsername(), "username");
        assertEquals(1L, dataProvider.size());
        dataProvider.updateFilter("nobody", "username");
        assertEquals(0L, dataProvider.size());
    }

    /**
     * Tests method getFilterState().
     *
     * @see GenericDataProvider#getFilterState()
     */
    @Test
    public void testGetFilterState() {
        SortParam<String> defaultSortParam = new SortParam<>("username", true);
        GenericDataProvider<User> dataProvider = new GenericDataProvider<>(User.class, defaultSortParam);

        assertNull(dataProvider.getFilterState());
    }

    /**
     * Tests method iterator(long, long) with restriction.
     *
     * @see GenericDataProvider#iterator(long, long)
     */
    @Test
    public void testIteratorWithRestriction() {
        SortParam<String> defaultSortParam = new SortParam<>("username", true);
        GenericDataProvider<User> dataProvider = spy(new GenericDataProvider<>(User.class, defaultSortParam));
        UserService userService = new UserService();
        User user = AuthUtil.createUser("John Doe", "john", "password", UserRoles.Role.STUDENT);

        userService.persist(user);
        dataProvider.updateFilter("john", "username");
        assertDoesNotThrow(() -> dataProvider.iterator(0, 1));
    }

    /**
     * Tests method iterator(long, long) without restriction.
     *
     * @see GenericDataProvider#iterator(long, long)
     */
    @Test
    public void testIteratorWithoutRestriction() {
        SortParam<String> defaultSortParam = new SortParam<>("username", true);
        GenericDataProvider<User> dataProvider = spy(new GenericDataProvider<>(User.class, defaultSortParam));
        UserService userService = new UserService();
        User user = AuthUtil.createUser("John Doe", "john", "password", UserRoles.Role.STUDENT);

        userService.persist(user);
        when(dataProvider.getRestriction(any(), any(), any())).thenReturn(null);
        assertDoesNotThrow(() -> dataProvider.iterator(0, 1));
    }

    /**
     * Tests method iterator(long, long) with exception.
     *
     * @see GenericDataProvider#iterator(long, long)
     */
    @Test
    public void testIteratorWithException() {
        SortParam<String> defaultSortParam = new SortParam<>("username", true);
        GenericDataProvider<User> dataProvider = spy(new GenericDataProvider<>(User.class, defaultSortParam));
        EntityManager entityManager = EntityManagerListener.createEntityManager();
        EntityManager mockEntityManager = mock(EntityManager.class, withSettings().verboseLogging());

        when(dataProvider.getEntityManager()).thenReturn(mockEntityManager);
        when(mockEntityManager.createQuery(ArgumentMatchers.<CriteriaQuery<User>>any()))
                .thenAnswer(invocationOnMock -> {
                    CriteriaQuery<?> criteriaQuery = invocationOnMock.getArgument(0, CriteriaQuery.class);
                    return entityManager.createQuery(criteriaQuery);
                });
        when(mockEntityManager.getCriteriaBuilder()).thenReturn(entityManager.getCriteriaBuilder());
        when(mockEntityManager.getTransaction())
                .thenAnswer(invocationOnMock -> {
                    EntityTransaction transaction = entityManager.getTransaction();
                    transaction.begin(); // call transaction.begin() to raise an exception
                    return transaction;
                });

        assertThrows(RuntimeException.class, () -> dataProvider.iterator(0, 0));
    }

    /**
     * Tests method size().
     *
     * @see GenericDataProvider#size()
     */
    @Test
    public void testSize() {
        SortParam<String> defaultSortParam = new SortParam<>("username", true);
        GenericDataProvider<User> dataProvider = spy(new GenericDataProvider<>(User.class, defaultSortParam));
        UserService userService = new UserService();
        User user = AuthUtil.createUser("John Doe", "john", "password", UserRoles.Role.STUDENT);

        userService.persist(user);
        assertEquals(1L, dataProvider.size());
    }

    /**
     * Tests method size() with exception.
     *
     * @see GenericDataProvider#size()
     */
    @Test
    public void testSizeWithException() {
        SortParam<String> defaultSortParam = new SortParam<>("username", true);
        GenericDataProvider<User> dataProvider = spy(new GenericDataProvider<>(User.class, defaultSortParam));
        EntityManager entityManager = EntityManagerListener.createEntityManager();
        EntityManager mockEntityManager = mock(EntityManager.class, withSettings().verboseLogging());

        when(dataProvider.getEntityManager()).thenReturn(mockEntityManager);
        when(mockEntityManager.createQuery(ArgumentMatchers.<CriteriaQuery<User>>any()))
                .thenAnswer(invocationOnMock -> {
                    CriteriaQuery<?> criteriaQuery = invocationOnMock.getArgument(0, CriteriaQuery.class);
                    return entityManager.createQuery(criteriaQuery);
                });
        when(mockEntityManager.getCriteriaBuilder()).thenReturn(entityManager.getCriteriaBuilder());
        when(mockEntityManager.getTransaction())
                .thenAnswer(invocationOnMock -> {
                    EntityTransaction transaction = entityManager.getTransaction();
                    transaction.begin(); // call transaction.begin() to raise an exception
                    return transaction;
                });

        UserService userService = new UserService();
        User user = AuthUtil.createUser("John Doe", "john", "password", UserRoles.Role.STUDENT);

        userService.persist(user);
        assertThrows(RuntimeException.class, dataProvider::size);
    }
}