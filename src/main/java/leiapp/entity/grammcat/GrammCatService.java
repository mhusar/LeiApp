package leiapp.entity.grammcat;

import leiapp.data.GenericService;

import javax.persistence.EntityManager;

/**
 * A grammatical category service for data access.
 */
public class GrammCatService extends GenericService<GrammCat> {
    /**
     * Creates a grammatical category service.
     */
    public GrammCatService() {
        super(GrammCat.class);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public Boolean isRemoved(EntityManager entityManager, GrammCat grammCat) {
        return grammCat.getId() != null && entityManager.find(GrammCat.class, grammCat.getId()) == null;
    }

    /**
     * {@inheritDoc}
     */
    public Boolean isTransient(GrammCat grammCat) {
        return grammCat.getId() == null;
    }
}
