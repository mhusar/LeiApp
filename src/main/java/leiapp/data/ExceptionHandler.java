package leiapp.data;

import leiapp.WebApplication;
import leiapp.auth.WebSession;
import org.apache.wicket.RestartResponseException;
import org.apache.wicket.request.cycle.RequestCycle;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.lang.reflect.Field;

/**
 * Handles exceptions by displaying an error page with useful information.
 */
public class ExceptionHandler {
    /**
     * A logger named corresponding to this class.
     */
    private static final Logger logger = LoggerFactory.getLogger(ExceptionHandler.class);

    /**
     * Extracts the name of an entity.
     *
     * @param entity entity
     * @return A name string or null.
     */
    public static String getEntityName(Object entity) {
        return entity.getClass().getCanonicalName();
    }

    /**
     * Extracts the identifier of an entity.
     *
     * @param entity entity
     * @return A number string or null.
     */
    public static String getEntityIdentifier(Object entity) {
        try {
            Field field = entity.getClass().getDeclaredField("id");

            // access private field
            field.setAccessible(true);
            String identifier = String.valueOf(field.get(entity));
            field.setAccessible(false);

            return identifier;
        } catch (NoSuchFieldException | SecurityException | IllegalArgumentException | IllegalAccessException ignored) {
        }

        return null;
    }

    /**
     * Returns the ID of the user in action.
     *
     * @return The ID of a user.
     */
    private static Integer getUserId() {
        if (WebApplication.exists() && WebSession.get().isSignedIn()) {
            return WebSession.get().getUser().getId();
        }

        return null;
    }

    /**
     * Logs an exception with extra information.
     *
     * @param exception an exception
     */
    public static void logException(RuntimeException exception) {
        Integer userId = getUserId();
        String message = String.format("%s [userId=%s]", exception.getClass().getCanonicalName(), userId);

        logger.error(message, exception);
    }

    /**
     * Logs an exception with extra information.
     *
     * @param exception an exception
     * @param entity an involved entity
     */
    public static void logException(RuntimeException exception, Object entity) {
        Integer userId = getUserId();
        String entityName = getEntityName(entity);
        String entityId = getEntityIdentifier(entity);
        String message = String.format("%s [userId=%s, entityName=%s, entityId=%s]",
                exception.getClass().getCanonicalName(), userId, entityName, entityId);

        logger.error(message, exception);
    }

    /**
     * Handles an exception by displaying an error page.
     *
     * @param exception exception
     */
    public static void handleException(RuntimeException exception) throws RuntimeException {
        if (RequestCycle.get() != null) {
            throw new RestartResponseException(new ExceptionErrorPage(exception));
        } else {
            throw exception;
        }
    }

    /**
     * Handles an exception by displaying an error page.
     *
     * @param exception exception
     * @param entity    entity
     */
    public static void handleException(RuntimeException exception, Object entity) throws RuntimeException {
        if (RequestCycle.get() != null) {
            throw new RestartResponseException(new ExceptionErrorPage(exception, entity));
        } else {
            throw exception;
        }
    }
}
