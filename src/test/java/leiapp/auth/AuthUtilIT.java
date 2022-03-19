package leiapp.auth;

import leiapp.test.TestCase;
import leiapp.user.User;
import org.junit.jupiter.api.Test;

import java.security.NoSuchAlgorithmException;
import java.security.spec.InvalidKeySpecException;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Integration tests for class AuthUtil.
 */
public class AuthUtilIT extends TestCase {
    /**
     * Tests method createUser(String, String, String, UserRoles.Role).
     *
     * @see AuthUtil#createUser(String, String, String, UserRoles.Role)
     */
    @Test
    public void testCreateUser() {
        User user = AuthUtil.createUser("John Doe", "john", "password", UserRoles.Role.STUDENT);

        assertNotNull(user.getUuid());
        assertEquals("John Doe", user.getRealName());
        assertEquals("john", user.getUsername());
        assertNotNull(user.getPassword());
        assertNotSame("password", user.getPassword());
        assertEquals(UserRoles.Role.STUDENT, user.getRole());
        assertNotNull(user.getSalt());
        assertTrue(user.getEnabled());
    }

    /**
     * Tests method createDefaultUser().
     *
     * @see AuthUtil#createDefaultUser()
     */
    @Test
    public void testCreateDefaultUser() throws InvalidKeySpecException, NoSuchAlgorithmException {
        User defaultUser = AuthUtil.createDefaultUser();

        assertNotNull(defaultUser);
        assertEquals(AuthUtil.DefaultUser.REAL_NAME, defaultUser.getRealName());
        assertEquals(AuthUtil.DefaultUser.USERNAME, defaultUser.getUsername());
        assertEquals(AuthUtil.DefaultUser.ROLE, defaultUser.getRole());
        assertTrue(defaultUser.getEnabled());
        assertNotNull(defaultUser.getUuid());
        assertNotNull(defaultUser.getPassword());
        assertNotNull(defaultUser.getSalt());
    }
}
