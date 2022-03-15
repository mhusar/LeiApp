package leiapp.auth;

import leiapp.test.WicketTestCase;
import org.apache.wicket.util.tester.WicketTester;
import org.junit.jupiter.api.Test;

/**
 * Integration tests for page SignInPage.
 */
public class SignInPageIT extends WicketTestCase {
    /**
     * Tests rendering page SignInPage.
     */
    @Test
    public void testRenderSignInPage() {
        WicketTester tester = new WicketTester(getWebApplication());

        tester.startPage(SignInPage.class);
        tester.assertRenderedPage(SignInPage.class);
    }
}
