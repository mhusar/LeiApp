package leiapp.entity.molecule;

import leiapp.data.ExceptionHandler;
import leiapp.data.GenericService;
import leiapp.entity.article.Article;
import leiapp.entity.molecule.node.MoleculeNode;

import javax.persistence.EntityManager;
import javax.persistence.EntityTransaction;
import javax.persistence.TypedQuery;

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
            String queryString = "FROM MoleculeNode WHERE article = :article AND type = :type";
            TypedQuery<MoleculeNode> query = getEntityManager().createQuery(queryString, MoleculeNode.class);
            MoleculeNode defaultNode = query.setParameter("article", article)
                    .setParameter("type", MoleculeNode.Type.DEFAULT).getSingleResult();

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
}
