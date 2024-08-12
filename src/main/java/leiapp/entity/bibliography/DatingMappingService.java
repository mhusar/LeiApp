package leiapp.entity.bibliography;

import leiapp.data.ExceptionHandler;
import leiapp.data.GenericService;

import javax.persistence.EntityManager;
import javax.persistence.EntityTransaction;
import javax.persistence.TypedQuery;

/**
 * A dating mapping service for data access.
 */
public class DatingMappingService extends GenericService<DatingMapping> {
    /**
     * Creates a dating mapping service.
     */
    public DatingMappingService() {
        super(DatingMapping.class);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public Boolean isRemoved(EntityManager entityManager, DatingMapping entity) {
        return entity.getId() != null && entityManager.find(DatingMapping.class, entity.getId()) == null;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public Boolean isTransient(DatingMapping entity) {
        return entity.getId() == null;
    }

    /**
     * Delivers dating mapping object with a list of language geography objects.
     *
     * @param datingMapping a dating mapping
     * @return A dating mapping object.
     */
    public DatingMapping refreshLangGeos(DatingMapping datingMapping) throws RuntimeException {
        EntityManager entityManager = getEntityManager();
        EntityTransaction transaction = null;

        try {
            transaction = entityManager.getTransaction();
            transaction.begin();
            String queryString = "FROM DatingMapping d LEFT JOIN FETCH d.langGeos WHERE d.id = :id";
            TypedQuery<DatingMapping> query = entityManager.createQuery(queryString, DatingMapping.class);
            DatingMapping result = query.setParameter("id", datingMapping.getId()).getSingleResult();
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
}
