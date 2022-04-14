package leiapp.entity.geography;

import leiapp.data.ExceptionHandler;
import leiapp.data.GenericService;

import javax.persistence.EntityManager;
import javax.persistence.EntityTransaction;
import java.util.List;

/**
 * A language geometry service for data access.
 */
public class LanguageGeographyService extends GenericService<LanguageGeography> {
    /**
     * Creates a language geometry service.
     */
    public LanguageGeographyService() {
        super(LanguageGeography.class);
    }

    /**
     * Finds a language geography entity by its primary key and initializes its collections.
     *
     * @param id language geography ID
     * @return A language geography object or null.
     */
    public LanguageGeography initialize(Integer id) throws RuntimeException {
        EntityManager entityManager = getEntityManager();
        EntityTransaction transaction = null;

        try {
            transaction = entityManager.getTransaction();
            transaction.begin();

            String queryString = "SELECT l FROM LanguageGeography l LEFT JOIN FETCH l.wikidataEntities "
                    + "WHERE l.id = :id";
            List<LanguageGeography> resultList = entityManager.createQuery(queryString, LanguageGeography.class)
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
    public Boolean isRemoved(EntityManager entityManager, LanguageGeography languageGeography) {
        return languageGeography.getId() != null
                && entityManager.find(LanguageGeography.class, languageGeography.getId()) == null;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public Boolean isTransient(LanguageGeography languageGeography) {
        return languageGeography.getId() == null;
    }
}
