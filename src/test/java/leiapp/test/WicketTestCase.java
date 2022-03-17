package leiapp.test;

import leiapp.WebApplication;
import leiapp.auth.UserRoles;
import leiapp.auth.WebSession;
import leiapp.data.EntityManagerListener;
import leiapp.user.User;
import leiapp.user.UserService;
import org.apache.wicket.RuntimeConfigurationType;
import org.apache.wicket.request.cycle.RequestCycle;
import org.eclipse.jetty.server.Server;
import org.eclipse.jetty.webapp.WebAppContext;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;
import javax.servlet.ServletContextEvent;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Stream;

import static org.mockito.Mockito.mock;

/**
 * Parent convenience class for Wicket test cases.
 */
public class WicketTestCase {
    /**
     * The entity manager factory.
     */
    private static final EntityManagerFactory entityManagerFactory = Persistence.
            createEntityManagerFactory("persistence-test-unit");

    /**
     * Application server.
     */
    private static Server server;

    /**
     * Web application.
     */
    private static WebApplication webApplication;

    /**
     * A list of users.
     */
    private static List<User> users;

    /**
     * Creates users for each role.
     */
    static void createUsers() {
        users = new ArrayList<>();
        UserService userService = new UserService();

        User admin = userService.createUser("Admin User", "admin", "admin", UserRoles.Role.ADMIN);
        User student = userService.createUser("Student User", "student", "student", UserRoles.Role.STUDENT);
        User user = userService.createUser("User User", "user", "user", UserRoles.Role.USER);

        userService.persist(admin);
        userService.persist(student);
        userService.persist(user);
        users.add(admin);
        users.add(student);
        users.add(user);
    }

    /**
     * Signs-in a user.
     *
     * @param user a user
     */
    protected void signIn(User user) {
        switch (user.getUsername()) {
            case "admin":
                WebSession.get().signIn("admin", "admin");
                break;
            case "student":
                WebSession.get().signIn("student", "student");
                break;
            case "user":
                WebSession.get().signIn("user", "user");
                break;
            default:
                throw new IllegalArgumentException();
        }
    }

    /**
     * Executed before all tests.
     */
    @BeforeAll
    static void setup() throws Exception {
        server = new Server();
        WebAppContext webAppContext = new WebAppContext();
        webApplication = new WebApplication();
        EntityManagerListener entityManagerListener = new EntityManagerListener("persistence-test-unit");

        webAppContext.setContextPath("/");
        webAppContext.setWar("target/classes/WEB-INF/web.xml");
        webAppContext.addEventListener(entityManagerListener);
        // make sure class EntityManagerListener works correctly
        entityManagerListener.contextInitialized(mock(ServletContextEvent.class));

        server.setHandler(webAppContext);
        server.start();
        webApplication.setConfigurationType(RuntimeConfigurationType.DEVELOPMENT);

        createUsers();
    }

    /**
     * Executed after each test.
     */
    @AfterAll
    static void deleteAllUsers() {
        EntityManager entityManager = entityManagerFactory.createEntityManager();
        EntityTransaction transaction = entityManager.getTransaction();

        transaction.begin();
        entityManager.createQuery("DELETE FROM User").executeUpdate();
        transaction.commit();
        entityManager.close();
    }

    /***
     * Executed after all tests.
     */
    @AfterAll
    static void teardown() throws Exception {
        RequestCycle requestCycle = RequestCycle.get();

        if (requestCycle != null) {
            requestCycle.detach();
        }

        server.stop();
    }

    /**
     * Returns the web application.
     *
     * @return A WebApplication object.
     */
    public static WebApplication getWebApplication() {
        return webApplication;
    }

    /**
     * A method source for User objects with all user roles.
     *
     * @return A stream of User objects.
     */
    @SuppressWarnings("unused")
    static Stream<User> userRoleMethodSource() {
        return users.stream();
    }
}
