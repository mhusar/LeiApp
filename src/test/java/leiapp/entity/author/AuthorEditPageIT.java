package leiapp.entity.author;

import leiapp.auth.SignInPage;
import leiapp.auth.WebSession;
import leiapp.test.WicketTestCase;
import org.apache.wicket.util.tester.WicketTester;
import org.junit.jupiter.api.Test;

/**
 * Integration tests for page AuthorEditPage.
 */
public class AuthorEditPageIT extends WicketTestCase {
    /**
     * Tests rendering page AuthorEditPage.
     */
    @Test
    public void testRenderAuthorEditPage() {
        WicketTester tester = new WicketTester(getWebApplication());

        tester.startPage(AuthorEditPage.class);
        tester.assertRenderedPage(SignInPage.class);

        WebSession.get().signIn("admin", "admin");
        tester.startPage(AuthorEditPage.class);
        tester.assertRenderedPage(AuthorEditPage.class);
    }
}
