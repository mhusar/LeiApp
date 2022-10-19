package leiapp.entity.dating;

import leiapp.data.GenericService;

import javax.persistence.EntityManager;

/**
 * A dating service for data access.
 */
public class DatingService extends GenericService<Dating> {
    /**
     * Creates a dating service.
     */
    public DatingService() {
        super(Dating.class);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public Boolean isRemoved(EntityManager entityManager, Dating entity) {
        return entity.getId() != null && entityManager.find(Dating.class, entity.getId()) == null;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public Boolean isTransient(Dating entity) {
        return entity.getId() == null;
    }
}
