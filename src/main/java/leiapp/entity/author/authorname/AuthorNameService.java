package leiapp.entity.author.authorname;

import leiapp.data.GenericService;

import javax.persistence.EntityManager;

/**
 * An author name service for data access.
 */
public class AuthorNameService extends GenericService<AuthorName> {
    /**
     * Creates an author name service.
     */
    public AuthorNameService() {
        super(AuthorName.class);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public Boolean isRemoved(EntityManager entityManager, AuthorName authorName) {
        return authorName.getId() != null && entityManager.find(AuthorName.class, authorName.getId()) == null;
    }

    /**
     * {@inheritDoc}
     */
    public Boolean isTransient(AuthorName authorName) {
        return authorName.getId() == null;
    }
}
