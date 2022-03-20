package leiapp.data;

import leiapp.test.TestCase;
import org.junit.jupiter.api.Test;

import javax.persistence.EntityManager;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Modifier;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Tests for class GenericService.
 */
public class GenericServiceTest extends TestCase {
    /**
     * Tests constructor ExceptionErrorPage().
     */
    @Test
    public void testPrivateConstructor() throws NoSuchMethodException {
        Constructor<TestGenericService> constructor = TestGenericService.class.getDeclaredConstructor();
        assertTrue(Modifier.isPrivate(constructor.getModifiers()));
        constructor.setAccessible(true);

        try {
            assertThrows(InvocationTargetException.class, constructor::newInstance);
        } catch (IllegalStateException ignored) {
        }
    }

    /**
     * Test class created to make parent protected constructor testable.
     */
    private static class TestGenericService extends GenericService<Object> {
        /**
         * Creates a GenericService.
         */
        private TestGenericService() {
            super();
        }

        /**
         * Checks if an object is removed.
         *
         * @param entityManager entityManager
         * @param entity entity
         * @return True or false.
         */
        public Boolean isRemoved(EntityManager entityManager, Object entity) {
            return Boolean.FALSE;
        }

        /**
         * Checks if an object is transient.
         *
         * @param entity entity
         * @return True or false
         */
        public Boolean isTransient(Object entity) {
            return Boolean.FALSE;
        }
    }
}
