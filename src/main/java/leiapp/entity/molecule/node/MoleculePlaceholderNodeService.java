package leiapp.entity.molecule.node;

import leiapp.data.ExceptionHandler;
import leiapp.data.GenericService;
import leiapp.entity.article.ArticlePlaceholder;

import javax.persistence.EntityManager;
import javax.persistence.EntityTransaction;
import javax.persistence.TypedQuery;
import java.util.List;

/**
 * A molecule placeholder node service for data access.
 */
public class MoleculePlaceholderNodeService extends GenericService<MoleculePlaceholderNode> {
    /**
     * Creates a molecule placeholder node service.
     */
    public MoleculePlaceholderNodeService() {
        super(MoleculePlaceholderNode.class);
    }

    /**
     * Returns the rood nodes of the parent article.
     *
     * @param article parent article
     * @return A list of root nodes.
     */
    List<MoleculePlaceholderNode> getRoots(ArticlePlaceholder article) throws RuntimeException {
        EntityManager entityManager = getEntityManager();
        EntityTransaction transaction = null;
        String queryString = "FROM MoleculePlaceholderNode WHERE article = :article AND parent IS NULL ORDER BY index";

        try {
            transaction = entityManager.getTransaction();
            transaction.begin();
            TypedQuery<MoleculePlaceholderNode> query = getEntityManager().createQuery(queryString,
                    MoleculePlaceholderNode.class);
            List<MoleculePlaceholderNode> resultList = query.setParameter("article", article).getResultList();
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
     * Returns the child nodes of the parent node.
     *
     * @param parent parent node
     * @return A list of child nodes.
     */
    List<MoleculePlaceholderNode> getChildren(MoleculePlaceholderNode parent) throws RuntimeException {
        EntityManager entityManager = getEntityManager();
        EntityTransaction transaction = null;
        String queryString = "FROM MoleculePlaceholderNode WHERE parent = :parent ORDER BY index";

        try {
            transaction = entityManager.getTransaction();
            transaction.begin();
            TypedQuery<MoleculePlaceholderNode> query = getEntityManager().createQuery(queryString,
                    MoleculePlaceholderNode.class);
            List<MoleculePlaceholderNode> resultList = query.setParameter("parent", parent).getResultList();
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
    public Boolean isRemoved(EntityManager entityManager, MoleculePlaceholderNode node) {
        return node.getId() != null && entityManager.find(MoleculePlaceholderNode.class, node.getId()) == null;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public Boolean isTransient(MoleculePlaceholderNode node) {
        return node.getId() == null;
    }
}
