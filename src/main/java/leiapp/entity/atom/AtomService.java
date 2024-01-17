package leiapp.entity.atom;

import leiapp.data.ExceptionHandler;
import leiapp.data.GenericService;
import leiapp.entity.article.Article;
import leiapp.entity.molecule.Molecule;

import javax.persistence.EntityManager;
import javax.persistence.EntityTransaction;
import javax.persistence.TypedQuery;

/**
 * An atom service for data access.
 */
public class AtomService extends GenericService<Atom> {
    /**
     * Creates an atom service.
     */
    public AtomService() {
        super(Atom.class);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public Boolean isRemoved(EntityManager entityManager, Atom atom) {
        return atom.getId() != null && entityManager.find(Atom.class, atom.getId()) == null;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public Boolean isTransient(Atom atom) {
        return atom.getId() == null;
    }

    /**
     * {@inheritDoc}
     */
    public Atom merge(Atom atom) throws RuntimeException {
        EntityManager entityManager = getEntityManager();
        EntityTransaction transaction = null;

        if (isTransient(atom)) {
            throw new IllegalArgumentException("Merging a transient entity is not allowed.");
        }

        try {
            transaction = entityManager.getTransaction();
            transaction.begin();

            if (isRemoved(entityManager, atom)) {
                throw new IllegalArgumentException("Merging a removed entity is not allowed.");
            }

            AtomDefinition definition = atom.getDefinition();

            // persist atom definition
            if (definition != null && definition.getId() == null) {
                entityManager.persist(definition);
            }

            Atom mergedAtom = entityManager.merge(atom);
            transaction.commit();
            return mergedAtom;
        } catch (RuntimeException e) {
            ExceptionHandler.logException(e, atom);

            if (transaction != null && transaction.isActive()) {
                transaction.rollback();
            }

            ExceptionHandler.handleException(e, atom);
            throw e;
        } finally {
            entityManager.close();
        }
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void persist(Atom atom) throws RuntimeException {
        EntityManager entityManager = getEntityManager();
        EntityTransaction transaction = null;

        try {
            transaction = entityManager.getTransaction();
            transaction.begin();

            Article article = atom.getArticle();
            String moleculeQueryString = "FROM Molecule WHERE article = :article AND type = :type";
            TypedQuery<Molecule> moleculeQuery = getEntityManager().createQuery(moleculeQueryString, Molecule.class);
            Molecule defaultMolecule = moleculeQuery.setParameter("article", article)
                    .setParameter("type", Molecule.Type.DEFAULT).getSingleResult();
            AtomDefinition definition = atom.getDefinition();

            atom.setMolecule(defaultMolecule);

            // persist atom definition
            if (definition != null && definition.getId() == null) {
                entityManager.persist(definition);
            }

            entityManager.persist(atom);
            transaction.commit();
        } catch (RuntimeException e) {
            ExceptionHandler.logException(e, atom);

            if (transaction != null && transaction.isActive()) {
                transaction.rollback();
            }

            ExceptionHandler.handleException(e, atom);
            throw e;
        } finally {
            entityManager.close();
        }
    }
}
