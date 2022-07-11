package leiapp.entity.article;

import leiapp.data.ExceptionHandler;
import leiapp.data.GenericService;
import leiapp.entity.moleculeplaceholder.MoleculePlaceholder;
import leiapp.entity.moleculeplaceholder.node.MoleculePlaceholderNode;

import javax.persistence.EntityManager;
import javax.persistence.EntityTransaction;
import javax.persistence.TypedQuery;
import java.util.List;

/**
 * A article placeholder service for data access.
 */
public class ArticlePlaceholderService extends GenericService<ArticlePlaceholder> {
    /**
     * Creates an article placeholder service.
     */
    public ArticlePlaceholderService() {
        super(ArticlePlaceholder.class);
    }

    /**
     * Finds an article by identifier.
     *
     * @param identifier identifier
     * @return An list of ArticlePlaceholder objects.
     */
    public List<ArticlePlaceholder> findByIdentifier(String identifier) throws RuntimeException {
        EntityManager entityManager = getEntityManager();
        EntityTransaction transaction = null;

        try {
            transaction = entityManager.getTransaction();
            transaction.begin();
            TypedQuery<ArticlePlaceholder> query = getEntityManager()
                    .createQuery("FROM ArticlePlaceholder WHERE identifier = :identifier ORDER BY identifier",
                            ArticlePlaceholder.class);
            List<ArticlePlaceholder> resultList = query.setParameter("identifier", identifier).getResultList();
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
    public Boolean isRemoved(EntityManager entityManager, ArticlePlaceholder article) {
        return article.getId() != null && entityManager.find(ArticlePlaceholder.class, article.getId()) == null;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public Boolean isTransient(ArticlePlaceholder article) {
        return article.getId() == null;
    }

    /**
     * Makes an article managed and persistent. Root/default nodes and a default molecule are also created.
     *
     * @param article an article
     */
    @Override
    public void persist(ArticlePlaceholder article) throws RuntimeException {
        EntityManager entityManager = getEntityManager();
        EntityTransaction transaction = null;
        MoleculePlaceholder defaultMolecule = new MoleculePlaceholder();
        MoleculePlaceholderNode defaultNode = new MoleculePlaceholderNode();
        MoleculePlaceholderNode rootNode = new MoleculePlaceholderNode();

        defaultNode.setArticle(article);
        defaultNode.setType(MoleculePlaceholderNode.Type.DEFAULT);

        rootNode.setArticle(article);
        rootNode.setType(MoleculePlaceholderNode.Type.ROOT);

        defaultMolecule.setArticle(article);
        defaultMolecule.setCode("");
        defaultMolecule.setDating("");
        defaultMolecule.setDefinition("");
        defaultMolecule.setGrammCat("");
        defaultMolecule.setIdentifier("");
        defaultMolecule.setNode(defaultNode);
        defaultMolecule.setType(MoleculePlaceholder.Type.DEFAULT);

        try {
            transaction = entityManager.getTransaction();
            transaction.begin();
            entityManager.persist(article);
            entityManager.persist(defaultNode);
            rootNode.getChildren().add(defaultNode);
            entityManager.persist(rootNode);
            entityManager.persist(defaultMolecule);

            transaction.commit();
        } catch (RuntimeException e) {
            ExceptionHandler.logException(e, article);

            if (transaction != null && transaction.isActive()) {
                transaction.rollback();
            }

            ExceptionHandler.handleException(e, article);
            throw e;
        } finally {
            entityManager.close();
        }
    }
}
