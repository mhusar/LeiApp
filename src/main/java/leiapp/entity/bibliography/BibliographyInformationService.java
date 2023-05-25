package leiapp.entity.bibliography;

import leiapp.data.GenericService;

import javax.persistence.EntityManager;

/**
 * A bibliography information service for data access.
 */
public class BibliographyInformationService extends GenericService<BibliographyInformation> {
    /**
     * Creates a bibliography information service.
     */
    public BibliographyInformationService() {
        super(BibliographyInformation.class);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public Boolean isRemoved(EntityManager entityManager, BibliographyInformation entity) {
        return entity.getId() != null && entityManager.find(BibliographyInformation.class, entity.getId()) == null;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public Boolean isTransient(BibliographyInformation entity) {
        return entity.getId() == null;
    }
}
