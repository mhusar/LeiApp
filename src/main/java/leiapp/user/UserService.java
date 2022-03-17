package leiapp.user;

import leiapp.auth.AuthHelper;
import leiapp.auth.UserRoles;
import leiapp.data.ExceptionHandler;
import leiapp.data.GenericService;

import javax.persistence.EntityManager;
import javax.persistence.EntityTransaction;
import javax.persistence.TypedQuery;
import java.security.NoSuchAlgorithmException;
import java.security.spec.InvalidKeySpecException;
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
     * Convenience method to create a user.
     *
     * @param realName real name
     * @param username username
     * @param password password
     * @param role     role
     * @return An User object.
     */
    public User createUser(String realName, String username, String password, UserRoles.Role role) {
        User user = new User();

        user.setRealName(realName);
        user.setUsername(username);
        user.setRole(role);
        user.setEnabled(true);

        try {
            byte[] saltBytes = AuthHelper.createRandomSaltBytes();
            String hashedPassword = AuthHelper.hashPassword(password, saltBytes);

            user.setPassword(hashedPassword);
            user.setSalt(saltBytes);
        } catch (NoSuchAlgorithmException | InvalidKeySpecException ignored) {
        }

        return user;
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
            return null;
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
            return null;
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
}
