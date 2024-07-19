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
     * Delivers bibliography object with a list of bibliography data.
     *
     * @param bibliography a bibliography object
     * @return A bibliography object.
     */
    public Bibliography refreshBibliographyData(Bibliography bibliography) throws RuntimeException {
        EntityManager entityManager = getEntityManager();
        EntityTransaction transaction = null;

        try {
            transaction = entityManager.getTransaction();
            transaction.begin();
            String queryString = "FROM Bibliography b LEFT JOIN FETCH b.bibliographyData WHERE b.id = :id";
            TypedQuery<Bibliography> query = entityManager.createQuery(queryString, Bibliography.class);
            Bibliography result = query.setParameter("id", bibliography.getId()).getSingleResult();
            transaction.commit();

            return result;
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
     * Delivers a list of bibliography data.
     *
     * @param bibliography a bibliography object
     * @return A list of data.
     */
    public List<BibliographyDatum> getBibliographyData(Bibliography bibliography) throws RuntimeException {
        EntityManager entityManager = getEntityManager();
        EntityTransaction transaction = null;

        try {
            transaction = entityManager.getTransaction();
            transaction.begin();
            String queryString = "FROM Bibliography b LEFT JOIN FETCH b.bibliographyData WHERE b.id = :id";
            TypedQuery<Bibliography> query = entityManager.createQuery(queryString, Bibliography.class);
            Bibliography result = query.setParameter("id", bibliography.getId()).getSingleResult();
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

    /**
     * Merges the state of the given bibliography object into the current persistence context.
     *
     * @param entity entity instance
     */
    @Override
    public Bibliography merge(Bibliography entity) throws RuntimeException {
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

            // persist non-persistent bibliography data
            for (BibliographyDatum bibliographyDatum : entity.getBibliographyData()) {
                if (bibliographyDatum.getId() == null) {
                    entityManager.persist(bibliographyDatum);
                }
            }

            Bibliography mergedBibliography = entityManager.merge(entity);
            transaction.commit();
            return mergedBibliography;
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
