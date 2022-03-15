package leiapp.data;

import leiapp.auth.UserRoles;
import leiapp.auth.WebSession;
import leiapp.test.WicketTestCase;
import leiapp.user.User;
import org.apache.wicket.util.tester.WicketTester;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;
import org.slf4j.Logger;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;

import static leiapp.data.EntityListener.Event.*;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.mockito.Mockito.*;

/**
 * Integration tests for class EntityListener.
 */
public class EntityListenerIT extends WicketTestCase {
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
     * Setup logging test.
     */
    private void setupLoggingTest() {
        UserService userService = new UserService();
        User realUser = userService.createUser("John Doe", "john", "password", UserRoles.Role.STUDENT);

        userService.persist(realUser);
        new WicketTester(getWebApplication());
        WebSession.get().signIn("john", "password");
    }

    /**
     * Teardown logging test.
     */
    private void teardownLoggingTest() {
        new UserService().remove(WebSession.get().getUser());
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
        userService.remove(user);
    }

    /**
     * Tests method prePersist(Object)
     *
     * @see EntityListener#prePersist(Object)
     */
    @Test
    public void testPrePersist() {
        ArgumentCaptor<String> argument = ArgumentCaptor.forClass(String.class);
        Logger mockedLogger = mock(Logger.class);

        setupLoggingTest();

        new EntityListener(mockedLogger).prePersist(new TestObject());
        verify(mockedLogger).info(argument.capture());

        String expected = String.format("%s [userId=%d, entityName=%s, entityId=%s]", PRE_PERSIST,
                WebSession.get().getUser().getId(), TestObject.class.getCanonicalName(), null);
        assertEquals(expected, argument.getValue());

        teardownLoggingTest();
    }

    /**
     * Tests method preRemove(Object)
     *
     * @see EntityListener#preRemove(Object)
     */
    @Test
    public void testPreRemove() {
        ArgumentCaptor<String> argument = ArgumentCaptor.forClass(String.class);
        Logger mockedLogger = mock(Logger.class);

        setupLoggingTest();

        new EntityListener(mockedLogger).preRemove(new TestObject());
        verify(mockedLogger).info(argument.capture());

        String expected = String.format("%s [userId=%d, entityName=%s, entityId=%s]", PRE_REMOVE,
                WebSession.get().getUser().getId(), TestObject.class.getCanonicalName(), null);
        assertEquals(expected, argument.getValue());

        teardownLoggingTest();
    }

    /**
     * Tests method preUpdate(Object)
     *
     * @see EntityListener#preUpdate(Object)
     */
    @Test
    public void testPreUpdate() {
        ArgumentCaptor<String> argument = ArgumentCaptor.forClass(String.class);
        Logger mockedLogger = mock(Logger.class);

        setupLoggingTest();

        new EntityListener(mockedLogger).preUpdate(new TestObject(1));
        verify(mockedLogger).info(argument.capture());

        String expected = String.format("%s [userId=%d, entityName=%s, entityId=%s]", PRE_UPDATE,
                WebSession.get().getUser().getId(), TestObject.class.getCanonicalName(), 1);
        assertEquals(expected, argument.getValue());

        teardownLoggingTest();
    }

    /**
     * Tests method postLoad(Object).
     *
     * @see EntityListener#postLoad(Object)
     */
    @Test
    public void testPostLoad() {
        ArgumentCaptor<String> argument = ArgumentCaptor.forClass(String.class);
        Logger mockedLogger = mock(Logger.class);

        setupLoggingTest();

        when(mockedLogger.isDebugEnabled()).thenReturn(true);
        new EntityListener(mockedLogger).postLoad(new TestObject(1));
        verify(mockedLogger).debug(argument.capture());

        String expected = String.format("%s [userId=%d, entityName=%s, entityId=%s]", POST_LOAD,
                WebSession.get().getUser().getId(), TestObject.class.getCanonicalName(), 1);
        assertEquals(expected, argument.getValue());

        teardownLoggingTest();
    }

    /**
     * Tests method postPersist(Object).
     *
     * @see EntityListener#postPersist(Object)
     */
    @Test
    public void testPostPersist() {
        ArgumentCaptor<String> argument = ArgumentCaptor.forClass(String.class);
        Logger mockedLogger = mock(Logger.class);

        setupLoggingTest();

        new EntityListener(mockedLogger).postPersist(new TestObject(1));
        verify(mockedLogger).info(argument.capture());

        String expected = String.format("%s [userId=%d, entityName=%s, entityId=%s]", POST_PERSIST,
                WebSession.get().getUser().getId(), TestObject.class.getCanonicalName(), 1);
        assertEquals(expected, argument.getValue());

        teardownLoggingTest();
    }

    /**
     * Tests method postRemove(Object).
     *
     * @see EntityListener#postRemove(Object)
     */
    @Test
    public void testPostRemove() {
        ArgumentCaptor<String> argument = ArgumentCaptor.forClass(String.class);
        Logger mockedLogger = mock(Logger.class);

        setupLoggingTest();

        new EntityListener(mockedLogger).postRemove(new TestObject(1));
        verify(mockedLogger).info(argument.capture());

        String expected = String.format("%s [userId=%d, entityName=%s, entityId=%s]", POST_REMOVE,
                WebSession.get().getUser().getId(), TestObject.class.getCanonicalName(), 1);
        assertEquals(expected, argument.getValue());

        teardownLoggingTest();
    }

    /**
     * Tests method postUpdate(Object).
     *
     * @see EntityListener#postUpdate(Object)
     */
    @Test
    public void testPostUpdate() {
        ArgumentCaptor<String> argument = ArgumentCaptor.forClass(String.class);
        Logger mockedLogger = mock(Logger.class);

        setupLoggingTest();

        new EntityListener(mockedLogger).postUpdate(new TestObject(1));
        verify(mockedLogger).info(argument.capture());

        String expected = String.format("%s [userId=%d, entityName=%s, entityId=%s]", POST_UPDATE,
                WebSession.get().getUser().getId(), TestObject.class.getCanonicalName(), 1);
        assertEquals(expected, argument.getValue());

        teardownLoggingTest();
    }

    /**
     * A test object just for logging tests.
     */
    public static class TestObject {
        @SuppressWarnings("unused")
        public Integer id = null;

        public TestObject() {
        }

        public TestObject(int id) {
            this.id = id;
        }
    }
}
