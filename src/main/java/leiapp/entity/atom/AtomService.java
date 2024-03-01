package leiapp.entity.atom;

import leiapp.data.ExceptionHandler;
import leiapp.data.GenericService;
import leiapp.entity.article.Article;
import leiapp.entity.molecule.Molecule;
import leiapp.entity.molecule.MoleculeService;
import leiapp.entity.molecule.node.MoleculeNode;
import leiapp.entity.molecule.node.MoleculeNodeService;
import leiapp.entity.sense.Sense;

import javax.persistence.EntityManager;
import javax.persistence.EntityTransaction;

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

            Article article = atom.getArticle();
            Molecule defaultMolecule = MoleculeService.getDefaultMoleculeOfArticle(entityManager, article);
            MoleculeNode defaultMoleculeNode = MoleculeNodeService
                    .getDefaultMoleculeNodeOfArticle(entityManager, article);
            Molecule molecule = atom.getMolecule();
            Sense sense = atom.getSense();

            // persist molecule or set default molecule
            if (molecule != null && molecule.getId() == null) {
                molecule.setNode(defaultMoleculeNode);
                entityManager.persist(molecule);
            } else {
                atom.setMolecule(defaultMolecule);
            }

            // persist sense
            if (sense != null && sense.getId() == null) {
                entityManager.persist(sense);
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
     * Merges an atom inside a transaction somewhere else.
     *
     * @param entityManager an entity manager
     * @param atom          an atom
     * @return A merged atom.
     */
    public static Atom merge(EntityManager entityManager, Atom atom) {
        return entityManager.merge(atom);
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
            Molecule defaultMolecule = MoleculeService.getDefaultMoleculeOfArticle(entityManager, article);
            MoleculeNode defaultMoleculeNode = MoleculeNodeService
                    .getDefaultMoleculeNodeOfArticle(entityManager, article);
            Molecule molecule = atom.getMolecule();

            // persist molecule or set default molecule
            if (molecule != null && molecule.getId() == null) {
                molecule.setNode(defaultMoleculeNode);
                entityManager.persist(molecule);
            } else {
                atom.setMolecule(defaultMolecule);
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
