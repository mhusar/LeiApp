package leiapp.entity.sense;

import leiapp.data.ExceptionHandler;
import leiapp.data.GenericService;
import leiapp.entity.article.Article;
import leiapp.entity.atom.Atom;

import javax.persistence.EntityManager;
import javax.persistence.EntityTransaction;
import javax.persistence.TypedQuery;
import java.util.List;

/**
 * A sense service for data access.
 */
public class SenseService extends GenericService<Sense> {
    /**
     * Creates a sense service.
     */
    public SenseService() {
        super(Sense.class);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public Boolean isRemoved(EntityManager entityManager, Sense sense) {
        return sense.getId() != null && entityManager.find(Sense.class, sense.getId()) == null;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public Boolean isTransient(Sense sense) {
        return sense.getId() == null;
    }

    /**
     * Finds a sense of an article by a definition string.
     *
     * @param article          an article
     * @param definitionString a definition string
     * @return A sense object or null.
     */
    public Sense findSenseByShortDefinition(Article article, String definitionString) {
        EntityManager entityManager = getEntityManager();
        EntityTransaction transaction = null;

        try {
            transaction = entityManager.getTransaction();
            transaction.begin();

            String queryString = "FROM Sense WHERE shortDefinition = :shortDefinition AND article = :article "
                    + "ORDER BY shortDefinition";
            TypedQuery<Sense> query = getEntityManager().createQuery(queryString, Sense.class);
            List<Sense> definitions = query.setParameter("shortDefinition", definitionString)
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
     * Finds a sense of an article by a definition sub-string.
     *
     * @param article         an article
     * @param definitionStart a definition sub-string
     * @return A list of definition strings
     */
    List<Sense> findSensesByShortDefinitionStart(Article article, String definitionStart) {
        EntityManager entityManager = getEntityManager();
        EntityTransaction transaction = null;

        try {
            transaction = entityManager.getTransaction();
            transaction.begin();

            String queryString = "FROM Sense WHERE shortDefinition LIKE :shortDefinition AND article = :article "
                    + "ORDER BY shortDefinition";
            TypedQuery<Sense> query = getEntityManager().createQuery(queryString, Sense.class);
            List<Sense> definitions = query.setParameter("shortDefinition", definitionStart + "%")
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

    /**
     * {@inheritDoc}
     */
    @Override
    public void remove(Sense sense) throws RuntimeException {
        EntityManager entityManager = getEntityManager();
        EntityTransaction transaction = null;

        if (isTransient(sense)) {
            throw new IllegalArgumentException("Removing a transient entity is not allowed.");
        }

        try {
            transaction = entityManager.getTransaction();
            transaction.begin();

            if (isRemoved(entityManager, sense)) {
                throw new IllegalArgumentException("Removing an already removed entity is not allowed.");
            }

            // fetch atoms
            String queryString = "SELECT m FROM Sense m LEFT JOIN FETCH m.atoms WHERE m.id = :id";
            Sense joinedSense = entityManager.createQuery(queryString, Sense.class)
                    .setParameter("id", sense.getId()).getSingleResult();

            // find default sense
            queryString = "FROM Sense WHERE article = :article AND type = :type";
            TypedQuery<Sense> query = getEntityManager().createQuery(queryString, Sense.class);
            Sense defaultSense = query.setParameter("article", sense.getArticle())
                    .setParameter("type", Sense.Type.DEFAULT).getSingleResult();

            for (Atom atom : joinedSense.getAtoms()) {
                atom.setSense(defaultSense);
                entityManager.merge(atom);
            }

            entityManager.remove(entityManager.contains(sense) ? sense : entityManager.merge(sense));
            transaction.commit();
        } catch (RuntimeException e) {
            ExceptionHandler.logException(e, sense);

            if (transaction != null && transaction.isActive()) {
                transaction.rollback();
            }

            ExceptionHandler.handleException(e, sense);
            throw e;
        } finally {
            entityManager.close();
        }
    }
}
