package leiapp.auth;

import leiapp.HomePage;
import leiapp.test.WicketTestCase;
import leiapp.user.User;
import org.apache.wicket.util.tester.FormTester;
import org.apache.wicket.util.tester.WicketTester;
import org.junit.jupiter.api.Test;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;

/**
 * Integration tests for page SignInPage.
 */
public class SignInPageIT extends WicketTestCase {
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
     * Tests rendering page SignInPage.
     */
    @Test
    public void testRenderSignInPage1() {
        WicketTester tester = new WicketTester(getWebApplication());
        tester.debugComponentTrees();

        tester.startPage(SignInPage.class);
        tester.assertRenderedPage(SignInPage.class);

        FormTester formTester = tester.newFormTester("signInForm");

        formTester.submit();
        tester.assertRenderedPage(SignInPage.class);
    }

    /**
     * Tests rendering page SignInPage.
     */
    @Test
    public void testRenderSignInPage2() {
        WicketTester tester = new WicketTester(getWebApplication());
        tester.debugComponentTrees();

        tester.startPage(SignInPage.class);
        tester.assertRenderedPage(SignInPage.class);

        UserService userService = new UserService();
        User user = userService.createUser("John Doe", "john", "password", UserRoles.Role.STUDENT);
        FormTester formTester = tester.newFormTester("signInForm");

        userService.persist(user);
        formTester.setValue("username", "john");
        formTester.setValue("password", "password");
        formTester.submit();
        tester.assertRenderedPage(HomePage.class);
        userService.remove(user);
    }
}
