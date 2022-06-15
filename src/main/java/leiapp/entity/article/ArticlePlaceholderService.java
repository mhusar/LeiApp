package leiapp.entity.article;

import leiapp.data.GenericService;

import javax.persistence.EntityManager;

/**
 * A article placeholder service for data access.
 */
public class ArticlePlaceholderService extends GenericService<ArticlePlaceholder> {
    /**
     * Creates an article placeholder service.
     */
    public ArticlePlaceholderService() {
        super(ArticlePlaceholder.class);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public Boolean isRemoved(EntityManager entityManager, ArticlePlaceholder article) {
        return article.getId() != null && entityManager.find(ArticlePlaceholder.class, article.getId()) == null;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public Boolean isTransient(ArticlePlaceholder article) {
        return article.getId() == null;
    }
}
