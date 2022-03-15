package leiapp.user;

import leiapp.auth.SignInPage;
import leiapp.auth.WebSession;
import leiapp.test.WicketTestCase;
import org.apache.wicket.util.tester.WicketTester;
import org.junit.jupiter.api.Test;

/**
 * Integration tests for page UserEditPage.
 */
public class UserEditPageIT extends WicketTestCase {
    /**
     * Tests rendering page UserEditPage.
     */
    @Test
    public void testRenderUserEditPage() {
        WicketTester tester = new WicketTester(getWebApplication());

        tester.startPage(UserEditPage.class);
        tester.assertRenderedPage(SignInPage.class);

        WebSession.get().signIn("admin", "admin");
        tester.startPage(UserEditPage.class);
        tester.assertRenderedPage(UserEditPage.class);
    }
}
