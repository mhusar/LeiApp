package leiapp.entity.big;

import leiapp.data.GenericService;

import javax.persistence.EntityManager;

/**
 * A Big data service for data access.
 */
public class BigDataService extends GenericService<BigData> {
    /**
     * Creates a BiG data service.
     */
    public BigDataService() {
        super(BigData.class);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public Boolean isRemoved(EntityManager entityManager, BigData entity) {
        return entity.getId() != null && entityManager.find(BigData.class, entity.getId()) == null;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public Boolean isTransient(BigData entity) {
        return entity.getId() == null;
    }
}
