package leiapp.data;

import leiapp.test.WicketTestCase;
import leiapp.user.User;
import leiapp.user.UserService;
import org.apache.wicket.util.tester.WicketTester;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;

/**
 * Integration tests for page ExceptionErrorPage.
 */
public class ExceptionErrorPageIT extends WicketTestCase {
    /**
     * Tests rendering page ExceptionErrorPage.
     */
    @MethodSource("userRoleMethodSource")
    @ParameterizedTest
    public void testRenderExceptionErrorPage(User user) {
        WicketTester tester = new WicketTester(getWebApplication());

        new UserService().persist(user);
        signIn(user);

        tester.startPage(new ExceptionErrorPage(new IllegalStateException("Exception message.")));
        tester.assertRenderedPage(ExceptionErrorPage.class);

        tester.startPage(new ExceptionErrorPage(new IllegalStateException("Exception message."), new Object()));
        tester.assertRenderedPage(ExceptionErrorPage.class);
    }
}

