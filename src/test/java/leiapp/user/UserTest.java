package leiapp.user;

import nl.jqno.equalsverifier.EqualsVerifier;
import org.junit.jupiter.api.Test;

/**
 * Tests for class User.
 */
public class UserTest {
    /**
     * Tests equals and hashCode contract.
     */
    @Test
    public void testEqualsAndHashCodeContract() {
        EqualsVerifier.forClass(User.class).withNonnullFields("uuid").verify();
    }
}
