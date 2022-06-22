package leiapp.entity.molecule;

import leiapp.data.GenericService;

import javax.persistence.EntityManager;

/**
 * A molecule placeholder service for data access.
 */
public class MoleculePlaceholderService extends GenericService<MoleculePlaceholder> {
    /**
     * Creates a molecule placeholder service.
     */
    public MoleculePlaceholderService() {
        super(MoleculePlaceholder.class);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public Boolean isRemoved(EntityManager entityManager, MoleculePlaceholder molecule) {
        return molecule.getId() != null && entityManager.find(MoleculePlaceholder.class, molecule.getId()) == null;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public Boolean isTransient(MoleculePlaceholder molecule) {
        return molecule.getId() == null;
    }
}
