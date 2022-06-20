package leiapp.entity.molecule;

import leiapp.data.ExceptionHandler;
import leiapp.data.GenericService;
import leiapp.entity.article.ArticlePlaceholder;

import javax.persistence.EntityManager;
import javax.persistence.EntityTransaction;
import javax.persistence.TypedQuery;
import java.util.List;

/**
 * A molecule placeholder service for data access.
 */
public class MoleculePlaceholderService extends GenericService<MoleculePlaceholder> {
    /**
     * Creates a molecule placeholder service.
     */
    public MoleculePlaceholderService() {
        super(MoleculePlaceholder.class);
    }

    /**
     * Finds a molecule by identifier.
     *
     * @param article    article
     * @param identifier identifier
     * @return A list of MoleculePlaceholder objects.
     */
    public List<MoleculePlaceholder> findByArticleAndIdentifier(ArticlePlaceholder article,
                                                          String identifier) throws RuntimeException {
        EntityManager entityManager = getEntityManager();
        EntityTransaction transaction = null;

        try {
            transaction = entityManager.getTransaction();
            transaction.begin();
            String queryString = "FROM MoleculePlaceholder WHERE article = :article AND identifier = :identifier "
                    + "ORDER BY identifier";
            TypedQuery<MoleculePlaceholder> query = getEntityManager().createQuery(queryString,
                    MoleculePlaceholder.class);
            List<MoleculePlaceholder> resultList = query.setParameter("article", article)
                    .setParameter("identifier", identifier).getResultList();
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
    public Boolean isRemoved(EntityManager entityManager, MoleculePlaceholder molecule) {
        return molecule.getId() != null && entityManager.find(MoleculePlaceholder.class, molecule.getId()) == null;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public Boolean isTransient(MoleculePlaceholder molecule) {
        return molecule.getId() == null;
    }
}
