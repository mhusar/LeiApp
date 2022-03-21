package leiapp.test;

import leiapp.WebApplication;
import leiapp.auth.AuthUtil;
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
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;

import javax.persistence.EntityManager;
import javax.persistence.EntityTransaction;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Stream;

/**
 * Parent convenience class for Wicket test cases.
 */
public class WicketTestCase {
    /**
     * Creates an entity manager factory for testing.
     */
    @BeforeAll
    static void setup() {
        EntityManagerListener.create("persistence-test-unit");
    }

    /**
     * Destroys an entity manager factory.
     */
    @AfterAll
    static void teardown() {
        EntityManagerListener.destroy();
    }

    /**
     * Application server.
     */
    private static Server server;

    /**
     * Web application.
     */
    private static WebApplication webApplication;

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
    static void startWicket() throws Exception {
        server = new Server();
        WebAppContext webAppContext = new WebAppContext();
        webApplication = new WebApplication();
        EntityManagerListener entityManagerListener = new EntityManagerListener();

        EntityManagerListener.create("persistence-test-unit");
        webAppContext.setContextPath("/");
        webAppContext.setWar("target/classes/WEB-INF/web.xml");
        webAppContext.setInitParameter("persistenceUnitName", "persistence-test-unit");
        webAppContext.addEventListener(entityManagerListener);

        server.setHandler(webAppContext);
        server.start();
        webApplication.setConfigurationType(RuntimeConfigurationType.DEVELOPMENT);
    }

    /***
     * Executed after all tests.
     */
    @AfterAll
    static void stopWicket() throws Exception {
        RequestCycle requestCycle = RequestCycle.get();

        if (requestCycle != null) {
            requestCycle.detach();
        }

        server.stop();
    }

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
    protected static Stream<User> userRoleMethodSource() {
        List<User> users = new ArrayList<>();
        UserService userService = new UserService();

        User admin = TestUtil.createUser("Admin User", "admin", "admin", UserRoles.Role.ADMIN);
        User student = TestUtil.createUser("Student User", "student", "student", UserRoles.Role.STUDENT);
        User user = TestUtil.createUser("User User", "user", "user", UserRoles.Role.USER);

        users.add(admin);
        users.add(student);
        users.add(user);
        return users.stream();
    }
}
