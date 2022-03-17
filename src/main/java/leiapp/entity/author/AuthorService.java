package leiapp.entity.author;

import leiapp.data.GenericService;

import javax.persistence.EntityManager;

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
