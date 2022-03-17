package leiapp.entity.author;

import leiapp.auth.SignInPage;
import leiapp.test.WicketTestCase;
import leiapp.user.User;
import org.apache.wicket.model.Model;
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
    public void testRenderAuthorEditPage1(User user) {
        WicketTester tester = new WicketTester(getWebApplication());

        tester.startPage(AuthorEditPage.class);
        tester.assertRenderedPage(SignInPage.class);

        // in batch-processing mode
        signIn(user);
        tester.startPage(new AuthorEditPage());
        tester.assertRenderedPage(AuthorEditPage.class);
    }

    /**
     * Tests rendering page AuthorEditPage.
     */
    @MethodSource("userRoleMethodSource")
    @ParameterizedTest
    public void testRenderAuthorEditPage2(User user) {
        WicketTester tester = new WicketTester(getWebApplication());

        tester.startPage(AuthorEditPage.class);
        tester.assertRenderedPage(SignInPage.class);

        // in create mode
        signIn(user);
        tester.startPage(new AuthorEditPage(AuthorIndexPage.class));
        tester.assertRenderedPage(AuthorEditPage.class);
    }

    /**
     * Tests rendering page AuthorEditPage.
     */
    @MethodSource("userRoleMethodSource")
    @ParameterizedTest
    public void testRenderAuthorEditPage3(User user) {
        WicketTester tester = new WicketTester(getWebApplication());
        Author author = new Author();

        tester.startPage(AuthorEditPage.class);
        tester.assertRenderedPage(SignInPage.class);

        author.setFirstName("Test");
        author.setFullName("Test Author");
        author.setLastName("Author");
        new AuthorService().persist(author);

        // in edit mode
        signIn(user);
        tester.startPage(new AuthorEditPage(Model.of(author), AuthorIndexPage.class));
        tester.assertRenderedPage(AuthorEditPage.class);
    }
}
