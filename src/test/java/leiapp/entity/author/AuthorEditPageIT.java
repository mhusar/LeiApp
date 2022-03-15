package leiapp.entity.author;

import leiapp.auth.SignInPage;
import leiapp.test.WicketTestCase;
import leiapp.user.User;
import org.apache.wicket.util.tester.WicketTester;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;

/**
 * Integration tests for page AuthorEditPage.
 */
public class AuthorEditPageIT extends WicketTestCase {
    /**
     * Tests rendering page AuthorEditPage.
     */
    @MethodSource("userRoleMethodSource")
    @ParameterizedTest
    public void testRenderAuthorEditPage(User user) {
        WicketTester tester = new WicketTester(getWebApplication());

        tester.startPage(AuthorEditPage.class);
        tester.assertRenderedPage(SignInPage.class);

        signIn(user);
        tester.startPage(AuthorEditPage.class);
        tester.assertRenderedPage(AuthorEditPage.class);
    }
}
