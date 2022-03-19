package leiapp.auth;

import leiapp.user.User;
import leiapp.user.UserService;
import org.apache.wicket.request.cycle.RequestCycle;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.PBEKeySpec;
import javax.xml.bind.DatatypeConverter;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.security.spec.InvalidKeySpecException;

/**
 * A helper class for authentication.
 */
public class AuthUtil {
    /**
     * A logger named corresponding to this class.
     */
    private static final Logger logger = LoggerFactory.getLogger(AuthUtil.class);

    /**
     * Number of iterations to generate a secret key.
     */
    private static final int ITERATIONS = 1024000;

    /**
     * Key length for variable key size ciphers.
     */
    private static final int KEY_LENGTH = 160;

    /**
     * Hashing algorithm used to create a hashed password.
     */
    private static final String ALGORITHM = "PBKDF2WithHmacSHA1";

    /**
     * Authenticates a user by username and password.
     *
     * @param user a user
     * @param password the password of a user
     * @return True if the user could be authenticated, false otherwise.
     */
    public static Boolean authenticate(User user, String password)
            throws NoSuchAlgorithmException, InvalidKeySpecException {
        if (user != null) {
            String hashedPassword = hashPassword(password, user.getSalt());
            Boolean isPasswordEqual = MessageDigest.isEqual(user.getPassword().getBytes(), hashedPassword.getBytes());

            if (user.getEnabled() && isPasswordEqual) {
                logger.info("User #" + user.getId() + " [" + user.getRole().toString() + "] has logged in.");
                return true;
            }
        }

        return false;
    }

    /**
     * Convenience method to create a user.
     *
     * @param realName real name
     * @param username username
     * @param password password
     * @param role     role
     * @return An User object.
     */
    public static User createUser(String realName, String username, String password, UserRoles.Role role) {
        User user = new User();

        user.setRealName(realName);
        user.setUsername(username);
        user.setRole(role);
        user.setEnabled(true);

        try {
            byte[] saltBytes = AuthUtil.createRandomSaltBytes();
            String hashedPassword = AuthUtil.hashPassword(password, saltBytes);

            user.setPassword(hashedPassword);
            user.setSalt(saltBytes);
        } catch (NoSuchAlgorithmException | InvalidKeySpecException ignored) {
        }

        return user;
    }

    /**
     * Checks if a default user is needed.
     */
    public static Boolean isDefaultUserNeeded() throws RuntimeException {
        return new UserService().getAll().isEmpty();
    }

    /**
     * Logs out the currently logged-in user.
     */
    public static void logout() {
        User user = WebSession.get().getUser();

        if (user != null) {
            logger.info("User #" + user.getId() + " [" + user.getRole().toString() + "] has logged out.");
        }

        WebSession.get().invalidate();
        RequestCycle.get().setResponsePage(SignInPage.class);
    }

    /**
     * Creates random bytes.
     */
    public static byte[] createRandomSaltBytes() {
        SecureRandom random = new SecureRandom();
        byte[] saltBytes = new byte[20];

        random.nextBytes(saltBytes);
        return saltBytes;
    }

    /**
     * Hashes a password.
     *
     * @param password a password
     * @param saltBytes random bytes
     * @return A hashed password.
     */
    public static String hashPassword(String password, byte[] saltBytes) throws InvalidKeySpecException,
            NoSuchAlgorithmException {
        PBEKeySpec keySpec = new PBEKeySpec(password.toCharArray(), saltBytes, ITERATIONS, KEY_LENGTH);
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance(ALGORITHM);
        byte[] hash = secretKeyFactory.generateSecret(keySpec).getEncoded();

        return DatatypeConverter.printBase64Binary(hash);
    }

    /**
     * Creates a default user.
     *
     * @return A User object or null.
     */
    public static User createDefaultUser() throws InvalidKeySpecException, NoSuchAlgorithmException, RuntimeException {
        User defaultUser = new User();
        byte[] saltBytes = createRandomSaltBytes();
        String hashedPassword = hashPassword(DefaultUser.PASSWORD, saltBytes);

        if (hashedPassword != null) {
            defaultUser.setRealName(DefaultUser.REAL_NAME);
            defaultUser.setUsername(DefaultUser.USERNAME);
            defaultUser.setPassword(hashedPassword);
            defaultUser.setSalt(saltBytes);
            defaultUser.setEnabled(true);
            defaultUser.setRole(DefaultUser.ROLE);
            logger.info("Default user created");
            return defaultUser;
        }

        return null;
    }

    /**
     * Definition of a default user.
     */
    protected static abstract class DefaultUser {
        /**
         * Real name of default user.
         */
        public static final String REAL_NAME = "Admin User";

        /**
         * Username of default user.
         */
        public static final String USERNAME = "admin";

        /**
         * Password of default user.
         */
        public static final String PASSWORD = "admin";

        /**
         * Role of default user.
         */
        public static final UserRoles.Role ROLE = UserRoles.Role.ADMIN;
    }
}
