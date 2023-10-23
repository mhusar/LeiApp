package leiapp.entity.etymon;

import leiapp.data.ExceptionHandler;
import leiapp.data.GenericService;
import leiapp.entity.article.Article;

import javax.persistence.EntityManager;
import javax.persistence.EntityTransaction;
import javax.persistence.TypedQuery;
import java.util.List;

/**
 * An etymon service for data access.
 */
public class EtymonService extends GenericService<Etymon> {
    /**
     * Creates an etymon service.
     */
    public EtymonService() {
        super(Etymon.class);
    }

    /**
     * Finds an etymon by a name string.
     *
     * @param nameString a name string
     * @return An object.
     */
    public Etymon findByName(String nameString) throws RuntimeException {
        EntityManager entityManager = getEntityManager();
        EntityTransaction transaction = null;

        try {
            transaction = entityManager.getTransaction();
            transaction.begin();
            String queryString = "FROM Etymon WHERE name = :name";
            TypedQuery<Etymon> query = getEntityManager().createQuery(queryString, Etymon.class);
            Etymon result = query.setParameter("name", nameString).getSingleResult();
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
     * Finds an etymon by a string its name starts with.
     *
     * @param nameStart  a name string
     * @param maxResults maximum number of results
     * @return A list of etymon objects.
     */
    public List<Etymon> findByNameStart(String nameStart, int maxResults) throws RuntimeException {
        EntityManager entityManager = getEntityManager();
        EntityTransaction transaction = null;

        try {
            transaction = entityManager.getTransaction();
            transaction.begin();
            String queryString = "FROM Etymon WHERE name LIKE :name ORDER BY name";
            TypedQuery<Etymon> query = getEntityManager().createQuery(queryString, Etymon.class);
            List<Etymon> resultList = query.setParameter("name", nameStart + "%").setMaxResults(maxResults)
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
     * Finds etymons of an article.
     *
     * @param article an article object
     * @return A list of etymons.
     */
    public List<Etymon> getEtymonsOfArticle(Article article) {
        EntityManager entityManager = getEntityManager();
        EntityTransaction transaction = null;

        try {
            transaction = entityManager.getTransaction();
            transaction.begin();
            String queryString = "SELECT a FROM Article a LEFT JOIN FETCH a.etymons e WHERE a.id = :id "
                    + "ORDER BY e.name";
            TypedQuery<Article> query = getEntityManager().createQuery(queryString, Article.class);
            Article result = query.setParameter("id", article.getId()).getSingleResult();
            transaction.commit();

            return result.getEtymons();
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
    public Boolean isRemoved(EntityManager entityManager, Etymon etymon) {
        return etymon.getId() != null && entityManager.find(Etymon.class, etymon.getId()) == null;
    }

    /**
     * {@inheritDoc}
     */
    public Boolean isTransient(Etymon etymon) {
        return etymon.getId() == null;
    }

    /**
     * Finds etymons of an article.
     *
     * @param articleId ID of an article
     * @param etymons etymons of article
     */
    public void setEtymonsOfArticle(Integer articleId, List<Etymon> etymons) {
        EntityManager entityManager = getEntityManager();
        EntityTransaction transaction = null;

        try {
            transaction = entityManager.getTransaction();
            transaction.begin();

            String queryString = "SELECT a FROM Article a LEFT JOIN FETCH a.etymons e WHERE a.id = :id";
            TypedQuery<Article> query = getEntityManager().createQuery(queryString, Article.class);
            Article article = query.setParameter("id", articleId).getSingleResult();

            article.getEtymons().clear();
            Article mergedArticle = entityManager.merge(article);
            entityManager.flush();
            mergedArticle.getEtymons().addAll(etymons);
            entityManager.merge(mergedArticle);

            transaction.commit();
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
