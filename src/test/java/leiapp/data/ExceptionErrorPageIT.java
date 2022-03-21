package leiapp.data;

import leiapp.auth.AuthUtil;
import leiapp.auth.UserRoles;
import leiapp.auth.WebSession;
import leiapp.test.TestUtil;
import leiapp.test.WicketTestCase;
import leiapp.user.User;
import leiapp.user.UserService;
import org.apache.wicket.util.tester.WicketTester;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;

import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Modifier;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Integration tests for page ExceptionErrorPage.
 */
public class ExceptionErrorPageIT extends WicketTestCase {
    /**
     * Tests constructor ExceptionErrorPage().
     */
    @Test
    public void testPrivateConstructor() throws NoSuchMethodException {
        WicketTester tester = new WicketTester(getWebApplication());
        Constructor<ExceptionErrorPage> constructor = ExceptionErrorPage.class.getDeclaredConstructor();
        assertTrue(Modifier.isPrivate(constructor.getModifiers()));
        constructor.setAccessible(true);

        User user = TestUtil.createUser("John Doe", "john", "password", UserRoles.Role.STUDENT);

        new UserService().persist(user);
        WebSession.get().signIn("john", "password");

        try {
            assertThrows(InvocationTargetException.class, () -> tester.startPage(constructor.newInstance()));
        } catch (IllegalStateException ignored) {
        }
    }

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

        tester.startPage(new ExceptionErrorPage(new IllegalStateException("Exception message."), new TestObject(1)));
        tester.assertRenderedPage(ExceptionErrorPage.class);
    }

    /**
     * A test object just for logging tests.
     */
    public static class TestObject {
        @SuppressWarnings("unused")
        public Integer id = null;

        @SuppressWarnings("unused")
        public TestObject() {
        }

        public TestObject(int id) {
            this.id = id;
        }
    }
}

