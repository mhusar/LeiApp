package leiapp.auth;

import leiapp.test.TestUtil;
import leiapp.test.WicketTestCase;
import leiapp.user.User;
import leiapp.user.UserService;
import org.apache.wicket.util.tester.WicketTester;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;

/**
 * Integration tests for class AuthUtil.
 */
public class AuthUtil2IT extends WicketTestCase {
    /**
     * Tests method (String, byte[]).
     *
     * @see AuthUtil#hashPassword(String, byte[])
     */
    @Test
    public void testHashPassword() {
        byte[] bytes = AuthUtil.createRandomSaltBytes();
        try {
            assertDoesNotThrow(() -> AuthUtil.hashPassword("password", bytes));
        } catch (Exception ignored) {
        }
    }

    /**
     * Tests method logout of class AuthUtil with user.
     *
     * @see AuthUtil#logout()
     */
    @Test
    public void testLogout1() {
        new WicketTester(getWebApplication());
        AuthUtil.logout();
    }

    /**
     * Tests method logout of class AuthUtil without user.
     *
     * @see AuthUtil#logout()
     */
    @Test
    public void testLogout2() {
        UserService userService = new UserService();
        User user = TestUtil.createUser("John Doe", "john", "password", UserRoles.Role.STUDENT);

        userService.persist(user);
        new WicketTester(getWebApplication());
        WebSession.get().authenticate("john", "password");
        AuthUtil.logout();
    }
}
