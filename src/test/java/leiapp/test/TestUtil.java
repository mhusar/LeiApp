package leiapp.test;

import leiapp.auth.AuthUtil;
import leiapp.auth.UserRoles;
import leiapp.user.User;
import leiapp.user.UserSettings;

/**
 * Helper class for tests.
 */
public class TestUtil {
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
        UserSettings userSettings = new UserSettings();

        user.setRealName(realName);
        user.setUsername(username);
        user.setRole(role);
        user.setEnabled(true);
        userSettings.setUser(user);
        user.setSettings(userSettings);

        try {
            byte[] saltBytes = AuthUtil.createRandomSaltBytes();
            String hashedPassword = AuthUtil.hashPassword(password, saltBytes);

            user.setPassword(hashedPassword);
            user.setSalt(saltBytes);
        } catch (Exception ignored) {
        }

        return user;
    }
}
