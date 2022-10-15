package leiapp.entity.bibliography;

import leiapp.data.ExceptionHandler;
import leiapp.data.GenericService;

import javax.persistence.EntityManager;
import javax.persistence.EntityTransaction;
import javax.persistence.TypedQuery;
import java.util.List;

/**
 * A bibliography service for data access.
 */
public class BibliographyService extends GenericService<Bibliography> {
    /**
     * Creates a bibliography service.
     */
    public BibliographyService() {
        super(Bibliography.class);
    }

    /**
     * Finds a siglum by a string its name starts with.
     *
     * @param siglumStart a siglum string
     * @param maxResults maximum number of results
     * @return A list of bibliography entries.
     */
    public List<Bibliography> findBySiglumStart(String siglumStart, int maxResults) throws RuntimeException {
        EntityManager entityManager = getEntityManager();
        EntityTransaction transaction = null;

        try {
            transaction = entityManager.getTransaction();
            transaction.begin();
            String queryString = "FROM Bibliography WHERE leiSiglum LIKE :leiSiglum ORDER BY leiSiglum";
            TypedQuery<Bibliography> query = getEntityManager().createQuery(queryString, Bibliography.class);
            List<Bibliography> resultList = query.setParameter("leiSiglum", siglumStart + "%")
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
    public Boolean isRemoved(EntityManager entityManager, Bibliography entity) {
        return entity.getId() != null && entityManager.find(Bibliography.class, entity.getId()) == null;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public Boolean isTransient(Bibliography entity) {
        return entity.getId() == null;
    }
}
