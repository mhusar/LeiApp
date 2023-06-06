package leiapp.entity.bibliography;

import leiapp.data.ExceptionHandler;
import leiapp.data.GenericService;

import javax.persistence.EntityManager;
import javax.persistence.EntityTransaction;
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
     * Finds supplement objects by type, siglum and description.
     *
     * @param type a bibliography type
     * @param siglum a siglum
     * @param description a description
     * @return A list of supplements.
     */
    public List<Supplement> findByTypeSiglumAndDescription(BibliographyType.Type type, String siglum,
                                                           String description) {
        EntityManager entityManager = getEntityManager();
        EntityTransaction transaction = null;

        try {
            transaction = entityManager.getTransaction();
            transaction.begin();
            String queryString = "FROM Supplement WHERE type = :type AND siglum = :siglum "
                + "AND description = :description";
            TypedQuery<Supplement> query = getEntityManager().createQuery(queryString, Supplement.class);
            List<Supplement> resultList = query.setParameter("type", type).setParameter("siglum", siglum)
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
