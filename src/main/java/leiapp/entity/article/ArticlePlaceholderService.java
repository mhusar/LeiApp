package leiapp.entity.article;

import leiapp.data.ExceptionHandler;
import leiapp.data.GenericService;
import leiapp.entity.molecule.MoleculePlaceholder;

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
     * @return An ArticlePlaceholder object or null.
     */
    public ArticlePlaceholder findByIdentifier(String identifier) throws RuntimeException {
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
     * Makes an article managed and persistent. A default molecule is created, too.
     *
     * @param article an article
     */
    @Override
    public void persist(ArticlePlaceholder article) throws RuntimeException {
        EntityManager entityManager = getEntityManager();
        EntityTransaction transaction = null;
        MoleculePlaceholder molecule = new MoleculePlaceholder();

        molecule.setIndex(-1);
        molecule.setIsDefault(Boolean.TRUE);
        molecule.setIdentifier("");
        molecule.setArticle(article);

        try {
            transaction = entityManager.getTransaction();
            transaction.begin();
            entityManager.persist(article);
            entityManager.persist(molecule);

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
