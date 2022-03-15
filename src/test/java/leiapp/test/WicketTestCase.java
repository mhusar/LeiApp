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

import java.util.stream.Stream;

/**
 * Parent convenience class for Wicket test cases.
 */
public class WicketTestCase {
    /**
     * Application server.
     */
    private static Server server;

    /**
     * Web application.
     */
    private static WebApplication webApplication;

    /***
     * Executed before all tests.
     */
    @BeforeAll
    static void setup() throws Exception {
        server = new Server();
        WebAppContext webAppContext = new WebAppContext();
        webApplication = new WebApplication();

        webAppContext.setContextPath("/");
        webAppContext.setWar("target/classes/WEB-INF/web.xml");
        webAppContext.addEventListener(new EntityManagerListener("persistence-test-unit"));
        server.setHandler(webAppContext);
        server.start();
        webApplication.setConfigurationType(RuntimeConfigurationType.DEVELOPMENT);
    }

    /***
     * Executed after all tests.
     */
    @AfterAll
    static void teardown() throws Exception {
        RequestCycle.get().detach();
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
        UserService userService = new UserService();

        User admin = userService.createUser("Admin User", "admin", "admin", UserRoles.Role.ADMIN);
        User student = userService.createUser("Student User", "student", "student", UserRoles.Role.STUDENT);
        User user = userService.createUser("User User", "user", "user", UserRoles.Role.USER);

        userService.persist(admin);
        userService.persist(student);
        userService.persist(user);

        return Stream.of(admin, student, user);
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
            case "student":
                WebSession.get().signIn("student", "student");
            case "user":
                WebSession.get().signIn("user", "user");
        }
    }
}
