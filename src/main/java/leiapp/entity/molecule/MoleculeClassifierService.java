package leiapp.entity.molecule;

import leiapp.data.ExceptionHandler;
import leiapp.data.GenericService;

import javax.persistence.EntityManager;
import javax.persistence.EntityTransaction;
import javax.persistence.TypedQuery;
import java.util.List;

/**
 * An molecule classifier service for data access.
 */
public class MoleculeClassifierService extends GenericService<MoleculeClassifier> {
    /**
     * Creates a molecule classifier service.
     */
    public MoleculeClassifierService() {
        super(MoleculeClassifier.class);
    }

    /**
     * Finds a molecule classifier by description.
     *
     * @param description description
     * @return A MoleculeClassifier object or null.
     */
    public MoleculeClassifier findByDescription(String description) throws RuntimeException {
        EntityManager entityManager = getEntityManager();
        EntityTransaction transaction = null;

        try {
            transaction = entityManager.getTransaction();
            transaction.begin();
            TypedQuery<MoleculeClassifier> query = getEntityManager()
                    .createQuery("FROM MoleculeClassifier WHERE description = :description ORDER BY description",
                            MoleculeClassifier.class);
            List<MoleculeClassifier> resultList = query.setParameter("description", description).getResultList();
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
     * Finds a molecule classifier by identifier.
     *
     * @param identifier identifier
     * @return A MoleculeClassifier object or null.
     */
    public MoleculeClassifier findByIdentifier(Integer identifier) throws RuntimeException {
        EntityManager entityManager = getEntityManager();
        EntityTransaction transaction = null;

        try {
            transaction = entityManager.getTransaction();
            transaction.begin();
            TypedQuery<MoleculeClassifier> query = getEntityManager()
                    .createQuery("FROM MoleculeClassifier WHERE identifier = :identifier ORDER BY identifier",
                            MoleculeClassifier.class);
            List<MoleculeClassifier> resultList = query.setParameter("identifier", identifier).getResultList();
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
    public Boolean isRemoved(EntityManager entityManager, MoleculeClassifier moleculeClassifier) {
        return moleculeClassifier.getId() != null && entityManager.find(MoleculeClassifier.class, moleculeClassifier.getId()) == null;
    }

    /**
     * {@inheritDoc}
     */
    public Boolean isTransient(MoleculeClassifier moleculeClassifier) {
        return moleculeClassifier.getId() == null;
    }
}
