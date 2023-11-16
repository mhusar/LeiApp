package leiapp.entity.inventory;

import leiapp.data.ExceptionHandler;
import leiapp.data.GenericService;
import leiapp.entity.article.Article;
import leiapp.entity.article.ArticleService;
import leiapp.entity.card.Card;

import javax.persistence.EntityManager;
import javax.persistence.EntityTransaction;
import javax.persistence.TypedQuery;
import java.util.*;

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

    /**
     * Synchronized inventories which are not yet synced.
     */
    public void synchronizeInventories() {
        EntityManager entityManager = getEntityManager();
        EntityTransaction transaction = null;

        try {
            transaction = entityManager.getTransaction();
            transaction.begin();

            String inventoryQueryString = "FROM IiifInventory WHERE synced IS FALSE ORDER BY sector, langGeo," +
                    "reconstructed, name";
            TypedQuery<IiifInventory> inventoryQuery = getEntityManager().createQuery(inventoryQueryString,
                    IiifInventory.class);
            List<IiifInventory> inventories = inventoryQuery.getResultList();
            Map<String, List<IiifInventory>> groupedInventories = new HashMap<>();

            for (IiifInventory inventory : inventories) {
                String sectorString = inventory.getSector().getAbbreviation();
                String langGeoString = (inventory.getLangGeo() != null) ?
                        " " + inventory.getLangGeo().getLangGeoString() : "";
                String reconstructedString = (inventory.getReconstructed()) ? "*" : "";
                String articleString = String.format("%s%s %s%s", sectorString, langGeoString, reconstructedString,
                        inventory.getName());

                if (groupedInventories.containsKey(articleString)) {
                    groupedInventories.get(articleString).add(inventory);
                } else {
                    groupedInventories.put(articleString, new ArrayList<>(List.of(inventory)));
                }
            }

            for (String articleString : groupedInventories.keySet()) {
                String articleQueryString = "FROM Article WHERE articleString = :articleString";
                TypedQuery<Article> articleQuery = getEntityManager().createQuery(articleQueryString, Article.class);
                List<Article> articles = articleQuery.setParameter("articleString", articleString).getResultList();
                Article article;

                if (articles.isEmpty()) {
                    article = new Article();

                    article.setArticleString(articleString);
                    new ArticleService().persistArticle(article, entityManager);
                } else {
                    article = articles.get(0);
                }

                for (Inventory inventory : groupedInventories.get(articleString)) {
                    for (Card card : inventory.getCards()) {
                        card.setArticle(article);
                        entityManager.merge(card);
                    }

                    inventory.setSynced(true);
                    entityManager.merge(inventory);
                }

                entityManager.flush();
                entityManager.clear();
            }

            transaction.commit();
        } catch (RuntimeException e) {
            ExceptionHandler.logException(e);

            if (transaction != null && transaction.isActive()) {
                transaction.rollback();
            }

            ExceptionHandler.handleException(e);
            throw e;
        } finally {
            entityManager.close();
        }
    }
}
