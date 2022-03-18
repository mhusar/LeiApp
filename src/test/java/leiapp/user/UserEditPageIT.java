package leiapp.user;

import leiapp.auth.SignInPage;
import leiapp.test.WicketTestCase;
import org.apache.wicket.util.tester.WicketTester;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;

/**
 * Integration tests for page UserEditPage.
 */
public class UserEditPageIT extends WicketTestCase {
    /**
     * Tests rendering page UserEditPage.
     */
    @MethodSource("userRoleMethodSource")
    @ParameterizedTest
    public void testRenderUserEditPage(User user) {
        WicketTester tester = new WicketTester(getWebApplication());

        tester.startPage(UserEditPage.class);
        tester.assertRenderedPage(SignInPage.class);

        new UserService().persist(user);
        signIn(user);
        tester.startPage(UserEditPage.class);
        tester.assertRenderedPage(UserEditPage.class);
    }
}
