package leiapp.entity.author;

import leiapp.auth.SignInPage;
import leiapp.test.WicketTestCase;
import leiapp.user.User;
import leiapp.user.UserService;
import org.apache.wicket.util.tester.WicketTester;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;

/**
 * Integration tests for page AuthorIndexPage.
 */
public class AuthorIndexPageIT extends WicketTestCase {
    /**
     * Tests rendering page AuthorIndexPage (without any authors).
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

    /**
     * Tests rendering page AuthorIndexPage (with authors).
     */
    @MethodSource("userRoleMethodSource")
    @ParameterizedTest
    public void testRenderAuthorIndexPage2(User user) {
        Author author = new Author();

        author.setFirstName("Test");
        author.setFullName("Test Author");
        author.setLastName("Author");
        new AuthorService().persist(author);

        WicketTester tester = new WicketTester(getWebApplication());

        tester.startPage(AuthorIndexPage.class);
        tester.assertRenderedPage(SignInPage.class);

        signIn(user);
        tester.startPage(AuthorIndexPage.class);
        tester.assertRenderedPage(AuthorIndexPage.class);
    }
}
