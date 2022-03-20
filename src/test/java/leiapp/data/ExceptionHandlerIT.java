package leiapp.data;

import leiapp.test.WicketTestCase;
import org.apache.wicket.RestartResponseAtInterceptPageException;
import org.apache.wicket.util.tester.WicketTester;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;

/**
 * Integration tests for class ExceptionHandler.
 */
public class ExceptionHandlerIT extends WicketTestCase {
    /**
     * Tests method getUserId().
     *
     * @see ExceptionHandler#getUserId()
     */
    @Test
    public void getUserId() {
        assertNull(ExceptionHandler.getUserId());
    }

    /**
     * Tests method handleException(handleException).
     *
     * @see ExceptionHandler#handleException(RuntimeException)
     */
    @Test
    public void testHandleException1() {
        try {
            new WicketTester(getWebApplication());
            assertThrows(RestartResponseAtInterceptPageException.class, () -> ExceptionHandler
                    .handleException(new RuntimeException()));
        } catch (Exception ignored) {
        }
    }

    /**
     * Tests method handleException(handleException, Object).
     *
     * @see ExceptionHandler#handleException(RuntimeException, Object)
     */
    @Test
    public void testHandleException2() {
        try {
            new WicketTester(getWebApplication());
            assertThrows(RestartResponseAtInterceptPageException.class, () -> ExceptionHandler
                    .handleException(new RuntimeException(), new Object()));
        } catch (Exception ignored) {
        }
    }
}
