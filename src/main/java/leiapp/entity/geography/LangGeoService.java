package leiapp.entity.geography;

import leiapp.data.ExceptionHandler;
import leiapp.data.GenericService;

import javax.persistence.EntityManager;
import javax.persistence.EntityTransaction;
import javax.persistence.TypedQuery;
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
     * Finds a language geography entity by its area.
     *
     * @param area  an area
     * @param point a point
     * @return A list of language geography entities.
     */
    public List<LangGeo> findByAreaAndPoint(String area, String point) throws RuntimeException {
        EntityManager entityManager = getEntityManager();
        EntityTransaction transaction = null;

        try {
            transaction = entityManager.getTransaction();
            transaction.begin();
            TypedQuery<LangGeo> query = getEntityManager()
                    .createQuery("FROM LangGeo WHERE area = :area AND point = :point ORDER BY area, point",
                            LangGeo.class);
            List<LangGeo> resultList = query.setParameter("area", area).setParameter("point", point)
                    .getResultList();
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
     * Finds a language geography entity by its area, subarea and point.
     *
     * @param area an area
     * @param subarea a subarea
     * @param point a point
     * @return A list of language geography entities.
     */
    public List<LangGeo> findByAreaSubareaAndPoint(String area, String subarea, String point) throws RuntimeException {
        EntityManager entityManager = getEntityManager();
        EntityTransaction transaction = null;

        try {
            transaction = entityManager.getTransaction();
            transaction.begin();
            TypedQuery<LangGeo> query = getEntityManager()
                    .createQuery("FROM LangGeo WHERE area = :area "
                            + "AND ((subarea IS NULL AND :subarea IS NULL) or subarea = :subarea) "
                            + "AND ((point IS NULL AND :point IS NULL) or point = :point) "
                            + "ORDER BY area, subarea, point", LangGeo.class);
            List<LangGeo> resultList = query.setParameter("area", area).setParameter("subarea", subarea)
                    .setParameter("point", point).getResultList();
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
     * Finds a language geography entity by its area and point start.
     *
     * @param value a value
     * @param maxResults maximum number of results
     * @return A list of language geography entities.
     */
    public List<LangGeo> findByAreaAndPointStart(String value, int maxResults) throws RuntimeException {
        EntityManager entityManager = getEntityManager();
        EntityTransaction transaction = null;

        try {
            transaction = entityManager.getTransaction();
            transaction.begin();
            String queryString = "FROM LangGeo WHERE area LIKE :value OR CONCAT(area, ' (', point, ')') "
                    + "LIKE :value ORDER BY area, point";
            TypedQuery<LangGeo> query = getEntityManager().createQuery(queryString, LangGeo.class);
            List<LangGeo> resultList = query.setParameter("value", value + "%").setMaxResults(maxResults)
                    .getResultList();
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
     * Finds a language geography entity by its code.
     *
     * @param code a code
     * @return A list of language geography entities.
     */
    public List<LangGeo> findByCode(String code) throws RuntimeException {
        EntityManager entityManager = getEntityManager();
        EntityTransaction transaction = null;

        try {
            transaction = entityManager.getTransaction();
            transaction.begin();
            TypedQuery<LangGeo> query = getEntityManager()
                    .createQuery("FROM LangGeo WHERE code = :code", LangGeo.class);
            List<LangGeo> resultList = query.setParameter("code", code).getResultList();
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
