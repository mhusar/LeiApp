package leiapp;

import leiapp.auth.SignInPage;
import leiapp.test.WicketTestCase;
import leiapp.user.User;
import leiapp.user.UserService;
import org.apache.wicket.util.tester.WicketTester;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;

/**
 * Integration tests for page HomePage.
 */
public class HomePageIT extends WicketTestCase {
    /**
     * Tests rendering page HomePage.
     */
    @MethodSource("userRoleMethodSource")
    @ParameterizedTest
    public void testRenderHomePage(User user) {
        WicketTester tester = new WicketTester(getWebApplication());

        tester.startPage(HomePage.class);
        tester.assertRenderedPage(SignInPage.class);

        new UserService().persist(user);
        signIn(user);
        tester.startPage(HomePage.class);
        tester.assertRenderedPage(HomePage.class);
    }
}
