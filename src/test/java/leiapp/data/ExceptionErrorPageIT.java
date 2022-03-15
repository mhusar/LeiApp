package leiapp.data;

import leiapp.auth.WebSession;
import leiapp.test.WicketTestCase;
import org.apache.wicket.util.tester.WicketTester;
import org.junit.jupiter.api.Test;

/**
 * Integration tests for page ExceptionErrorPage.
 */
public class ExceptionErrorPageIT extends WicketTestCase {
    /**
     * Tests rendering page ExceptionErrorPage.
     */
    @Test
    public void testRenderExceptionErrorPage() {
        WicketTester tester = new WicketTester(getWebApplication());

        WebSession.get().signIn("admin", "admin");

        tester.startPage(new ExceptionErrorPage(new IllegalStateException("Exception message.")));
        tester.assertRenderedPage(ExceptionErrorPage.class);

        tester.startPage(new ExceptionErrorPage(new IllegalStateException("Exception message."), new Object()));
        tester.assertRenderedPage(ExceptionErrorPage.class);
    }
}

