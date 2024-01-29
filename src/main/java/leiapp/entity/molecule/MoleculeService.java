package leiapp.entity.molecule;

import leiapp.data.ExceptionHandler;
import leiapp.data.GenericService;
import leiapp.entity.article.Article;
import leiapp.entity.atom.Atom;
import leiapp.entity.molecule.node.MoleculeNode;
import leiapp.entity.molecule.node.MoleculeNodeService;

import javax.persistence.EntityManager;
import javax.persistence.EntityTransaction;
import javax.persistence.TypedQuery;
import java.util.List;

/**
 * A molecule service for data access.
 */
public class MoleculeService extends GenericService<Molecule> {
    /**
     * Creates a molecule service.
     */
    public MoleculeService() {
        super(Molecule.class);
    }

    /**
     * Computes the base atom of a molecule.
     *
     * @param molecule a molecule
     * @return A base atom or null.
     */
    private static Atom computeBaseAtom(EntityManager entityManager, Molecule molecule) throws RuntimeException {
        String queryString = "FROM Atom WHERE molecule = :molecule ORDER BY form, langGeo.code, "
                + "dating.orderString";
        TypedQuery<Atom> query = entityManager.createQuery(queryString, Atom.class);
        List<Atom> atoms = query.setParameter("molecule", molecule).getResultList();

        if (atoms.size() > 0) {
            return atoms.get(0);
        } else {
            return null;
        }
    }

    /**
     * Finds a molecule of an article by a definition string.
     *
     * @param article          an article
     * @param definitionString a definition string
     * @return A sense object or null.
     */
    public Molecule findMoleculeByShortDefinition(Article article, String definitionString) {
        EntityManager entityManager = getEntityManager();
        EntityTransaction transaction = null;

        try {
            transaction = entityManager.getTransaction();
            transaction.begin();

            String queryString = "FROM Molecule WHERE type = 'NORMAL' AND shortDefinition = :shortDefinition "
                    + "AND article = :article ORDER BY shortDefinition";
            TypedQuery<Molecule> query = getEntityManager().createQuery(queryString, Molecule.class);
            List<Molecule> molecules = query.setParameter("shortDefinition", definitionString)
                    .setParameter("article", article).getResultList();

            transaction.commit();

            if (molecules.isEmpty()) {
                return null;
            } else if (molecules.size() == 1) {
                return molecules.get(0);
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
     * Finds a molecule of an article by a definition sub-string.
     *
     * @param article         an article
     * @param definitionStart a definition sub-string
     * @return A list of definition strings
     */
    public List<Molecule> findMoleculesByShortDefinitionStart(Article article, String definitionStart) {
        EntityManager entityManager = getEntityManager();
        EntityTransaction transaction = null;

        try {
            transaction = entityManager.getTransaction();
            transaction.begin();

            String queryString = "FROM Molecule WHERE type = 'NORMAL' AND shortDefinition LIKE :shortDefinition "
                    + "AND article = :article ORDER BY shortDefinition";
            TypedQuery<Molecule> query = getEntityManager().createQuery(queryString, Molecule.class);
            List<Molecule> molecules = query.setParameter("shortDefinition", definitionStart + "%")
                    .setParameter("article", article).getResultList();

            transaction.commit();
            return molecules;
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
     * Returns the default molecule of an article.
     *
     * @param entityManager an entity manager instance
     * @param article       an article
     * @return A molecule.
     */
    public static Molecule getDefaultMoleculeOfArticle(EntityManager entityManager, Article article) {
        String moleculeQueryString = "FROM Molecule WHERE article = :article AND type = :type";
        TypedQuery<Molecule> moleculeQuery = entityManager.createQuery(moleculeQueryString, Molecule.class);

        return moleculeQuery.setParameter("article", article).setParameter("type", Molecule.Type.DEFAULT)
                .getSingleResult();
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public Boolean isRemoved(EntityManager entityManager, Molecule molecule) {
        return molecule.getId() != null && entityManager.find(Molecule.class, molecule.getId()) == null;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public Boolean isTransient(Molecule molecule) {
        return molecule.getId() == null;
    }

    /**
     * {@inheritDoc}
     */
    public void persist(Molecule molecule) throws RuntimeException {
        EntityManager entityManager = getEntityManager();
        EntityTransaction transaction = null;

        try {
            transaction = entityManager.getTransaction();
            transaction.begin();

            Article article = molecule.getArticle();
            MoleculeNode defaultNode = MoleculeNodeService.getDefaultMoleculeNodeOfArticle(entityManager, article);

            molecule.setNode(defaultNode);
            entityManager.persist(molecule);
            transaction.commit();
        } catch (RuntimeException e) {
            ExceptionHandler.logException(e, molecule);

            if (transaction != null && transaction.isActive()) {
                transaction.rollback();
            }

            ExceptionHandler.handleException(e, molecule);
            throw e;
        } finally {
            entityManager.close();
        }
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void remove(Molecule molecule) throws RuntimeException {
        EntityManager entityManager = getEntityManager();
        EntityTransaction transaction = null;

        if (isTransient(molecule)) {
            throw new IllegalArgumentException("Removing a transient entity is not allowed.");
        }

        try {
            transaction = entityManager.getTransaction();
            transaction.begin();

            if (isRemoved(entityManager, molecule)) {
                throw new IllegalArgumentException("Removing an already removed entity is not allowed.");
            }

            Article article = molecule.getArticle();

            // fetch atoms
            String queryString = "SELECT m FROM Molecule m LEFT JOIN FETCH m.atoms WHERE m.id = :id";
            Molecule joinedMolecule = entityManager.createQuery(queryString, Molecule.class)
                    .setParameter("id", molecule.getId()).getSingleResult();

            // find default molecule
            queryString = "FROM Molecule WHERE article = :article AND type = :type";
            TypedQuery<Molecule> query = getEntityManager().createQuery(queryString, Molecule.class);
            Molecule defaultMolecule = query.setParameter("article", molecule.getArticle())
                    .setParameter("type", Molecule.Type.DEFAULT).getSingleResult();

            for (Atom atom : joinedMolecule.getAtoms()) {
                atom.setMolecule(defaultMolecule);
                entityManager.merge(atom);
            }

            entityManager.remove(entityManager.contains(molecule) ? molecule : entityManager.merge(molecule));
            transaction.commit();
        } catch (RuntimeException e) {
            ExceptionHandler.logException(e, molecule);

            if (transaction != null && transaction.isActive()) {
                transaction.rollback();
            }

            ExceptionHandler.handleException(e, molecule);
            throw e;
        } finally {
            entityManager.close();
        }
    }

    /**
     * Sets the base atom of a molecule.
     *
     * @param molecule a molecule
     */
    public static void setBaseAtom(EntityManager entityManager, Molecule molecule) {
        // don’t allow a molecule to be moved to the default molecule
        if (molecule.getType().equals(Molecule.Type.NORMAL)) {
            Atom newBaseAtom = computeBaseAtom(entityManager, molecule);

            if (newBaseAtom != null) { // if there is still a molecule
                // if old and new base atom are unequal
                if (!newBaseAtom.equals(molecule.getBaseAtom())) {
                    molecule.setBaseAtom(newBaseAtom);
                    entityManager.merge(molecule);
                }
            } else { // if there is no molecule
                molecule.setBaseAtom(null);
                entityManager.merge(molecule);
            }
        }
    }
}
