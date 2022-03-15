package leiapp.test;

import ch.qos.logback.classic.Level;
import ch.qos.logback.classic.Logger;
import org.slf4j.LoggerFactory;

import java.io.OutputStream;
import java.io.PrintStream;

/**
 * Parent convenience class for test cases.
 */
public class TestCase {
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
