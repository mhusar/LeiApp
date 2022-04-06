package leiapp.user;

import leiapp.auth.UserRoles;
import leiapp.entity.author.AuthorName;
import nl.jqno.equalsverifier.EqualsVerifier;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * Tests for class User.
 */
public class UserTest {
    /**
     * Tests equals and hashCode contract.
     */
    @Test
    public void testEqualsAndHashCodeContract() {
        UserSettings userSettings1 = new UserSettings();
        UserSettings userSettings2 = new UserSettings();

        EqualsVerifier.forClass(User.class).withNonnullFields("uuid")
                .withPrefabValues(UserSettings.class, userSettings1, userSettings2).verify();
    }

    /**
     * Tests getters and setters.
     */
    @Test
    public void testGettersAndSetters() {
        User user = new User();

        user.setId(1);
        user.setUuid("5945c961-e74d-478f-8afe-da53cf4189e3");
        user.setVersion(0L);

        user.setEnabled(Boolean.TRUE);
        user.setPassword("password");
        user.setRealName("John Doe");
        user.setRole(UserRoles.Role.USER);
        user.setUsername("john");

        assertEquals(1, user.getId());
        assertEquals("5945c961-e74d-478f-8afe-da53cf4189e3", user.getUuid());
        assertEquals(0L, user.getVersion());

        assertEquals(Boolean.TRUE, user.getEnabled());
        assertEquals(user.getUsername(), user.getName());
        assertEquals("password", user.getPassword());
        assertEquals("John Doe", user.getRealName());
        assertEquals(UserRoles.Role.USER, user.getRole());
        assertEquals("john", user.getUsername());
    }
}
