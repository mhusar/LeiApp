package leiapp.entity.molecule.node;

import leiapp.data.GenericService;

import javax.persistence.EntityManager;

/**
 * A molecule placeholder node service for data access.
 */
public class MoleculePlaceholderNodeService extends GenericService<MoleculePlaceholderNode> {
    /**
     * Creates a molecule placeholder node service.
     */
    public MoleculePlaceholderNodeService() {
        super(MoleculePlaceholderNode.class);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public Boolean isRemoved(EntityManager entityManager, MoleculePlaceholderNode node) {
        return node.getId() != null && entityManager.find(MoleculePlaceholderNode.class, node.getId()) == null;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public Boolean isTransient(MoleculePlaceholderNode node) {
        return node.getId() == null;
    }
}
