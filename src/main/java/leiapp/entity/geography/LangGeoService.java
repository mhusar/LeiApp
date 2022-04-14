package leiapp.entity.geography;

import leiapp.data.ExceptionHandler;
import leiapp.data.GenericService;

import javax.persistence.EntityManager;
import javax.persistence.EntityTransaction;
import java.util.List;

/**
 * A language geometry service for data access.
 */
public class LangGeoService extends GenericService<LangGeo> {
    /**
     * Creates a language geometry service.
     */
    public LangGeoService() {
        super(LangGeo.class);
    }

    /**
     * Finds a language geography entity by its primary key and initializes its collections.
     *
     * @param id language geography ID
     * @return A language geography object or null.
     */
    public LangGeo initialize(Integer id) throws RuntimeException {
        EntityManager entityManager = getEntityManager();
        EntityTransaction transaction = null;

        try {
            transaction = entityManager.getTransaction();
            transaction.begin();

            String queryString = "SELECT l FROM LangGeo l LEFT JOIN FETCH l.wikidataEntities "
                    + "WHERE l.id = :id";
            List<LangGeo> resultList = entityManager.createQuery(queryString, LangGeo.class)
                    .setParameter("id", id).getResultList();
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
    public Boolean isRemoved(EntityManager entityManager, LangGeo langGeo) {
        return langGeo.getId() != null && entityManager.find(LangGeo.class, langGeo.getId()) == null;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public Boolean isTransient(LangGeo langGeo) {
        return langGeo.getId() == null;
    }
}
