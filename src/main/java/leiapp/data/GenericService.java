package leiapp.data;

import javax.persistence.EntityManager;
import javax.persistence.EntityTransaction;
import javax.persistence.TypedQuery;
import java.util.List;
import java.util.function.Predicate;

/**
 * A generic service for data access.
 *
 * @param <E> entity type
 */
public abstract class GenericService<E> {
    /**
     * The entity class.
     */
    private final Class<E> entityClass;

    /**
     * Batch size used for multiple entities.
     */
    private static final int BATCH_SIZE = 25;

    /**
     * Prevent usage of constructor.
     */
    protected GenericService() {
        throw new IllegalStateException();
    }

    /**
     * Creates a GenericService.
     *
     * @param entityClass entity class
     */
    public GenericService(Class<E> entityClass) {
        this.entityClass = entityClass;
    }

    /**
     * Creates an entity manager.
     *
     * @return An entity manager.
     */
    public EntityManager getEntityManager() {
        return EntityManagerListener.createEntityManager();
    }

    /**
     * Makes a list of instances managed and persistent.
     *
     * @param entities a list of entities
     */
    public void batchPersist(List<E> entities) throws RuntimeException {
        EntityManager entityManager = getEntityManager();
        EntityTransaction transaction = null;
        E entity = null;

        try {
            transaction = entityManager.getTransaction();
            transaction.begin();

            for (int i = 0; i < entities.size(); i++) {
                entity = entities.get(i);

                if (i > 0 && i % BATCH_SIZE == 0) {
                    entityManager.flush();
                    entityManager.clear();
                }

                entityManager.persist(entity);
            }

            transaction.commit();
        } catch (RuntimeException e) {
            ExceptionHandler.logException(e, entity);

            if (transaction != null && transaction.isActive()) {
                transaction.rollback();
            }

            ExceptionHandler.handleException(e, entity);
            throw e;
        } finally {
            entityManager.close();
        }
    }

    /**
     * Makes a list of instances managed and persistent.
     *
     * @param entities a list of entities
     * @param predicate a boolean-valued function of an argument
     */
    protected void batchPersist(List<E> entities, Predicate<E> predicate) throws RuntimeException {
        for (E entity : entities) {
            if (!predicate.test(entity)) {
                IllegalArgumentException e = new IllegalArgumentException("Object is invalid.");

                ExceptionHandler.logException(e, entity);
                ExceptionHandler.handleException(e, entity);
                throw e;
            }
        }

        batchPersist(entities);
    }

    /**
     * Finds an entity by its primary key.
     *
     * @param id entity ID
     * @return The found entity instance or null.
     */
    public E find(Integer id) throws RuntimeException {
        EntityManager entityManager = getEntityManager();
        EntityTransaction transaction = null;

        try {
            transaction = entityManager.getTransaction();
            transaction.begin();
            E entity = entityManager.find(entityClass, id);
            transaction.commit();
            return entity;
        } catch (RuntimeException e) {
            ExceptionHandler.logException(e);

            if (transaction != null && transaction.isActive()) {
                transaction.rollback();
            }

            ExceptionHandler.handleException(e);
            throw e;
        } finally {
            entityManager.close();
        }
    }

    /**
     * Delivers a list with all entity instances.
     *
     * @return A list of entity instances.
     */
    public List<E> getAll() throws RuntimeException {
        EntityManager entityManager = getEntityManager();
        EntityTransaction transaction = null;

        try {
            transaction = entityManager.getTransaction();
            transaction.begin();
            TypedQuery<E> query = entityManager.createQuery("FROM " + entityClass.getSimpleName(), entityClass);
            List<E> resultList = query.getResultList();
            transaction.commit();
            return resultList;
        } catch (RuntimeException e) {
            ExceptionHandler.logException(e);

            if (transaction != null && transaction.isActive()) {
                transaction.rollback();
            }

            ExceptionHandler.handleException(e);
            throw e;
        } finally {
            entityManager.close();
        }
    }

    /**
     * Checks if an object is removed.
     *
     * @param entityManager entityManager
     * @param entity entity
     * @return True or false.
     */
    public abstract Boolean isRemoved(EntityManager entityManager, E entity);

    /**
     * Checks if an object is transient.
     *
     * @param entity entity
     * @return True or false
     */
    public abstract Boolean isTransient(E entity);

    /**
     * Merges the state of the given entity into the current persistence context.
     *
     * @param entity entity instance
     */
    public E merge(E entity) throws RuntimeException {
        EntityManager entityManager = getEntityManager();
        EntityTransaction transaction = null;

        if (isTransient(entity)) {
            throw new IllegalArgumentException("Merging a transient entity is not allowed.");
        }

        try {
            transaction = entityManager.getTransaction();
            transaction.begin();

            if (isRemoved(entityManager, entity)) {
                throw new IllegalArgumentException("Merging a removed entity is not allowed.");
            }

            E mergedEntity = entityManager.merge(entity);
            transaction.commit();
            return mergedEntity;
        } catch (RuntimeException e) {
            ExceptionHandler.logException(e, entity);

            if (transaction != null && transaction.isActive()) {
                transaction.rollback();
            }

            ExceptionHandler.handleException(e, entity);
            throw e;
        } finally {
            entityManager.close();
        }
    }

    /**
     * Merges the state of the given entity into the current persistence context.
     *
     * @param entity entity instance
     * @param predicate a boolean-valued function of an argument
     */
    protected E merge(E entity, Predicate<E> predicate) throws RuntimeException {
        if (!predicate.test(entity)) {
            IllegalArgumentException e = new IllegalArgumentException("Object is invalid.");

            ExceptionHandler.logException(e, entity);
            ExceptionHandler.handleException(e, entity);
            throw e;
        }

        return merge(entity);
    }

    /**
     * Makes an instance managed and persistent.
     *
     * @param entity entity instance
     */
    public void persist(E entity) throws RuntimeException {
        EntityManager entityManager = getEntityManager();
        EntityTransaction transaction = null;

        try {
            transaction = entityManager.getTransaction();
            transaction.begin();
            entityManager.persist(entity);
            transaction.commit();
        } catch (RuntimeException e) {
            ExceptionHandler.logException(e, entity);

            if (transaction != null && transaction.isActive()) {
                transaction.rollback();
            }

            ExceptionHandler.handleException(e, entity);
            throw e;
        } finally {
            entityManager.close();
        }
    }

    /**
     * Makes an instance managed and persistent.
     *
     * @param entity entity instance
     * @param predicate a boolean-valued function of an argument
     */
    protected void persist(E entity, Predicate<E> predicate) throws RuntimeException {
        if (!predicate.test(entity)) {
            IllegalArgumentException e = new IllegalArgumentException("Object is invalid.");

            ExceptionHandler.logException(e, entity);
            ExceptionHandler.handleException(e, entity);
            throw e;
        }

        persist(entity);
    }

    /**
     * Refreshes the state of the instance from the database.
     *
     * @param entity entity instance
     */
    public void refresh(E entity) throws RuntimeException {
        EntityManager entityManager = getEntityManager();
        EntityTransaction transaction = null;

        if (isTransient(entity)) {
            throw new IllegalArgumentException("Refreshing a transient entity is not allowed.");
        }

        try {
            transaction = entityManager.getTransaction();
            transaction.begin();

            if (isRemoved(entityManager, entity)) {
                throw new IllegalArgumentException("Refreshing a removed entity is not allowed.");
            }

            entityManager.refresh(entityManager.contains(entity) ? entity : entityManager.merge(entity));
            transaction.commit();
        } catch (RuntimeException e) {
            ExceptionHandler.logException(e, entity);

            if (transaction != null && transaction.isActive()) {
                transaction.rollback();
            }

            ExceptionHandler.handleException(e, entity);
            throw e;
        } finally {
            entityManager.close();
        }
    }

    /**
     * Removes the entity instance.
     *
     * @param entity entity instance
     */
    public void remove(E entity) throws RuntimeException {
        EntityManager entityManager = getEntityManager();
        EntityTransaction transaction = null;

        if (isTransient(entity)) {
            throw new IllegalArgumentException("Removing a transient entity is not allowed.");
        }

        try {
            transaction = entityManager.getTransaction();
            transaction.begin();

            if (isRemoved(entityManager, entity)) {
                throw new IllegalArgumentException("Removing an already removed entity is not allowed.");
            }

            entityManager.remove(entityManager.contains(entity) ? entity : entityManager.merge(entity));
            transaction.commit();
        } catch (RuntimeException e) {
            ExceptionHandler.logException(e, entity);

            if (transaction != null && transaction.isActive()) {
                transaction.rollback();
            }

            ExceptionHandler.handleException(e, entity);
            throw e;
        } finally {
            entityManager.close();
        }
    }
}
