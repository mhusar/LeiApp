package leiapp.data;

import org.junit.jupiter.api.Test;

import javax.servlet.ServletContext;
import javax.servlet.ServletContextEvent;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

/**
 * Tests for class EntityManagerListener.
 */
public class EntityManagerListenerTest {
    /**
     * Tests method contextInitialized(ServletContextEvent).
     *
     * @see EntityManagerListener#contextInitialized(ServletContextEvent)
     */
    @Test
    public void contextInitialized() {
        ServletContextEvent servletContextEvent = mock(ServletContextEvent.class);
        ServletContext servletContext = mock(ServletContext.class);

        when(servletContextEvent.getServletContext()).thenReturn(servletContext);
        when(servletContext.getInitParameter("persistenceUnitName")).thenReturn("persistence-test-unit");
        assertDoesNotThrow(() -> new EntityManagerListener().contextInitialized(servletContextEvent));
    }

    /**
     * Tests method contextDestroyed(ServletContextEvent).
     *
     * @see EntityManagerListener#contextDestroyed(ServletContextEvent)
     */
    @Test
    public void contextDestroyed() {
        EntityManagerListener entityManagerListener = new EntityManagerListener();

        EntityManagerListener.create("persistence-test-unit");
        assertDoesNotThrow(() -> entityManagerListener.contextDestroyed(mock(ServletContextEvent.class)));
        EntityManagerListener.destroy();
    }

    /**
     * Tests method createEntityManager().
     *
     * @see EntityManagerListener#createEntityManager()
     */
    @Test
    public void testCreateEntityManager1() {
        EntityManagerListener.create("persistence-test-unit");
        assertDoesNotThrow(EntityManagerListener::createEntityManager);
        EntityManagerListener.destroy();
    }

    /**
     * Tests method createEntityManager().
     *
     * @see EntityManagerListener#createEntityManager()
     */
    @Test
    public void testCreateEntityManager2() {
        try {
            assertThrows(IllegalStateException.class, EntityManagerListener::createEntityManager);
        } catch (Exception ignored) {
        }

        EntityManagerListener.destroy();
    }
}
