package leiapp.entity.author;

import leiapp.auth.SignInPage;
import leiapp.test.WicketTestCase;
import leiapp.user.User;
import org.apache.wicket.util.tester.WicketTester;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;

/**
 * Integration tests for page AuthorIndexPage.
 */
public class AuthorIndexPageIT extends WicketTestCase {
    /**
     * Tests rendering page AuthorIndexPage.
     */
    @MethodSource("userRoleMethodSource")
    @ParameterizedTest
    public void testRenderAuthorIndexPage(User user) {
        WicketTester tester = new WicketTester(getWebApplication());

        tester.startPage(AuthorIndexPage.class);
        tester.assertRenderedPage(SignInPage.class);

        signIn(user);
        tester.startPage(AuthorIndexPage.class);
        tester.assertRenderedPage(AuthorIndexPage.class);
    }
}
