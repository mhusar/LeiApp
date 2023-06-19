package leiapp.entity.author;

import leiapp.data.ExceptionHandler;
import leiapp.data.GenericService;
import leiapp.entity.article.Article;

import javax.persistence.EntityManager;
import javax.persistence.EntityTransaction;
import javax.persistence.NoResultException;
import javax.persistence.TypedQuery;
import java.util.List;

/**
 * An author service for data access.
 */
public class AuthorService extends GenericService<Author> {
    /**
     * Creates an author service.
     */
    public AuthorService() {
        super(Author.class);
    }

    /**
     * Finds an author by its label string.
     *
     * @param label a label string
     * @return An author object or null.
     */
    public Author findByLabel(String label) throws RuntimeException {
        EntityManager entityManager = getEntityManager();
        EntityTransaction transaction = null;

        try {
            transaction = entityManager.getTransaction();
            transaction.begin();
            String queryString = "FROM Author WHERE label = :label";
            TypedQuery<Author> query = getEntityManager().createQuery(queryString, Author.class);
            List<Author> resultList = query.setParameter("label", label).getResultList();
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
     * Finds a LEI author by a string its label starts with.
     *
     * @param labelStart a label string
     * @param maxResults maximum number of results
     * @return A list of author objects.
     */
    public List<Author> findLeiAuthorsByLabelStart(String labelStart, int maxResults) throws RuntimeException {
        EntityManager entityManager = getEntityManager();
        EntityTransaction transaction = null;

        try {
            transaction = entityManager.getTransaction();
            transaction.begin();
            String queryString = "FROM Author WHERE isLeiAuthor IS TRUE AND label LIKE :label ORDER BY label";
            TypedQuery<Author> query = getEntityManager().createQuery(queryString, Author.class);
            List<Author> resultList = query.setParameter("label", labelStart + "%")
                    .setMaxResults(maxResults).getResultList();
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
     * Finds authors of an article.
     *
     * @param article an article object
     * @return A list of authors.
     */
    public List<Author> getAuthorsOfArticle(Article article) {
        EntityManager entityManager = getEntityManager();
        EntityTransaction transaction = null;

        try {
            transaction = entityManager.getTransaction();
            transaction.begin();
            String queryString = "SELECT ar FROM Article ar LEFT JOIN FETCH ar.authors au WHERE ar.id = :id "
                    + "ORDER BY au.label";
            TypedQuery<Article> query = getEntityManager().createQuery(queryString, Article.class);
            Article result = query.setParameter("id", article.getId()).getSingleResult();
            transaction.commit();

            return result.getAuthors();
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
     * Finds authors of an article.
     *
     * @param articleId ID of an article
     * @param authors authors of article
     */
    public void setAuthorsOfArticle(Integer articleId, List<Author> authors) {
        EntityManager entityManager = getEntityManager();
        EntityTransaction transaction = null;

        try {
            transaction = entityManager.getTransaction();
            transaction.begin();

            String queryString = "SELECT ar FROM Article ar LEFT JOIN FETCH ar.authors au WHERE ar.id = :id";
            TypedQuery<Article> query = getEntityManager().createQuery(queryString, Article.class);
            Article article = query.setParameter("id", articleId).getSingleResult();

            article.getAuthors().clear();
            Article mergedArticle = entityManager.merge(article);
            entityManager.flush();
            mergedArticle.getAuthors().addAll(authors);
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

    /**
     * Finds an author by its primary key and initializes its collections.
     *
     * @param id author ID
     * @return An author object or null.
     */
    public Author initialize(Integer id) throws RuntimeException {
        EntityManager entityManager = getEntityManager();
        EntityTransaction transaction = null;

        try {
            transaction = entityManager.getTransaction();
            transaction.begin();

            String queryString = "SELECT a FROM Author a LEFT JOIN FETCH a.authorNames WHERE a.id = :id";
            Author result = entityManager.createQuery(queryString, Author.class)
                    .setParameter("id", id).getSingleResult();
            transaction.commit();

            return result;
        } catch (NoResultException e) {
            if (transaction != null && transaction.isActive()) {
                transaction.rollback();
            }

            return null;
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
    public Boolean isRemoved(EntityManager entityManager, Author author) {
        return author.getId() != null && entityManager.find(Author.class, author.getId()) == null;
    }

    /**
     * {@inheritDoc}
     */
    public Boolean isTransient(Author author) {
        return author.getId() == null;
    }
}
