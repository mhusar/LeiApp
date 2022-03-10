package leiapp.entity.author;

import leiapp.data.GenericDao;

public class AuthorDao extends GenericDao<Author> {
    /**
     * {@inheritDoc}
     */
    public Boolean isTransient(Author author) {
        return author.getId() == null;
    }
}
