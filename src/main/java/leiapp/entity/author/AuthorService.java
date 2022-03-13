package leiapp.entity.author;

import leiapp.data.GenericService;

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
     * Checks if an object is transient.
     */
    public Boolean isTransient(Author author) {
        return author.getId() == null;
    }
}
