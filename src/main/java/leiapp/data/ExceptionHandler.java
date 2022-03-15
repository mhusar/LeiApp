package leiapp.data;

import org.apache.wicket.RestartResponseException;
import org.apache.wicket.request.cycle.RequestCycle;

import java.lang.reflect.Field;

/**
 * Handles exceptions by displaying an error page with useful information.
 */
public class ExceptionHandler {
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
    public static String getIdentifier(Object entity) {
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
