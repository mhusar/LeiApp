package leiapp.entity.author;

import nl.jqno.equalsverifier.EqualsVerifier;
import org.junit.jupiter.api.Test;

/**
 * Tests for class Author.
 */
public class AuthorTest {
    /**
     * Tests equals and hashCode contract.
     */
    @Test
    public void testEqualsAndHashCodeContract() {
        EqualsVerifier.forClass(Author.class).withNonnullFields("uuid").verify();
    }
}
