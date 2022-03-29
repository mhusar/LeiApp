package leiapp.entity.dating;

import leiapp.data.ExceptionHandler;
import leiapp.data.GenericService;

import javax.persistence.EntityManager;
import javax.persistence.EntityTransaction;
import javax.persistence.TypedQuery;
import javax.persistence.criteria.CriteriaBuilder;
import javax.persistence.criteria.CriteriaQuery;
import javax.persistence.criteria.Order;
import javax.persistence.criteria.Root;
import java.util.ArrayList;
import java.util.List;

/**
 * A dating service for data access.
 */
public class DatingService extends GenericService<Dating> {
    /**
     * Creates a dating service.
     */
    public DatingService() {
        super(Dating.class);
    }

    /**
     * Delivers a list with all dating instances.
     *
     * @return A list of dating instances.
     */
    public List<Dating> getAllOrdered() throws RuntimeException {
        EntityManager entityManager = getEntityManager();
        CriteriaBuilder criteriaBuilder = entityManager.getCriteriaBuilder();
        CriteriaQuery<Dating> criteriaQuery = criteriaBuilder.createQuery(Dating.class);
        Root<Dating> root = criteriaQuery.from(Dating.class);
        EntityTransaction transaction = null;

        List<Order> orderList = new ArrayList<>();
        orderList.add(criteriaBuilder.asc(root.get("startBaseOrder")));
        orderList.add(criteriaBuilder.asc(root.get("startModifierOrder")));
        orderList.add(criteriaBuilder.asc(root.get("startDate")));
        orderList.add(criteriaBuilder.asc(root.get("endBaseOrder")));
        orderList.add(criteriaBuilder.asc(root.get("endModifierOrder")));
        orderList.add(criteriaBuilder.asc(root.get("endDate")));

        try {
            transaction = entityManager.getTransaction();
            transaction.begin();
            TypedQuery<Dating> typedQuery = entityManager.createQuery(criteriaQuery.select(root).orderBy(orderList));
            List<Dating> resultList = typedQuery.getResultList();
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
    public Boolean isRemoved(EntityManager entityManager, Dating dating) {
        return dating.getId() != null && entityManager.find(Dating.class, dating.getId()) == null;
    }

    /**
     * {@inheritDoc}
     */
    public Boolean isTransient(Dating dating) {
        return dating.getId() == null;
    }
}
