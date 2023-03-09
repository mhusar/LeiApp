package leiapp.entity.bibliography;

import leiapp.data.GenericService;

import javax.persistence.EntityManager;

/**
 * A bibliography supplement service for data access.
 */
public class SupplementService extends GenericService<Supplement> {
    /**
     * Creates a bibliography supplement service.
     */
    public SupplementService() {
        super(Supplement.class);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public Boolean isRemoved(EntityManager entityManager, Supplement entity) {
        return entity.getId() != null && entityManager.find(Supplement.class, entity.getId()) == null;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public Boolean isTransient(Supplement entity) {
        return entity.getId() == null;
    }
}
