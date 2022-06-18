package leiapp.entity.geography.wikidata;

import leiapp.data.GenericService;

import javax.persistence.EntityManager;

/**
 * A Wikidata entity service for data access.
 */
public class WikidataEntityService extends GenericService<WikidataEntity> {
    /**
     * Creates a Wikidata entity service.
     */
    public WikidataEntityService() {
        super(WikidataEntity.class);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public Boolean isRemoved(EntityManager entityManager, WikidataEntity wikidataEntity) {
        return wikidataEntity.getId() != null && entityManager.find(WikidataEntity.class, wikidataEntity.getId()) == null;
    }

    /**
     * {@inheritDoc}
     */
    public Boolean isTransient(WikidataEntity wikidataEntity) {
        return wikidataEntity.getId() == null;
    }
}
