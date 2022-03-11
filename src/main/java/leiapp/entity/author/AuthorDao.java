package leiapp.entity.author;

import leiapp.data.GenericDao;

/**
 * An author data access object.
 */
public class AuthorDao extends GenericDao<Author> {
    /**
     * Checks if an object is transient.
     */
    public Boolean isTransient(Author author) {
        return author.getId() == null;
    }
}
