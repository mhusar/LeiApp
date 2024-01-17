package leiapp.entity.atom;

import leiapp.data.ExceptionHandler;
import leiapp.data.GenericService;
import leiapp.entity.article.Article;

import javax.persistence.EntityManager;
import javax.persistence.EntityTransaction;
import javax.persistence.TypedQuery;
import java.util.List;

/**
 * An atom definition service for data access.
 */
public class AtomDefinitionService extends GenericService<AtomDefinition> {
    /**
     * Creates an atom definition service.
     */
    public AtomDefinitionService() {
        super(AtomDefinition.class);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public Boolean isRemoved(EntityManager entityManager, AtomDefinition definition) {
        return definition.getId() != null && entityManager.find(Atom.class, definition.getId()) == null;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public Boolean isTransient(AtomDefinition definition) {
        return definition.getId() == null;
    }

    /**
     * Finds an atom definition by a string.
     *
     * @param article          an article
     * @param definitionString a definition string
     * @return An atom definition object or null.
     */
    AtomDefinition findByAtomDefinitionString(Article article, String definitionString) {
        EntityManager entityManager = getEntityManager();
        EntityTransaction transaction = null;

        try {
            transaction = entityManager.getTransaction();
            transaction.begin();

            String queryString = "FROM AtomDefinition WHERE definition = :definition AND article = :article "
                    + "ORDER BY definition";
            TypedQuery<AtomDefinition> query = getEntityManager().createQuery(queryString, AtomDefinition.class);
            List<AtomDefinition> definitions = query.setParameter("definition", definitionString)
                    .setParameter("article", article).getResultList();

            transaction.commit();

            if (definitions.isEmpty()) {
                return null;
            } else if (definitions.size() == 1) {
                return definitions.get(0);
            } else {
                throw new IllegalStateException();
            }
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

    /**
     * Returns the definitions of atoms in an article.
     *
     * @param article         an article
     * @param definitionStart a definition sub-string
     * @return A list of definition strings
     */
    List<AtomDefinition> getAtomDefinitionsOfArticle(Article article, String definitionStart) {
        EntityManager entityManager = getEntityManager();
        EntityTransaction transaction = null;

        try {
            transaction = entityManager.getTransaction();
            transaction.begin();

            String queryString = "FROM AtomDefinition WHERE definition LIKE :definition AND article = :article "
                    + "ORDER BY definition";
            TypedQuery<AtomDefinition> query = getEntityManager().createQuery(queryString, AtomDefinition.class);
            List<AtomDefinition> definitions = query.setParameter("definition", definitionStart + "%")
                    .setParameter("article", article).getResultList();

            transaction.commit();
            return definitions;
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
