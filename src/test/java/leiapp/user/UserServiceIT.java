package leiapp.user;

import leiapp.auth.UserRoles;
import leiapp.data.EntityManagerListener;
import leiapp.test.TestCase;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;

import javax.persistence.*;
import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

/**
 * Integration tests for class UserService.
 */
public class UserServiceIT extends TestCase {
    /**
     * Executed after each test.
     */
    @AfterEach
    public void cleanup() {
        EntityManager entityManager = EntityManagerListener.createEntityManager();
        EntityTransaction transaction = entityManager.getTransaction();

        transaction.begin();
        entityManager.createQuery("DELETE FROM User").executeUpdate();
        transaction.commit();
        entityManager.close();
    }

    /**
     * A method source for User objects with non-allowed properties.
     *
     * @return A stream of User objects.
     */
    static Stream<User> userMethodSource() {
        UserService userService = new UserService();
        User user5 = userService.createUser("5", "5", "password", UserRoles.Role.STUDENT);
        User user6 = userService.createUser("6", "6", "password", UserRoles.Role.STUDENT);
        User user7 = userService.createUser("7", "7", "password", UserRoles.Role.STUDENT);
        User user8 = userService.createUser("8", "8", "password", UserRoles.Role.STUDENT);

        user5.setUuid(null);
        user6.setPassword(null);
        user7.setSalt(null);
        user8.setEnabled(null);

        return Stream.of(
                userService.createUser("John Doe", "unique", "password", UserRoles.Role.STUDENT),
                userService.createUser("1", "john", "password", UserRoles.Role.STUDENT),
                userService.createUser("2", null, "password", UserRoles.Role.STUDENT),
                userService.createUser(null, "3", "password", UserRoles.Role.STUDENT),
                userService.createUser("4", "4", "password", null),
                user5,
                user6,
                user7,
                user8
        );
    }

    /**
     * Tests method createUser(String, String, String, UserRoles.Role).
     *
     * @see leiapp.user.UserService#createUser(String, String, String, UserRoles.Role)
     */
    @Test
    public void testCreateUser() {
        UserService userService = new UserService();
        User user = userService.createUser("John Doe", "john", "password", UserRoles.Role.STUDENT);

        assertNotNull(user.getUuid());
        assertEquals("John Doe", user.getRealName());
        assertEquals("john", user.getUsername());
        assertNotNull(user.getPassword());
        assertNotSame("password", user.getPassword());
        assertEquals(UserRoles.Role.STUDENT, user.getRole());
        assertNotNull(user.getSalt());
        assertTrue(user.getEnabled());
    }

    /**
     * Tests method find(Integer).
     *
     * @see leiapp.user.UserService#find(Integer)
     */
    @Test
    public void testFind() {
        UserService userService = new UserService();
        User user = userService.createUser("John Doe", "john", "password", UserRoles.Role.STUDENT);

        userService.persist(user);
        assertEquals(user, userService.find(user.getId()));
        assertNull(userService.find(-1));
    }

    /**
     * Tests method find().
     *
     * @see leiapp.user.UserService#find(Integer)
     */
    @Test
    public void testFind2() {
        UserService spyUserService = spy(new UserService());
        User user = spyUserService.createUser("John Doe", "john", "password", UserRoles.Role.STUDENT);
        EntityManager spyEntityManager = spy(spyUserService.getEntityManager());

        spyUserService.persist(user);
        // will throw IllegalArgumentException
        doThrow(IllegalArgumentException.class).when(spyEntityManager).find(eq(User.class), anyInt());
        when(spyUserService.getEntityManager()).thenReturn(spyEntityManager);
        assertThrows(IllegalArgumentException.class, () -> spyUserService.find(user.getId()));
    }

    /**
     * Tests method findByRealName(String).
     *
     * @see leiapp.user.UserService#findByRealName(String)
     */
    @Test
    public void testFindByRealName() {
        UserService userService = new UserService();
        User user = userService.createUser("John Doe", "john", "password", UserRoles.Role.STUDENT);

        userService.persist(user);
        assertEquals(user, userService.findByRealName("John Doe"));
        assertNull(userService.findByRealName("Not Existent"));
    }

    /**
     * Tests method findByRealName(String).
     *
     * @see leiapp.user.UserService#findByRealName(String)
     */
    @Test
    public void testFindByRealName2() {
        UserService spyUserService = spy(new UserService());
        User user = spyUserService.createUser("John Doe", "john", "password", UserRoles.Role.STUDENT);
        EntityManager spyEntityManager = spy(spyUserService.getEntityManager());

        spyUserService.persist(user);
        // will throw IllegalArgumentException
        doThrow(IllegalArgumentException.class).when(spyEntityManager).createQuery(anyString(), eq(User.class));
        when(spyUserService.getEntityManager()).thenReturn(spyEntityManager);
        assertThrows(IllegalArgumentException.class, () -> spyUserService.findByRealName(user.getRealName()));
    }

    /**
     * Tests method findByUsername(String).
     *
     * @see leiapp.user.UserService#findByUsername(String)
     */
    @Test
    public void testFindByUsername() {
        UserService userService = new UserService();
        User user = userService.createUser("John Doe", "john", "password", UserRoles.Role.STUDENT);

        userService.persist(user);
        assertEquals(user, userService.findByUsername("john"));
        assertNull(userService.findByRealName("nobody"));
    }

    /**
     * Tests method findByUsername(String).
     *
     * @see leiapp.user.UserService#findByUsername(String)
     */
    @Test
    public void testFindByUsername2() {
        UserService spyUserService = spy(new UserService());
        User user = spyUserService.createUser("John Doe", "john", "password", UserRoles.Role.STUDENT);
        EntityManager spyEntityManager = spy(spyUserService.getEntityManager());

        spyUserService.persist(user);
        // will throw IllegalArgumentException
        doThrow(IllegalArgumentException.class).when(spyEntityManager).createQuery(anyString(), eq(User.class));
        when(spyUserService.getEntityManager()).thenReturn(spyEntityManager);
        assertThrows(IllegalArgumentException.class, () -> spyUserService.findByUsername(user.getUsername()));
    }

    /**
     * Tests method #getAll().
     *
     * @see leiapp.user.UserService#getAll()
     */
    @Test
    public void testGetAll() {
        UserService userService = new UserService();
        User user1 = userService.createUser("John Doe", "john", "password", UserRoles.Role.STUDENT);
        User user2 = userService.createUser("Jane Doe", "jane", "password", UserRoles.Role.STUDENT);

        assertEquals(0, userService.getAll().size());
        userService.persist(user1);
        assertEquals(1, userService.getAll().size());
        userService.persist(user2);
        assertEquals(2, userService.getAll().size());
    }

    /**
     * Tests method getAll().
     *
     * @see leiapp.user.UserService#getAll()
     */
    @Test
    public void testGetAll2() {
        UserService spyUserService = spy(new UserService());
        EntityManager spyEntityManager = spy(spyUserService.getEntityManager());

        // will throw IllegalArgumentException
        doThrow(IllegalArgumentException.class).when(spyEntityManager).createQuery(anyString(), eq(User.class));
        when(spyUserService.getEntityManager()).thenReturn(spyEntityManager);
        assertThrows(IllegalArgumentException.class, spyUserService::getAll);
    }

    /**
     * Tests method isTransient(User).
     *
     * @see leiapp.user.UserService#isTransient(User)
     */
    @Test
    public void testIsTransient() {
        UserService userService = new UserService();
        User user1 = new User();
        User user2 = userService.createUser("John Doe", "john", "password", UserRoles.Role.STUDENT);

        assertTrue(userService.isTransient(user1));
        userService.persist(user2);
        assertFalse(userService.isTransient(user2));
    }

    /**
     * Tests method merge(User).
     *
     * @param user a user object
     * @see leiapp.user.UserService#merge(User)
     */
    @MethodSource("userMethodSource")
    @ParameterizedTest
    public void testMerge(User user) {
        UserService userService = new UserService();
        User johnDoe = userService.createUser("John Doe", "john", "password", UserRoles.Role.STUDENT);

        assertNull(johnDoe.getId());
        userService.persist(johnDoe);

        User mergedJohnDoe = userService.merge(johnDoe);

        assertEquals(johnDoe.getId(), mergedJohnDoe.getId());
        userService.remove(mergedJohnDoe);
        loggingOff();

        try {
            assertThrows(IllegalArgumentException.class, () -> userService.merge(mergedJohnDoe));
            assertThrows(IllegalArgumentException.class, () -> userService.merge(user));
            assertNull(userService.merge(user));
        } catch (Exception ignored) {
        }

        loggingOn();
    }

    /**
     * Tests method merge(User) for the appearance of a OptimisticLockException.
     *
     * @see leiapp.user.UserService#merge(User)
     */
    @Test
    public void testMergeOptimisticLockException() {
        UserService userService = new UserService();
        User user = userService.createUser("John Doe", "john", "password", UserRoles.Role.STUDENT);

        userService.persist(user);
        loggingOff();

        try {
            user.setUsername("john2");
            assertDoesNotThrow(() -> userService.merge(user));
            user.setUsername("john3");
            assertThrows(OptimisticLockException.class, () -> userService.merge(user));
        } catch (Exception ignored) {
        }

        loggingOn();
    }

    /**
     * Tests method persist(User).
     *
     * @param user a user object
     * @see leiapp.user.UserService#persist(User)
     */
    @MethodSource("userMethodSource")
    @ParameterizedTest
    public void testPersist(User user) {
        UserService userService = new UserService();
        User johnDoe = userService.createUser("John Doe", "john", "password", UserRoles.Role.STUDENT);
        userService.persist(johnDoe);

        assertNotNull(johnDoe.getId());
        assertNotNull(johnDoe.getCreated());
        assertNotNull(johnDoe.getModified());
        loggingOff();

        try {
            assertThrows(PersistenceException.class, () -> userService.persist(user));
        } catch (Exception ignored) {
        }

        loggingOn();
    }

    /**
     * Tests method persist(User) for the appearance of a PersistenceException.
     *
     * @see leiapp.user.UserService#persist(User)
     */
    @Test
    public void testPersistPersistenceException() {
        UserService userService = new UserService();
        User user = userService.createUser("John Doe", "john", "password", UserRoles.Role.STUDENT);

        userService.persist(user);
        loggingOff();

        try {
            assertThrows(PersistenceException.class, () -> userService.persist(user));
        } catch (Exception ignored) {
        }

        loggingOn();
    }

    /**
     * Tests method refresh(User).
     *
     * @see leiapp.user.UserService#refresh(User)
     */
    @Test
    public void testRefresh() {
        UserService userService = new UserService();
        User user = userService.createUser("John Doe", "john", "password", UserRoles.Role.STUDENT);

        loggingOff();
        try {
            assertThrows(IllegalArgumentException.class, () -> userService.refresh(user));
        } catch (Exception ignored) {
        }
        loggingOn();

        userService.persist(user);
        assertDoesNotThrow(() -> userService.refresh(user));
        userService.remove(user);

        loggingOff();
        try {
            assertThrows(IllegalArgumentException.class, () -> userService.refresh(user));
        } catch (Exception ignored) {
        }
        loggingOn();
    }

    /**
     * Tests method remove(User).
     *
     * @see leiapp.user.UserService#remove(User)
     */
    @Test
    public void testRemove() {
        UserService userService = new UserService();
        User user = userService.createUser("John Doe", "john", "password", UserRoles.Role.STUDENT);

        loggingOff();
        try {
            assertThrows(IllegalArgumentException.class, () -> userService.remove(user));
        } catch (Exception ignored) {
        }
        loggingOn();

        userService.persist(user);
        assertDoesNotThrow(() -> userService.remove(user));

        loggingOff();
        try {
            assertThrows(IllegalArgumentException.class, () -> userService.remove(user));
        } catch (Exception ignored) {
        }
        loggingOn();
    }

    /**
     * Tests getters and setters before/after persisting data.
     */
    @Test
    public void testGettersAndSetters() {
        UserService userService = new UserService();
        User user = userService.createUser("John Doe", "john", "password", UserRoles.Role.USER);

        userService.persist(user);
        User databaseUser = userService.find(user.getId());

        assertEquals(Boolean.TRUE, databaseUser.getEnabled());
        assertEquals(user.getUsername(), databaseUser.getName());
        assertNotNull(databaseUser.getPassword());
        assertEquals("John Doe", databaseUser.getRealName());
        assertEquals(UserRoles.Role.USER, databaseUser.getRole());
        assertNotNull(databaseUser.getSalt());
        assertEquals("john", databaseUser.getUsername());
    }
}
