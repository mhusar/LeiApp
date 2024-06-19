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
     * Delivers a list of bibliography data.
     *
     * @return A list of data.
     */
    public List<BibliographyDatum> getBibliographyData(Integer bibliographyId) throws RuntimeException {
        EntityManager entityManager = getEntityManager();
        EntityTransaction transaction = null;

        try {
            transaction = entityManager.getTransaction();
            transaction.begin();
            String queryString = "FROM Bibliography b LEFT JOIN FETCH b.bibliographyData WHERE b.id = :id";
            TypedQuery<Bibliography> query = entityManager.createQuery(queryString, Bibliography.class);
            Bibliography result = query.setParameter("id", bibliographyId).getSingleResult();
            transaction.commit();

            return result.getBibliographyData();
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
