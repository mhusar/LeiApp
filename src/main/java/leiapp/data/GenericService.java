package leiapp.data;

import javax.persistence.EntityManager;
import javax.persistence.EntityTransaction;
import javax.persistence.TypedQuery;
import java.lang.reflect.ParameterizedType;
import java.util.List;

/**
 * A generic service for data access.
 *
 * @param <E> entity type
 */
public class GenericService<E> {
    /**
     * The object class.
     */
    private final Class<E> entityClass;

    /**
     * Creates a GenericService.
     */
    @SuppressWarnings("unchecked")
    public GenericService() {
        ParameterizedType genericSuperclass = (ParameterizedType) getClass().getGenericSuperclass();
        entityClass = (Class<E>) genericSuperclass.getActualTypeArguments()[0];
    }

    /**
     * Creates an entity manager.
     *
     * @return An entity manager.
     */
    protected EntityManager getEntityManager()  {
        return EntityManagerListener.createEntityManager();
    }

    /**
     * Removes the entity instance.
     *
     * @param entity entity instance
     */
    public void remove(E entity) throws RuntimeException {
        EntityManager entityManager = getEntityManager();
        EntityTransaction transaction = null;

        try {
            transaction = entityManager.getTransaction();
            transaction.begin();
            entityManager.remove(entityManager.merge(entity));
            transaction.commit();
        } catch (RuntimeException e) {
            e.printStackTrace();

            if (transaction != null && transaction.isActive()) {
                transaction.rollback();
            }

            ExceptionHandler.handleException(e, entity);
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
            e.printStackTrace();

            if (transaction != null && transaction.isActive()) {
                transaction.rollback();
            }

            ExceptionHandler.handleException(e);
            return null;
        } finally {
            entityManager.close();
        }
    }

    /**
     * Finds an entity by its primary key.
     *
     * @param id ID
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
            e.printStackTrace();

            if (transaction != null && transaction.isActive()) {
                transaction.rollback();
            }

            ExceptionHandler.handleException(e);
            return null;
        } finally {
            entityManager.close();
        }
    }

    /**
     * Merges the state of the given entity into the current persistence context.
     *
     * @param entity entity instance
     * @return The managed instance the state was merged to.
     */
    public E merge(E entity) throws RuntimeException {
        EntityManager entityManager = getEntityManager();
        EntityTransaction transaction = null;
        E mergedObject;

        try {
            transaction = entityManager.getTransaction();
            transaction.begin();
            mergedObject = entityManager.merge(entity);
            transaction.commit();
            return mergedObject;
        } catch (RuntimeException e) {
            e.printStackTrace();

            if (transaction != null && transaction.isActive()) {
                transaction.rollback();
            }

            ExceptionHandler.handleException(e, entity);
            return null;
        } finally {
            entityManager.close();
        }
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
            e.printStackTrace();

            if (transaction != null && transaction.isActive()) {
                transaction.rollback();
            }

            ExceptionHandler.handleException(e, entity);
        } finally {
            entityManager.close();
        }
    }

    /**
     * Refreshes the state of the instance from the database.
     *
     * @param entity entity instance
     */
    public void refresh(E entity) throws RuntimeException {
        EntityManager entityManager = getEntityManager();
        EntityTransaction transaction = null;

        try {
            transaction = entityManager.getTransaction();
            transaction.begin();
            entityManager.refresh(entityManager.merge(entity));
            transaction.commit();
        } catch (RuntimeException e) {
            e.printStackTrace();

            if (transaction != null && transaction.isActive()) {
                transaction.rollback();
            }

            ExceptionHandler.handleException(e, entity);
        } finally {
            entityManager.close();
        }
    }
}
