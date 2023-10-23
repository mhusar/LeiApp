package leiapp.entity.article;

import leiapp.data.ExceptionHandler;
import leiapp.data.GenericService;
import leiapp.entity.author.Author;
import leiapp.entity.etymon.Etymon;
import leiapp.entity.molecule.Molecule;
import leiapp.entity.molecule.node.MoleculeNode;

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
     * Adds an etymon to an article.
     *
     * @param article an article
     * @param etymon  an etymon
     * @return The merged article.
     */
    public Article addEtymon(Article article, Etymon etymon) throws RuntimeException {
        EntityManager entityManager = getEntityManager();
        EntityTransaction transaction = null;

        try {
            transaction = entityManager.getTransaction();
            transaction.begin();
            String queryString = "FROM Article a LEFT JOIN FETCH a.etymons e WHERE a = :article";
            Article fetchedArticle = entityManager.createQuery(queryString, Article.class)
                    .setParameter("article", article).getSingleResult();
            List<Etymon> articleEtymons = fetchedArticle.getEtymons();

            if (articleEtymons.contains(etymon)) { // if etymon is already added return just the fetched article
                transaction.commit();
                return fetchedArticle;
            } else {
                fetchedArticle.getEtymons().add(etymon);
                etymon.setArticle(article);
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
     * Finds an article by identifier.
     *
     * @param identifier identifier
     * @return A list of Article objects.
     */
    public List<Article> findByIdentifier(String identifier) throws RuntimeException {
        EntityManager entityManager = getEntityManager();
        EntityTransaction transaction = null;

        try {
            transaction = entityManager.getTransaction();
            transaction.begin();
            TypedQuery<Article> query = getEntityManager()
                    .createQuery("FROM Article WHERE identifier = :identifier ORDER BY identifier", Article.class);
            List<Article> resultList = query.setParameter("identifier", identifier).getResultList();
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
     * Returns the etymons of an article.
     *
     * @param article an article
     * @return Etymons of an article.
     */
    public List<Etymon> getEtymons(Article article) throws RuntimeException {
        EntityManager entityManager = getEntityManager();
        EntityTransaction transaction = null;

        try {
            transaction = entityManager.getTransaction();
            transaction.begin();
            String queryString = "FROM Article a LEFT JOIN FETCH a.etymons e WHERE a = :article";
            article = entityManager.createQuery(queryString, Article.class).setParameter("article", article)
                    .getSingleResult();
            transaction.commit();

            return article.getEtymons();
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
        Molecule defaultMolecule = new Molecule();
        MoleculeNode defaultNode = new MoleculeNode();
        MoleculeNode rootNode = new MoleculeNode();

        defaultNode.setArticle(article);
        defaultNode.setType(MoleculeNode.Type.DEFAULT);

        rootNode.setArticle(article);
        rootNode.setType(MoleculeNode.Type.ROOT);

        defaultMolecule.setArticle(article);
        defaultMolecule.setDefinition("");
        defaultMolecule.setNode(defaultNode);
        defaultMolecule.setType(Molecule.Type.DEFAULT);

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

    /**
     * Removes etymons from an article.
     *
     * @param article an article
     * @param etymons a list of etymons to remove
     * @return The merged article.
     */
    public Article removeEtymons(Article article, List<Etymon> etymons) throws RuntimeException {
        EntityManager entityManager = getEntityManager();
        EntityTransaction transaction = null;

        try {
            transaction = entityManager.getTransaction();
            transaction.begin();
            String queryString = "FROM Article a LEFT JOIN FETCH a.etymons e WHERE a = :article";
            TypedQuery<Article> query = getEntityManager().createQuery(queryString, Article.class);
            Article fetchedArticle = query.setParameter("article", article).getSingleResult();
            List<Etymon> articleEtymons = fetchedArticle.getEtymons();

            for (Etymon articleEtymon : articleEtymons) {
                fetchedArticle.getEtymons().remove(articleEtymon);
                articleEtymon.setArticle(null);
            }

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

    /**
     * Removes an etymon from an article.
     *
     * @param article an article
     * @param etymon  an etymon
     * @return The merged article.
     */
    public Article removeEtymon(Article article, Etymon etymon) throws RuntimeException {
        EntityManager entityManager = getEntityManager();
        EntityTransaction transaction = null;

        try {
            transaction = entityManager.getTransaction();
            transaction.begin();
            String queryString = "FROM Article a LEFT JOIN FETCH a.etymons e WHERE a = :article";
            article = entityManager.createQuery(queryString, Article.class).setParameter("article", article)
                    .getSingleResult();
            etymon.setArticle(null);
            article.getEtymons().remove(etymon);
            entityManager.merge(etymon);
            Article mergedArticle = entityManager.merge(article);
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
