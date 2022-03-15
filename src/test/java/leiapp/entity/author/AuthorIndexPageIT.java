package leiapp.entity.author;

import leiapp.auth.SignInPage;
import leiapp.auth.WebSession;
import leiapp.test.WicketTestCase;
import org.apache.wicket.util.tester.WicketTester;
import org.junit.jupiter.api.Test;

/**
 * Integration tests for page AuthorIndexPage.
 */
public class AuthorIndexPageIT extends WicketTestCase {
    /**
     * Tests rendering page AuthorIndexPage.
     */
    @Test
    public void testRenderAuthorIndexPage() {
        WicketTester tester = new WicketTester(getWebApplication());

        tester.startPage(AuthorIndexPage.class);
        tester.assertRenderedPage(SignInPage.class);

        WebSession.get().signIn("admin", "admin");
        tester.startPage(AuthorIndexPage.class);
        tester.assertRenderedPage(AuthorIndexPage.class);
    }
}
