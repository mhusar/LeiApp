package leiapp.test;

import leiapp.WebApplication;
import leiapp.data.EntityManagerListener;
import org.apache.wicket.RuntimeConfigurationType;
import org.apache.wicket.request.cycle.RequestCycle;
import org.eclipse.jetty.server.Server;
import org.eclipse.jetty.webapp.WebAppContext;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;

/**
 * Parent convenience class for Wicket test cases.
 */
public class WicketTestCase {
    /**
     * Application server.
     */
    private static Server server;

    /**
     * Web application.
     */
    private static WebApplication webApplication;

    /***
     * Executed before all tests.
     */
    @BeforeAll
    static void setup() throws Exception {
        server = new Server();
        WebAppContext webAppContext = new WebAppContext();
        webApplication = new WebApplication();

        webAppContext.setContextPath("/");
        webAppContext.setWar("target/classes/WEB-INF/web.xml");
        webAppContext.addEventListener(new EntityManagerListener("persistence-test-unit"));
        server.setHandler(webAppContext);
        server.start();
        webApplication.setConfigurationType(RuntimeConfigurationType.DEVELOPMENT);
    }

    /***
     * Executed after all tests.
     */
    @AfterAll
    static void teardown() throws Exception {
        RequestCycle.get().detach();
        server.stop();
    }

    /**
     * Returns the web application.
     *
     * @return A WebApplication object.
     */
    public static WebApplication getWebApplication() {
        return webApplication;
    }
}
