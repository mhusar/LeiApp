package leiapp.util;


import leiapp.test.TestCase;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Test class for class ToStringBuilder.
 */
public class ToStringBuilderTest extends TestCase {
    /**
     * Tests method build(Object, Integer).
     *
     * @see ToStringBuilder#build(Object, Integer)
     */
    @Test
    public void testBuild() {
        assertTrue(ToStringBuilder.build("", 1).startsWith("String#1"));
    }

    /**
     * Tests method build(Object, Integer).
     *
     * @see ToStringBuilder#build(Object, Integer)
     */
    @Test
    public void testBuild2() {
        loggingOff();
        assertEquals(ToStringBuilder.build(new Object(), 1), ("Object#1"));
        loggingOn();
    }
}
