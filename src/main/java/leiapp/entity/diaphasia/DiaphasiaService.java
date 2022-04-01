package leiapp.entity.diaphasia;

import leiapp.data.GenericService;

import javax.persistence.EntityManager;

/**
 * A diaphasia service for data access.
 */
public class DiaphasiaService extends GenericService<Diaphasia> {
    /**
     * Creates a diaphasia service.
     */
    public DiaphasiaService() {
        super(Diaphasia.class);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public Boolean isRemoved(EntityManager entityManager, Diaphasia diaphasia) {
        return diaphasia.getId() != null && entityManager.find(Diaphasia.class, diaphasia.getId()) == null;
    }

    /**
     * {@inheritDoc}
     */
    public Boolean isTransient(Diaphasia diaphasia) {
        return diaphasia.getId() == null;
    }
}
