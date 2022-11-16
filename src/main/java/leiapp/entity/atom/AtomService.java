package leiapp.entity.atom;

import leiapp.data.ExceptionHandler;
import leiapp.data.GenericService;
import leiapp.entity.article.Article;
import leiapp.entity.bibliography.Bibliography;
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
    public Boolean isTransient(Atom molecule) {
        return molecule.getId() == null;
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

            String bibliographyQueryString = "SELECT b FROM Bibliography b LEFT JOIN FETCH b.langGeos WHERE b.id = :id";
            TypedQuery<Bibliography> bibliographyQuery = getEntityManager()
                    .createQuery(bibliographyQueryString, Bibliography.class);
            Bibliography bibliography = bibliographyQuery.setParameter("id", atom.getBibliography().getId())
                    .getSingleResult();

            atom.setMolecule(defaultMolecule);
            atom.setBibliography(bibliography);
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
