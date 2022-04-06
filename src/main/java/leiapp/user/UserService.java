package leiapp.user;

import leiapp.data.ExceptionHandler;
import leiapp.data.GenericService;

import javax.persistence.EntityManager;
import javax.persistence.EntityTransaction;
import javax.persistence.TypedQuery;
import java.util.List;

/**
 * A user service for data access.
 */
public class UserService extends GenericService<User> {
    /**
     * Creates a user service.
     */
    public UserService() {
        super(User.class);
    }

    /**
     * Finds a user by its real name.
     *
     * @param realName real name
     * @return A User object or null.
     */
    public User findByRealName(String realName) throws RuntimeException {
        EntityManager entityManager = getEntityManager();
        EntityTransaction transaction = null;

        try {
            transaction = entityManager.getTransaction();
            transaction.begin();
            TypedQuery<User> query = getEntityManager()
                    .createQuery("FROM User WHERE realName = :realName ORDER BY realName", User.class);
            List<User> resultList = query.setParameter("realName", realName).getResultList();
            transaction.commit();

            if (resultList.isEmpty()) {
                return null;
            } else {
                return resultList.get(0);
            }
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
     * Finds a user by username.
     *
     * @param username username
     * @return A User object or null.
     */
    public User findByUsername(String username) throws RuntimeException {
        EntityManager entityManager = getEntityManager();
        EntityTransaction transaction = null;

        try {
            transaction = entityManager.getTransaction();
            transaction.begin();
            TypedQuery<User> query = getEntityManager()
                    .createQuery("FROM User WHERE username = :username ORDER BY realName", User.class);
            List<User> resultList = query.setParameter("username", username).getResultList();
            transaction.commit();

            if (resultList.isEmpty()) {
                return null;
            } else {
                return resultList.get(0);
            }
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
     * {@inheritDoc}
     */
    @Override
    public Boolean isRemoved(EntityManager entityManager, User user) {
        return user.getId() != null && entityManager.find(User.class, user.getId()) == null;
    }

    /**
     * {@inheritDoc}
     */
    public Boolean isTransient(User user) {
        return user.getId() == null;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public User merge(User user) throws RuntimeException {
        EntityManager entityManager = getEntityManager();
        EntityTransaction transaction = null;

        if (isTransient(user)) {
            throw new IllegalArgumentException("Merging a transient entity is not allowed.");
        }

        try {
            transaction = entityManager.getTransaction();
            transaction.begin();

            if (isRemoved(entityManager, user)) {
                throw new IllegalArgumentException("Merging a removed entity is not allowed.");
            }

            user.setSettings(entityManager.merge(user.getSettings()));
            User mergedUser = entityManager.merge(user);
            transaction.commit();
            return mergedUser;
        } catch (RuntimeException e) {
            ExceptionHandler.logException(e, user);

            if (transaction != null && transaction.isActive()) {
                transaction.rollback();
            }

            ExceptionHandler.handleException(e, user);
            throw e;
        } finally {
            entityManager.close();
        }
    }
}
