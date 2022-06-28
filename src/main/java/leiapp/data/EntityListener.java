package leiapp.data;

import leiapp.WebApplication;
import leiapp.auth.WebSession;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import javax.persistence.*;
import java.lang.reflect.Field;

/**
 * Listener for persistence layer events.
 */
public class EntityListener {
    /**
     * A logger named corresponding to this class.
     */
    private static Logger logger;

    /**
     * Creates an entity listener.
     */
    public EntityListener() {
        logger = LoggerFactory.getLogger(EntityListener.class);
    }

    /**
     * Creates an entity listener.
     *
     * @param logger a custom logger
     */
    public EntityListener(Logger logger) {
        EntityListener.logger = logger;
    }

    /**
     * Extracts the name of an entity.
     *
     * @param entity entity
     * @return A name string or null.
     */
    protected String getEntityName(Object entity) {
        return entity.getClass().getCanonicalName();
    }

    /**
     * Extracts the identifier of an entity.
     *
     * @param entity entity
     * @return A number string or "null" or null.
     */
    protected String getEntityIdentifier(Object entity) {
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
     * Logs an event.
     *
     * @param event  an event
     * @param userId ID of a user
     * @param entity an entity
     */
    private void logEvent(String event, int userId, Object entity) {
        String entityName = getEntityName(entity);
        String entityId = getEntityIdentifier(entity);

        logger.info(String.format("%s [userId=%s, entityName=%s, entityId=%s, entity=%s]", event, userId, entityName,
                entityId, entity));
    }

    /**
     * Logs a POST_LOAD event.
     *
     * @param userId ID of a user
     * @param entity an entity
     */
    private void logPostLoadEvent(int userId, Object entity) {
        String entityName = getEntityName(entity);
        String entityId = getEntityIdentifier(entity);
        String event = Event.POST_LOAD;

        logger.debug(String.format("%s [userId=%s, entityName=%s, entityId=%s, entity=%s]", event, userId, entityName,
                entityId, entity));
    }

    /**
     * Returns the ID of the user in action.
     *
     * @return The ID of a user.
     */
    private Integer getUserId() {
        if (WebApplication.exists() && WebSession.get().isSignedIn()) {
            return WebSession.get().getUser().getId();
        }

        return null;
    }

    /**
     * Callback method for PRE_PERSIST event.
     *
     * @param entity an entity
     */
    @PrePersist
    public void prePersist(Object entity) {
        Integer userId = getUserId();

        if (userId != null) {
            logEvent(Event.PRE_PERSIST, userId, entity);
        }
    }

    /**
     * Callback method for PRE_REMOVE event.
     *
     * @param entity an entity
     */
    @PreRemove
    public void preRemove(Object entity) {
        Integer userId = getUserId();

        if (userId != null) {
            logEvent(Event.PRE_REMOVE, userId, entity);
        }
    }

    /**
     * Callback method for PRE_UPDATE event.
     *
     * @param entity an entity
     */
    @PreUpdate
    public void preUpdate(Object entity) {
        Integer userId = getUserId();

        if (userId != null) {
            logEvent(Event.PRE_UPDATE, userId, entity);
        }
    }

    /**
     * Callback method for POST_LOAD event.
     *
     * @param entity an entity
     */
    @PostLoad
    public void postLoad(Object entity) {
        if (logger.isDebugEnabled()) {
            Integer userId = getUserId();

            if (userId != null) {
                logPostLoadEvent(userId, entity);
            }
        }
    }

    /**
     * Callback method for POST_PERSIST event.
     *
     * @param entity an entity
     */
    @PostPersist
    public void postPersist(Object entity) {
        Integer userId = getUserId();

        if (userId != null) {
            logEvent(Event.POST_PERSIST, userId, entity);
        }
    }

    /**
     * Callback method for POST_REMOVE event.
     *
     * @param entity an entity
     */
    @PostRemove
    public void postRemove(Object entity) {
        Integer userId = getUserId();

        if (userId != null) {
            logEvent(Event.POST_REMOVE, userId, entity);
        }
    }

    /**
     * Callback method for POST_UPDATE event.
     *
     * @param entity an entity
     */
    @PostUpdate
    public void postUpdate(Object entity) {
        Integer userId = getUserId();

        if (userId != null) {
            logEvent(Event.POST_UPDATE, userId, entity);
        }
    }

    /**
     * String constants for persistence events.
     */
    public static class Event {
        public static final String PRE_PERSIST = "PRE_PERSIST";
        public static final String PRE_UPDATE = "PRE_UPDATE";
        public static final String PRE_REMOVE = "PRE_REMOVE";
        public static final String POST_LOAD = "POST_LOAD";
        public static final String POST_REMOVE = "POST_REMOVE";
        public static final String POST_PERSIST = "POST_PERSIST";
        public static final String POST_UPDATE = "POST_UPDATE";
    }
}
