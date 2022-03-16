package leiapp.data;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;
import javax.servlet.ServletContextEvent;
import javax.servlet.ServletContextListener;
import javax.servlet.annotation.WebListener;

/**
 * Listener for receiving notification events about ServletContext lifecycle changes.
 */
@WebListener
public class EntityManagerListener implements ServletContextListener {
    /**
     * The entity manager factory.
     */
    private static EntityManagerFactory entityManagerFactory;

    /**
     * Name of the persistence unit.
     */
    private static String persistenceUnitName;

    /**
     * Default constructor setting default persistence unit name.
     */
    @SuppressWarnings("unused")
    public EntityManagerListener() {
        EntityManagerListener.persistenceUnitName = "persistence-unit";
    }

    /**
     * Constructor setting custom persistence unit name.
     *
     * @param persistenceUnitName persistence unit name
     */
    public EntityManagerListener(String persistenceUnitName) {
        EntityManagerListener.persistenceUnitName = persistenceUnitName;
    }

    /**
     * Initializes the entity manager factory.
     *
     * @param servletContextEvent event containing the ServletContext that is being initialized
     */
    public void contextInitialized(ServletContextEvent servletContextEvent) {
        entityManagerFactory = Persistence.createEntityManagerFactory(persistenceUnitName);
    }

    /**
     * Closes the entity manager factory.
     *
     * @param servletContextEvent event containing the ServletContext that is being destroyed
     */
    public void contextDestroyed(ServletContextEvent servletContextEvent) {
        entityManagerFactory.close();
    }

    /**
     * Creates an entity manager.
     *
     * @return An entity manager.
     */
    public static EntityManager createEntityManager() {
        if (entityManagerFactory == null) {
            throw new IllegalStateException("Context is not yet initialized.");
        }

        return entityManagerFactory.createEntityManager();
    }
}
