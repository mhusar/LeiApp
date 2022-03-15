package leiapp.auth;

import leiapp.test.TestCase;
import leiapp.user.User;
import org.junit.jupiter.api.Test;

import java.security.NoSuchAlgorithmException;
import java.security.spec.InvalidKeySpecException;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Integration tests for class AuthHelper.
 */
public class AuthHelperIT extends TestCase {
    /**
     * Tests method createDefaultUser().
     *
     * @see AuthHelper#createDefaultUser()
     */
    @Test
    public void testCreateDefaultUser() throws InvalidKeySpecException, NoSuchAlgorithmException {
        User defaultUser = AuthHelper.createDefaultUser();

        assertNotNull(defaultUser);
        assertEquals(defaultUser.getRealName(), AuthHelper.DefaultUser.REAL_NAME);
        assertEquals(defaultUser.getUsername(), AuthHelper.DefaultUser.USERNAME);
        assertEquals(defaultUser.getRole(), AuthHelper.DefaultUser.ROLE);
        assertTrue(defaultUser.getEnabled());
        assertNotNull(defaultUser.getUuid());
        assertNotNull(defaultUser.getPassword());
        assertNotNull(defaultUser.getSalt());
    }
}
