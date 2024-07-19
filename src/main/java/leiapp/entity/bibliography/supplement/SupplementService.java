package leiapp.entity.bibliography.supplement;

import leiapp.data.ExceptionHandler;
import leiapp.data.GenericService;
import leiapp.entity.bibliography.Bibliography;
import leiapp.entity.bibliography.BibliographyOrigin;
import leiapp.entity.stamp.Stamp;

import javax.persistence.EntityManager;
import javax.persistence.EntityTransaction;
import javax.persistence.NoResultException;
import javax.persistence.TypedQuery;
import java.util.List;

/**
 * A bibliography supplement service for data access.
 */
public class SupplementService extends GenericService<Supplement> {
    /**
     * Creates a bibliography supplement service.
     */
    public SupplementService() {
        super(Supplement.class);
    }

    /**
     * Finds supplement objects by origin, siglum and description.
     *
     * @param origin a bibliography origin
     * @param siglum a siglum
     * @param description a description
     * @return A list of supplements.
     */
    public List<Supplement> findByOriginSiglumAndDescription(BibliographyOrigin.Origin origin, String siglum,
                                                             String description) {
        EntityManager entityManager = getEntityManager();
        EntityTransaction transaction = null;

        try {
            transaction = entityManager.getTransaction();
            transaction.begin();
            String queryString = "FROM Supplement WHERE origin = :origin AND siglum = :siglum "
                + "AND description = :description";
            TypedQuery<Supplement> query = getEntityManager().createQuery(queryString, Supplement.class);
            List<Supplement> resultList = query.setParameter("origin", origin).setParameter("siglum", siglum)
                    .setParameter("description", description).getResultList();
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
     * @param maxResults  maximum number of results
     * @return A list of bibliography datum entries.
     */
    public List<Supplement> findBySiglumStart(String siglumStart, int maxResults) throws RuntimeException {
        EntityManager entityManager = getEntityManager();
        EntityTransaction transaction = null;

        try {
            transaction = entityManager.getTransaction();
            transaction.begin();
            String queryString = "FROM Supplement WHERE siglum LIKE :siglum ORDER BY siglum";
            TypedQuery<Supplement> query = getEntityManager().createQuery(queryString, Supplement.class);
            List<Supplement> resultList = query.setParameter("siglum", siglumStart + "%")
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
     * Returns bibliography objects of a supplement entity.
     *
     * @param entity a supplement entity
     * @return A list of bibliography objects.
     */
    public List<Bibliography> getBibliographies(Supplement entity) {
        EntityManager entityManager = getEntityManager();
        EntityTransaction transaction = null;

        try {
            transaction = entityManager.getTransaction();
            transaction.begin();

            String queryString = "SELECT s FROM Supplement s LEFT JOIN FETCH s.bibliographies WHERE s = :entity";
            Supplement supplement = entityManager.createQuery(queryString, Supplement.class)
                    .setParameter("entity", entity).getSingleResult();

            transaction.commit();
            return supplement.getBibliographies();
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
     * Returns stamp objects of a supplement entity.
     *
     * @param entity a supplement entity
     * @return A list of stamp objects.
     */
    public List<Stamp> getStamps(Supplement entity) {
        EntityManager entityManager = getEntityManager();
        EntityTransaction transaction = null;

        try {
            transaction = entityManager.getTransaction();
            transaction.begin();

            String queryString = "SELECT s FROM Supplement s LEFT JOIN FETCH s.stamps WHERE s = :entity";
            Supplement supplement = entityManager.createQuery(queryString, Supplement.class)
                    .setParameter("entity", entity).getSingleResult();

            transaction.commit();
            return supplement.getStamps();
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
     * Finds a supplement entity by its primary key and initializes its collections.
     *
     * @param id supplement ID
     * @return A supplement object or null.
     */
    public Supplement initialize(Integer id) throws RuntimeException {
        EntityManager entityManager = getEntityManager();
        EntityTransaction transaction = null;

        try {
            transaction = entityManager.getTransaction();
            transaction.begin();

            String queryString = "SELECT s FROM Supplement s LEFT JOIN FETCH s.stamps "
                    + "WHERE s.id = :id";
            Supplement result = entityManager.createQuery(queryString, Supplement.class)
                    .setParameter("id", id).getSingleResult();
            transaction.commit();

            return result;
        } catch (NoResultException e) {
            if (transaction != null && transaction.isActive()) {
                transaction.rollback();
            }

            return null;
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
    public Boolean isRemoved(EntityManager entityManager, Supplement entity) {
        return entity.getId() != null && entityManager.find(Supplement.class, entity.getId()) == null;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public Boolean isTransient(Supplement entity) {
        return entity.getId() == null;
    }
}
