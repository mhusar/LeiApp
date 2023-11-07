package leiapp.entity.inventory;

import leiapp.data.GenericService;

import javax.persistence.EntityManager;

/**
 * An inventory service for data access.
 */
public class IiifInventoryService extends GenericService<IiifInventory> {
    /**
     * Creates an inventory service.
     */
    public IiifInventoryService() {
        super(IiifInventory.class);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public Boolean isRemoved(EntityManager entityManager, IiifInventory inventory) {
        return inventory.getId() != null && entityManager.find(IiifInventory.class, inventory.getId()) == null;
    }

    /**
     * {@inheritDoc}
     */
    public Boolean isTransient(IiifInventory inventory) {
        return inventory.getId() == null;
    }
}
