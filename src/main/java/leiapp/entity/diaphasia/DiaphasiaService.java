package leiapp.entity.diaphasia;

import leiapp.data.ExceptionHandler;
import leiapp.data.GenericService;

import javax.persistence.EntityManager;
import javax.persistence.EntityTransaction;
import javax.persistence.TypedQuery;
import java.util.List;

/**
 * A diaphasia service for data access.
 */
public class DiaphasiaService extends GenericService<Diaphasia> {
    /**
     * Creates a diaphasia service.
     */
    public DiaphasiaService() {
        super(Diaphasia.class);
    }

    /**
     * Finds a diaphasia by a name string.
     *
     * @param nameString a name string
     * @return A list of Diaphasia objects.
     */
    public List<Diaphasia> findByName(String nameString) throws RuntimeException {
        EntityManager entityManager = getEntityManager();
        EntityTransaction transaction = null;

        try {
            transaction = entityManager.getTransaction();
            transaction.begin();
            String queryString = "FROM Diaphasia WHERE name = :name ORDER BY name";
            TypedQuery<Diaphasia> query = getEntityManager().createQuery(queryString, Diaphasia.class);
            List<Diaphasia> resultList = query.setParameter("name", nameString).getResultList();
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
     * Finds a diaphasia by a string its name starts with.
     *
     * @param nameStart a name string
     * @param maxResults maximum number of results
     * @return A list of Diaphasia objects.
     */
    public List<Diaphasia> findByNameStart(String nameStart, int maxResults) throws RuntimeException {
        EntityManager entityManager = getEntityManager();
        EntityTransaction transaction = null;

        try {
            transaction = entityManager.getTransaction();
            transaction.begin();
            String queryString = "FROM Diaphasia WHERE name LIKE :name ORDER BY name";
            TypedQuery<Diaphasia> query = getEntityManager().createQuery(queryString, Diaphasia.class);
            List<Diaphasia> resultList = query.setParameter("name", nameStart + "%").setMaxResults(maxResults)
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
     * {@inheritDoc}
     */
    @Override
    public Boolean isRemoved(EntityManager entityManager, Diaphasia diaphasia) {
        return diaphasia.getId() != null && entityManager.find(Diaphasia.class, diaphasia.getId()) == null;
    }

    /**
     * {@inheritDoc}
     */
    public Boolean isTransient(Diaphasia diaphasia) {
        return diaphasia.getId() == null;
    }
}
