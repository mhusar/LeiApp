package leiapp.entity.atom;

import leiapp.data.ExceptionHandler;
import leiapp.data.GenericService;
import leiapp.entity.article.Article;
import leiapp.entity.molecule.Molecule;

import javax.persistence.EntityManager;
import javax.persistence.EntityTransaction;
import javax.persistence.TypedQuery;
import java.util.List;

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

            atom.setMolecule(defaultMolecule);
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

    /**
     * Returns the definitions of atoms in an article.
     *
     * @param article         an article
     * @param definitionStart a definition sub-string
     * @return A list of definition strings
     */
    List<String> getAtomDefinitionsOfArticle(Article article, String definitionStart) {
        EntityManager entityManager = getEntityManager();
        EntityTransaction transaction = null;

        try {
            transaction = entityManager.getTransaction();
            transaction.begin();

            String queryString = "SELECT definition FROM Atom WHERE definition LIKE :definition AND article = :article "
                    + "ORDER BY definition";
            TypedQuery<String> moleculeQuery = getEntityManager().createQuery(queryString, String.class);
            List<String> definitions = moleculeQuery.setParameter("definition", definitionStart + "%")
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
