package leiapp.entity.bibliography;

import leiapp.data.GenericService;

import javax.persistence.EntityManager;

/**
 * A bibliography service for data access.
 */
public class BibliographyService extends GenericService<Bibliography> {
    /**
     * Creates a bibliography service.
     */
    public BibliographyService() {
        super(Bibliography.class);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public Boolean isRemoved(EntityManager entityManager, Bibliography entity) {
        return entity.getId() != null && entityManager.find(Bibliography.class, entity.getId()) == null;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public Boolean isTransient(Bibliography entity) {
        return entity.getId() == null;
    }
}
