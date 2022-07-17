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
    public Boolean isRemoved(EntityManager entityManager, Dating dating) {
        return dating.getId() != null && entityManager.find(Dating.class, dating.getId()) == null;
    }

    /**
     * {@inheritDoc}
     */
    public Boolean isTransient(Dating dating) {
        return dating.getId() == null;
    }
}
