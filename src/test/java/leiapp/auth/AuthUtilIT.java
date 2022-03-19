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
