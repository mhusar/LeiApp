package leiapp.entity.article;

import leiapp.data.ExceptionHandler;
import leiapp.data.GenericService;
import leiapp.entity.author.Author;
import leiapp.entity.molecule.Molecule;
import leiapp.entity.molecule.node.MoleculeNode;
import leiapp.entity.sense.Sense;

import javax.persistence.EntityManager;
import javax.persistence.EntityTransaction;
import javax.persistence.TypedQuery;
import java.util.List;

/**
 * A article service for data access.
 */
public class ArticleService extends GenericService<Article> {
    /**
     * Creates an article service.
     */
    public ArticleService() {
        super(Article.class);
    }

    /**
     * Adds an author to an article.
     *
     * @param article an article
     * @param author  an author
     * @return The merged article.
     */
    public Article addAuthor(Article article, Author author) throws RuntimeException {
        EntityManager entityManager = getEntityManager();
        EntityTransaction transaction = null;

        try {
            transaction = entityManager.getTransaction();
            transaction.begin();

            String queryString = "SELECT a FROM Article a LEFT JOIN FETCH a.authors au WHERE a.id = :id";
            TypedQuery<Article> query = getEntityManager().createQuery(queryString, Article.class);
            Article fetchedArticle = query.setParameter("id", article.getId()).getSingleResult();
            List<Author> articleAuthors = fetchedArticle.getAuthors();

            if (articleAuthors.contains(author)) { // if author is already added return just the fetched article
                transaction.commit();
                return fetchedArticle;
            } else {
                articleAuthors.add(author);
                fetchedArticle.setAuthors(articleAuthors);
                Article mergedArticle = entityManager.merge(fetchedArticle);

                transaction.commit();
                return mergedArticle;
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
     * Finds an article by article string.
     *
     * @param articleString article string
     * @return A list of Article objects.
     */
    public List<Article> findByArticleString(String articleString) throws RuntimeException {
        EntityManager entityManager = getEntityManager();
        EntityTransaction transaction = null;

        try {
            transaction = entityManager.getTransaction();
            transaction.begin();

            TypedQuery<Article> query = getEntityManager()
                    .createQuery("FROM Article WHERE articleString = :articleString ORDER BY articleString",
                            Article.class);
            List<Article> resultList = query.setParameter("articleString", articleString).getResultList();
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
     * Returns the default molecule of an article.
     *
     * @param article an article
     * @return A molecule.
     */
    public Molecule getDefaultMolecule(Article article) throws RuntimeException {
        EntityManager entityManager = getEntityManager();
        EntityTransaction transaction = null;

        try {
            transaction = entityManager.getTransaction();
            transaction.begin();

            String queryString = "FROM Molecule WHERE article = :article AND type = :type";
            TypedQuery<Molecule> query = getEntityManager().createQuery(queryString, Molecule.class);
            Molecule molecule = query.setParameter("article", article).setParameter("type", Molecule.Type.DEFAULT)
                    .getSingleResult();
            transaction.commit();

            return molecule;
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
     * Returns the default sense of an article.
     *
     * @param article an article
     * @return A sense.
     */
    public Sense getDefaultSense(Article article) throws RuntimeException {
        EntityManager entityManager = getEntityManager();
        EntityTransaction transaction = null;

        try {
            transaction = entityManager.getTransaction();
            transaction.begin();

            String queryString = "FROM Sense WHERE article = :article AND type = :type";
            TypedQuery<Sense> query = getEntityManager().createQuery(queryString, Sense.class);
            Sense sense = query.setParameter("article", article).setParameter("type", Sense.Type.DEFAULT)
                    .getSingleResult();
            transaction.commit();

            return sense;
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
    public Boolean isRemoved(EntityManager entityManager, Article article) {
        return article.getId() != null && entityManager.find(Article.class, article.getId()) == null;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public Boolean isTransient(Article article) {
        return article.getId() == null;
    }

    /**
     * Makes an article managed and persistent. Root/default nodes and a default molecule are also created.
     *
     * @param article an article
     */
    @Override
    public void persist(Article article) throws RuntimeException {
        EntityManager entityManager = getEntityManager();
        EntityTransaction transaction = null;

        try {
            transaction = entityManager.getTransaction();
            transaction.begin();

            persistArticle(article, entityManager);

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

    /**
     * Persists and initializes an article without a transaction.
     *
     * @param article an article
     * @param entityManager an entity manager
     */
    public void persistArticle(Article article, EntityManager entityManager) {
        Molecule defaultMolecule = new Molecule();
        MoleculeNode defaultNode = new MoleculeNode();
        MoleculeNode rootNode = new MoleculeNode();
        Sense defaultSense = new Sense();

        defaultNode.setArticle(article);
        defaultNode.setType(MoleculeNode.Type.DEFAULT);

        rootNode.setArticle(article);
        rootNode.setType(MoleculeNode.Type.ROOT);

        defaultMolecule.setArticle(article);
        defaultMolecule.setNode(defaultNode);
        defaultMolecule.setType(Molecule.Type.DEFAULT);

        defaultSense.setShortDefinition("");
        defaultSense.setDefinition("");
        defaultSense.setArticle(article);
        defaultSense.setType(Sense.Type.DEFAULT);

        entityManager.persist(article);
        entityManager.persist(rootNode);
        defaultNode.setParent(rootNode);
        entityManager.persist(defaultNode);
        entityManager.persist(defaultMolecule);
        entityManager.persist(defaultSense);
    }

    /**
     * Removes authors from an article.
     *
     * @param article an article
     * @param authors a list of authors to remove
     * @return The merged article.
     */
    public Article removeAuthors(Article article, List<Author> authors) throws RuntimeException {
        EntityManager entityManager = getEntityManager();
        EntityTransaction transaction = null;

        try {
            transaction = entityManager.getTransaction();
            transaction.begin();

            String queryString = "SELECT a FROM Article a LEFT JOIN FETCH a.authors au WHERE a.id = :id";
            TypedQuery<Article> query = getEntityManager().createQuery(queryString, Article.class);
            Article fetchedArticle = query.setParameter("id", article.getId()).getSingleResult();
            List<Author> articleAuthors = fetchedArticle.getAuthors();

            articleAuthors.removeAll(authors);
            fetchedArticle.setAuthors(articleAuthors);
            Article mergedArticle = entityManager.merge(fetchedArticle);
            transaction.commit();

            return mergedArticle;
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
