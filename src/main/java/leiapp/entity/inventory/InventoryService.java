package leiapp.entity.inventory;

import leiapp.data.ExceptionHandler;
import leiapp.data.GenericService;

import javax.persistence.EntityManager;
import javax.persistence.EntityTransaction;
import javax.persistence.TypedQuery;
import java.util.List;

/**
 * An inventory service for data access.
 */
public class InventoryService extends GenericService<Inventory> {
    /**
     * Creates an inventory service.
     */
    public InventoryService() {
        super(Inventory.class);
    }

    /**
     * Finds an inventory by a name string.
     *
     * @param nameString a name string
     * @return An object.
     */
    public Inventory findByName(String nameString) throws RuntimeException {
        EntityManager entityManager = getEntityManager();
        EntityTransaction transaction = null;

        try {
            transaction = entityManager.getTransaction();
            transaction.begin();
            String queryString = "FROM Inventory WHERE name = :name";
            TypedQuery<Inventory> query = getEntityManager().createQuery(queryString, Inventory.class);
            Inventory result = query.setParameter("name", nameString).getSingleResult();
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
     * Finds an inventory by a string its name starts with.
     *
     * @param nameStart  a name string
     * @param maxResults maximum number of results
     * @return A list of inventory objects.
     */
    public List<Inventory> findByNameStart(String nameStart, int maxResults) throws RuntimeException {
        EntityManager entityManager = getEntityManager();
        EntityTransaction transaction = null;

        try {
            transaction = entityManager.getTransaction();
            transaction.begin();
            String queryString = "FROM Inventory WHERE name LIKE :name ORDER BY name";
            TypedQuery<Inventory> query = getEntityManager().createQuery(queryString, Inventory.class);
            List<Inventory> resultList = query.setParameter("name", nameStart + "%").setMaxResults(maxResults)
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
    public Boolean isRemoved(EntityManager entityManager, Inventory inventory) {
        return inventory.getId() != null && entityManager.find(Inventory.class, inventory.getId()) == null;
    }

    /**
     * {@inheritDoc}
     */
    public Boolean isTransient(Inventory inventory) {
        return inventory.getId() == null;
    }
}
