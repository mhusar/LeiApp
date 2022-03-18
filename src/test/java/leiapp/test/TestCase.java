package leiapp.test;

import ch.qos.logback.classic.Level;
import ch.qos.logback.classic.Logger;
import leiapp.data.EntityManagerListener;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.slf4j.LoggerFactory;

import java.io.OutputStream;
import java.io.PrintStream;

/**
 * Parent convenience class for test cases.
 */
public class TestCase {
    /**
     * Creates an entity manager factory for testing.
     */
    @BeforeAll
    static void setup() {
        EntityManagerListener.create("persistence-test-unit");
    }

    /**
     * Destroys an entity manager factory.
     */
    @AfterAll
    static void teardown() {
        EntityManagerListener.destroy();
    }

    /**
     * Stores the original System.err.
     */
    private final PrintStream err = System.err;

    /**
     * Disables logging and printing to System.err.
     */
    protected void loggingOff() {
        Logger rootLogger = (Logger) LoggerFactory.getLogger(Logger.ROOT_LOGGER_NAME);

        // disable logging
        rootLogger.setLevel(Level.OFF);
        // ignore e.printStackTrace();
        System.setErr(new PrintStream(new OutputStream() {
            public void write(int i) {
            }
        }));
    }

    /**
     * Enables logging and printing to System.err.
     */
    protected void loggingOn() {
        Logger rootLogger = (Logger) LoggerFactory.getLogger(Logger.ROOT_LOGGER_NAME);

        rootLogger.setLevel(Level.WARN);
        System.setErr(err);
    }
}
