package leiapp.entity.big;

import leiapp.data.ExceptionHandler;
import leiapp.data.GenericService;

import javax.persistence.EntityManager;
import javax.persistence.EntityTransaction;
import javax.persistence.TypedQuery;
import java.util.List;

/**
 * A Big data service for data access.
 */
public class BigDataService extends GenericService<BigData> {
    /**
     * Creates a BiG data service.
     */
    public BigDataService() {
        super(BigData.class);
    }

    /**
     * Finds a siglum by a siglum string.
     *
     * @param siglumString a siglum string
     * @return A list of BigData objects.
     */
    public List<BigData> findBySiglum(String siglumString) throws RuntimeException {
        EntityManager entityManager = getEntityManager();
        EntityTransaction transaction = null;

        try {
            transaction = entityManager.getTransaction();
            transaction.begin();
            String queryString = "FROM BigData WHERE leiSiglum = :leiSiglum ORDER BY leiSiglum";
            TypedQuery<BigData> query = getEntityManager().createQuery(queryString, BigData.class);
            List<BigData> resultList = query.setParameter("leiSiglum", siglumString).getResultList();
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
     * Finds a siglum by a string its name starts with.
     *
     * @param siglumStart a siglum string
     * @param maxResults maximum number of results
     * @return A list of BigData objects.
     */
    public List<BigData> findBySiglumStart(String siglumStart, int maxResults) throws RuntimeException {
        EntityManager entityManager = getEntityManager();
        EntityTransaction transaction = null;

        try {
            transaction = entityManager.getTransaction();
            transaction.begin();
            String queryString = "FROM BigData WHERE leiSiglum LIKE :leiSiglum ORDER BY leiSiglum";
            TypedQuery<BigData> query = getEntityManager().createQuery(queryString, BigData.class);
            List<BigData> resultList = query.setParameter("leiSiglum", siglumStart + "%")
                    .setMaxResults(maxResults).getResultList();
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
    public Boolean isRemoved(EntityManager entityManager, BigData entity) {
        return entity.getId() != null && entityManager.find(BigData.class, entity.getId()) == null;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public Boolean isTransient(BigData entity) {
        return entity.getId() == null;
    }
}
