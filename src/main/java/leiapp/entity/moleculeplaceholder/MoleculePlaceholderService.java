package leiapp.entity.moleculeplaceholder;

import leiapp.data.ExceptionHandler;
import leiapp.data.GenericService;
import leiapp.entity.article.ArticlePlaceholder;
import leiapp.entity.moleculeplaceholder.node.MoleculePlaceholderNode;

import javax.persistence.EntityManager;
import javax.persistence.EntityTransaction;
import javax.persistence.TypedQuery;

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

    /**
     * {@inheritDoc}
     */
    public void persist(MoleculePlaceholder molecule) throws RuntimeException {
        EntityManager entityManager = getEntityManager();
        EntityTransaction transaction = null;

        try {
            transaction = entityManager.getTransaction();
            transaction.begin();

            ArticlePlaceholder article = molecule.getArticle();
            String queryString = "FROM MoleculePlaceholderNode WHERE article = :article AND type = :type";
            TypedQuery<MoleculePlaceholderNode> query = getEntityManager().createQuery(queryString,
                    MoleculePlaceholderNode.class);
            MoleculePlaceholderNode defaultNode = query.setParameter("article", article)
                    .setParameter("type", MoleculePlaceholderNode.Type.DEFAULT).getSingleResult();

            molecule.setNode(defaultNode);
            entityManager.persist(molecule);
            transaction.commit();
        } catch (RuntimeException e) {
            ExceptionHandler.logException(e, molecule);

            if (transaction != null && transaction.isActive()) {
                transaction.rollback();
            }

            ExceptionHandler.handleException(e, molecule);
            throw e;
        } finally {
            entityManager.close();
        }
    }
}
