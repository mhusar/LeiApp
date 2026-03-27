package leiapp.entity.stamp;

import leiapp.data.ExceptionHandler;
import leiapp.data.GenericService;

import javax.persistence.EntityManager;
import javax.persistence.EntityTransaction;
import javax.persistence.TypedQuery;
import java.util.List;

/**
 * A stamp service for data access.
 */
public class StampService extends GenericService<Stamp> {
    /**
     * Creates a stamp service.
     */
    public StampService() {
        super(Stamp.class);
    }

    /**
     * Finds a stamp by its text property.
     *
     * @param text       a string
     * @return A list of stamp objects.
     */
    public List<Stamp> findByText(String text) throws RuntimeException {
        EntityManager entityManager = getEntityManager();
        EntityTransaction transaction = null;

        try {
            transaction = entityManager.getTransaction();
            transaction.begin();
            TypedQuery<Stamp> query = entityManager
                    .createQuery("FROM Stamp WHERE text = :text ORDER BY text", Stamp.class);
            List<Stamp> resultList = query.setParameter("text", text).getResultList();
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
     * {@inheritDoc}
     */
    @Override
    public Boolean isRemoved(EntityManager entityManager, Stamp stamp) {
        return stamp.getId() != null && entityManager.find(Stamp.class, stamp.getId()) == null;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public Boolean isTransient(Stamp stamp) {
        return stamp.getId() == null;
    }
}

