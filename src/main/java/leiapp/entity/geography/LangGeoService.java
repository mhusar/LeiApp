package leiapp.entity.geography;

import leiapp.data.ExceptionHandler;
import leiapp.data.GenericService;

import javax.persistence.EntityManager;
import javax.persistence.EntityTransaction;
import javax.persistence.NoResultException;
import javax.persistence.TypedQuery;
import java.util.List;

/**
 * A language geometry service for data access.
 */
public class LangGeoService extends GenericService<LangGeo> {
    /**
     * Creates a language geography service.
     */
    public LangGeoService() {
        super(LangGeo.class);
    }

    /**
     * Finds a language geography entity by its area.
     *
     * @param area area
     * @return A list of language geography entities.
     */
    public List<LangGeo> findByArea(String area) throws RuntimeException {
        EntityManager entityManager = getEntityManager();
        EntityTransaction transaction = null;

        try {
            transaction = entityManager.getTransaction();
            transaction.begin();
            TypedQuery<LangGeo> query = getEntityManager()
                    .createQuery("FROM LangGeo WHERE area = :area ORDER BY area", LangGeo.class);
            List<LangGeo> resultList = query.setParameter("area", area).getResultList();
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
     * Finds a language geography entity by its area, subarea, subsubarea and point.
     *
     * @param area an area
     * @param subarea a subarea
     * @param subsubarea a subsubarea
     * @param point a point
     * @return A list of language geography entities.
     */
    public List<LangGeo> findByAreasAndPoint(String area, String subarea, String subsubarea, String point)
            throws RuntimeException {
        EntityManager entityManager = getEntityManager();
        EntityTransaction transaction = null;

        try {
            transaction = entityManager.getTransaction();
            transaction.begin();
            TypedQuery<LangGeo> query = getEntityManager()
                    .createQuery("FROM LangGeo WHERE area = :area "
                            + "AND ((subarea IS NULL AND :subarea IS NULL) or subarea = :subarea) "
                            + "AND ((subsubarea IS NULL AND :subsubarea IS NULL) or subsubarea = :subsubarea) "
                            + "AND ((point IS NULL AND :point IS NULL) or point = :point) "
                            + "ORDER BY area, subarea, point", LangGeo.class);
            List<LangGeo> resultList = query.setParameter("area", area).setParameter("subarea", subarea)
                    .setParameter("subsubarea", subsubarea).setParameter("point", point).getResultList();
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
     * Finds a language geography entity by its text representation.
     *
     * @param langGeoString a string
     * @return A language geography entity or null.
     */
    public LangGeo findByLangGeoString(String langGeoString) throws RuntimeException {
        EntityManager entityManager = getEntityManager();
        EntityTransaction transaction = null;

        try {
            transaction = entityManager.getTransaction();
            transaction.begin();
            String queryString = "FROM LangGeo WHERE lang_geo_string = :langGeoString";
            TypedQuery<LangGeo> query = getEntityManager().createQuery(queryString, LangGeo.class);
            List<LangGeo> resultList = query.setParameter("langGeoString", langGeoString).getResultList();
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
     * Finds a language geography entity by its text representation start.
     *
     * @param langGeoString a string
     * @param maxResults maximum number of results
     * @return A list of language geography entities.
     */
    public List<LangGeo> findByLangGeoStringStart(String langGeoString, int maxResults) throws RuntimeException {
        EntityManager entityManager = getEntityManager();
        EntityTransaction transaction = null;

        try {
            transaction = entityManager.getTransaction();
            transaction.begin();
            String queryString = "FROM LangGeo WHERE lang_geo_string LIKE :langGeoString";
            TypedQuery<LangGeo> query = getEntityManager().createQuery(queryString, LangGeo.class);
            List<LangGeo> resultList = query.setParameter("langGeoString", langGeoString + "%")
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
     * Finds a language geography entity by its point.
     *
     * @param point point
     * @return A list of language geography entities.
     */
    public List<LangGeo> findByPoint(String point) throws RuntimeException {
        EntityManager entityManager = getEntityManager();
        EntityTransaction transaction = null;

        try {
            transaction = entityManager.getTransaction();
            transaction.begin();
            TypedQuery<LangGeo> query = getEntityManager()
                    .createQuery("FROM LangGeo WHERE point = :point ORDER BY point", LangGeo.class);
            List<LangGeo> resultList = query.setParameter("point", point).getResultList();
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
            LangGeo result = entityManager.createQuery(queryString, LangGeo.class)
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
