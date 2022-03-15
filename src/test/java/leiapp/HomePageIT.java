package leiapp;

import leiapp.auth.SignInPage;
import leiapp.auth.WebSession;
import leiapp.test.WicketTestCase;
import org.apache.wicket.util.tester.WicketTester;
import org.junit.jupiter.api.Test;

/**
 * Integration tests for page HomePage.
 */
public class HomePageIT extends WicketTestCase {
    /**
     * Tests rendering page HomePage.
     */
    @Test
    public void testRenderHomePage() {
        WicketTester tester = new WicketTester(getWebApplication());

        tester.startPage(HomePage.class);
        tester.assertRenderedPage(SignInPage.class);

        WebSession.get().signIn("admin", "admin");
        tester.startPage(HomePage.class);
        tester.assertRenderedPage(HomePage.class);
    }
}
