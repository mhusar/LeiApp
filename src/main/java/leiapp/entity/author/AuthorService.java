package leiapp.entity.author;

import leiapp.data.ExceptionHandler;
import leiapp.data.GenericService;

import javax.persistence.EntityManager;
import javax.persistence.EntityTransaction;
import java.util.List;
import java.util.function.Predicate;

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
     * A validator for author objects.
     */
    private static class AuthorValidator implements Predicate<Author> {
        /**
         * Checks if an author is valid.
         *
         * @param author an author
         * @return True or false.
         */
        @Override
        public boolean test(Author author) {
            return author.getFirstName() != null || author.getLastName() != null;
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
            List<Author> resultList = entityManager.createQuery(queryString, Author.class)
                    .setParameter("id", id).getResultList();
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
    public Boolean isRemoved(EntityManager entityManager, Author author) {
        return author.getId() != null && entityManager.find(Author.class, author.getId()) == null;
    }

    /**
     * {@inheritDoc}
     */
    public Boolean isTransient(Author author) {
        return author.getId() == null;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void batchPersist(List<Author> authors) throws RuntimeException {
        super.batchPersist(authors, new AuthorValidator());
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public Author merge(Author author) throws RuntimeException {
        return super.merge(author, new AuthorValidator());
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void persist(Author author) throws RuntimeException {
        super.persist(author, new AuthorValidator());
    }
}
