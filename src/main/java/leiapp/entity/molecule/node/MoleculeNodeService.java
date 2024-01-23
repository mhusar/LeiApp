package leiapp.entity.molecule.node;

import leiapp.data.ExceptionHandler;
import leiapp.data.GenericService;
import leiapp.entity.article.Article;
import leiapp.entity.molecule.Molecule;

import javax.persistence.EntityManager;
import javax.persistence.EntityTransaction;
import javax.persistence.TypedQuery;
import java.util.ArrayList;
import java.util.List;

/**
 * A molecule node service for data access.
 */
public class MoleculeNodeService extends GenericService<MoleculeNode> {
    /**
     * Creates a molecule node service.
     */
    public MoleculeNodeService() {
        super(MoleculeNode.class);
    }

    /**
     * Adds a node to a parent node.
     *
     * @param node   a node
     * @param parent a parent node
     */
    public void addToParent(MoleculeNode node, MoleculeNode parent) {
        EntityManager entityManager = getEntityManager();
        EntityTransaction transaction = null;

        try {
            transaction = entityManager.getTransaction();
            transaction.begin();

            String queryString = "FROM MoleculeNode m LEFT JOIN FETCH m.children c WHERE m = :parent";
            parent = entityManager.createQuery(queryString, MoleculeNode.class).setParameter("parent", parent)
                    .getSingleResult();
            List<MoleculeNode> children = parent.getChildren();

            children.add(node);
            children.sort(new MoleculeNodeComparator());
            entityManager.merge(parent);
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

    /**
     * Returns the child nodes of the parent node.
     *
     * @param parent parent node
     * @return A list of child nodes.
     */
    public List<MoleculeNode> getChildren(MoleculeNode parent) throws RuntimeException {
        EntityManager entityManager = getEntityManager();
        EntityTransaction transaction = null;

        try {
            transaction = entityManager.getTransaction();
            transaction.begin();
            String queryString = "FROM MoleculeNode m LEFT JOIN FETCH m.children c WHERE m = :parent";
            parent = entityManager.createQuery(queryString, MoleculeNode.class).setParameter("parent", parent)
                    .getSingleResult();
            transaction.commit();

            return parent.getChildren();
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
     * Returns the default molecule node of an article.
     *
     * @param entityManager an entity manager instance
     * @param article       an article
     * @return A molecule node.
     */
    public static MoleculeNode getDefaultMoleculeNodeOfArticle(EntityManager entityManager, Article article) {
        String queryString = "FROM MoleculeNode WHERE article = :article AND type = :type";
        TypedQuery<MoleculeNode> query = entityManager.createQuery(queryString, MoleculeNode.class);

        return query.setParameter("article", article).setParameter("type", MoleculeNode.Type.DEFAULT)
                .getSingleResult();
    }

    /**
     * Returns the parent node of a node.
     *
     * @param node a node
     * @return The parent node or null.
     */
    public MoleculeNode getParent(MoleculeNode node) throws RuntimeException {
        EntityManager entityManager = getEntityManager();
        EntityTransaction transaction = null;

        try {
            transaction = entityManager.getTransaction();
            transaction.begin();

            String queryString = "SELECT m FROM MoleculeNode m INNER JOIN m.children c WHERE c.id = :id";
            List<MoleculeNode> parentNodes = entityManager.createQuery(queryString, MoleculeNode.class)
                    .setParameter("id", node.getId()).getResultList();

            transaction.commit();

            if (parentNodes.size() > 0) {
                return parentNodes.get(0);
            } else {
                return null;
            }
        } catch (RuntimeException e) {
            ExceptionHandler.logException(e, node);

            if (transaction != null && transaction.isActive()) {
                transaction.rollback();
            }

            ExceptionHandler.handleException(e, node);
            throw e;
        } finally {
            entityManager.close();
        }
    }

    /**
     * Returns the rood nodes of the parent article.
     *
     * @param article parent article
     * @return A list of root nodes.
     */
    public List<MoleculeNode> getRoots(Article article) throws RuntimeException {
        EntityManager entityManager = getEntityManager();
        EntityTransaction transaction = null;

        try {
            transaction = entityManager.getTransaction();
            transaction.begin();

            String queryString = "FROM MoleculeNode WHERE article = :article AND type = :type";
            TypedQuery<MoleculeNode> query = getEntityManager().createQuery(queryString, MoleculeNode.class);
            List<MoleculeNode> resultList = query.setParameter("article", article)
                    .setParameter("type", MoleculeNode.Type.ROOT).getResultList();
            transaction.commit();

            return resultList;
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
     * Checks if a node is the child of another node.
     *
     * @param child  child node
     * @param parent parent node
     * @return True or false.
     */
    public Boolean isChildOfParent(MoleculeNode child, MoleculeNode parent) throws RuntimeException {
        EntityManager entityManager = getEntityManager();
        EntityTransaction transaction = null;

        try {
            transaction = entityManager.getTransaction();
            transaction.begin();

            String queryString = "SELECT m FROM MoleculeNode m INNER JOIN m.children c WHERE c.id = :id";
            List<MoleculeNode> parentNodes = entityManager.createQuery(queryString, MoleculeNode.class)
                    .setParameter("id", child.getId()).getResultList();
            boolean isChildOfParent = Boolean.FALSE;

            while (parentNodes.size() > 0) {
                MoleculeNode parentNode = parentNodes.get(0);

                if (parentNode.equals(parent)) {
                    isChildOfParent = Boolean.TRUE;
                    break;
                }

                parentNodes = entityManager.createQuery(queryString, MoleculeNode.class)
                        .setParameter("id", parentNode.getId()).getResultList();
            }

            transaction.commit();
            return isChildOfParent;
        } catch (RuntimeException e) {
            ExceptionHandler.logException(e, child);

            if (transaction != null && transaction.isActive()) {
                transaction.rollback();
            }

            ExceptionHandler.handleException(e, child);
            throw e;
        } finally {
            entityManager.close();
        }
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public Boolean isRemoved(EntityManager entityManager, MoleculeNode node) {
        return node.getId() != null && entityManager.find(MoleculeNode.class, node.getId()) == null;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public Boolean isTransient(MoleculeNode node) {
        return node.getId() == null;
    }

    /**
     * {@inheritDoc}
     */
    public MoleculeNode merge(MoleculeNode node) throws RuntimeException {
        EntityManager entityManager = getEntityManager();
        EntityTransaction transaction = null;

        if (isTransient(node)) {
            throw new IllegalArgumentException("Merging a transient entity is not allowed.");
        }

        try {
            transaction = entityManager.getTransaction();
            transaction.begin();

            if (isRemoved(entityManager, node)) {
                throw new IllegalArgumentException("Merging a removed entity is not allowed.");
            }

            MoleculeNode mergedNode = entityManager.merge(node);
            String queryString = "SELECT m FROM MoleculeNode m INNER JOIN m.children c WHERE c.id = :id";
            List<MoleculeNode> parentNodes = entityManager.createQuery(queryString, MoleculeNode.class)
                    .setParameter("id", mergedNode.getId()).getResultList();

            if (parentNodes.size() > 0) { // sort children of parent node
                MoleculeNode parentNode = parentNodes.get(0);
                queryString = "FROM MoleculeNode m LEFT JOIN FETCH m.children c WHERE m.id = :id";
                parentNode = entityManager.createQuery(queryString, MoleculeNode.class)
                        .setParameter("id", parentNode.getId()).getSingleResult();
                List<MoleculeNode> children = parentNode.getChildren();
                List<MoleculeNode> childrenCopy = new ArrayList<>(children);

                childrenCopy.sort(new MoleculeNodeComparator());
                children.clear();
                entityManager.merge(parentNode);
                entityManager.flush();
                children.addAll(childrenCopy);
                entityManager.merge(parentNode);
            }

            transaction.commit();
            return mergedNode;
        } catch (RuntimeException e) {
            ExceptionHandler.logException(e, node);

            if (transaction != null && transaction.isActive()) {
                transaction.rollback();
            }

            ExceptionHandler.handleException(e, node);
            throw e;
        } finally {
            entityManager.close();
        }
    }

    /**
     * {@inheritDoc}
     */
    public void remove(MoleculeNode node) throws RuntimeException {
        EntityManager entityManager = getEntityManager();
        EntityTransaction transaction = null;

        if (isTransient(node)) {
            throw new IllegalArgumentException("Removing a transient entity is not allowed.");
        }

        try {
            transaction = entityManager.getTransaction();
            transaction.begin();

            if (isRemoved(entityManager, node)) {
                throw new IllegalArgumentException("Removing an already removed entity is not allowed.");
            }

            // fetch molecules
            String queryString = "SELECT m FROM MoleculeNode m LEFT JOIN FETCH m.molecules "
                    + "WHERE m.id = :id";
            MoleculeNode joinedNode = entityManager.createQuery(queryString, MoleculeNode.class)
                    .setParameter("id", node.getId()).getSingleResult();

            // find default node
            queryString = "FROM MoleculeNode WHERE article = :article AND type = :type";
            TypedQuery<MoleculeNode> query = getEntityManager().createQuery(queryString, MoleculeNode.class);
            MoleculeNode defaultNode = query.setParameter("article", node.getArticle())
                    .setParameter("type", MoleculeNode.Type.DEFAULT).getSingleResult();

            //  get parent and fetch child nodes
            queryString = "SELECT m.id FROM MoleculeNode m INNER JOIN m.children c WHERE c.id = :id";
            Integer parentId = entityManager.createQuery(queryString, Integer.class)
                    .setParameter("id", node.getId()).getSingleResult();
            queryString = "SELECT m FROM MoleculeNode m LEFT JOIN FETCH m.children WHERE m.id = :id";
            MoleculeNode joinedParent = entityManager.createQuery(queryString, MoleculeNode.class)
                    .setParameter("id", parentId).getSingleResult();

            joinedParent.getChildren().remove(node);
            entityManager.merge(joinedParent);

            for (Molecule molecule : joinedNode.getMolecules()) {
                molecule.setNode(defaultNode);
                entityManager.merge(molecule);
            }

            entityManager.remove(entityManager.contains(node) ? node : entityManager.merge(node));
            transaction.commit();
        } catch (RuntimeException e) {
            ExceptionHandler.logException(e, node);

            if (transaction != null && transaction.isActive()) {
                transaction.rollback();
            }

            ExceptionHandler.handleException(e, node);
            throw e;
        } finally {
            entityManager.close();
        }
    }

    /**
     * Removes a node from its parent node.
     *
     * @param node a node
     */
    public void removeFromParent(MoleculeNode node) throws RuntimeException {
        EntityManager entityManager = getEntityManager();
        EntityTransaction transaction = null;

        try {
            transaction = entityManager.getTransaction();
            transaction.begin();
            String queryString = "SELECT m.id FROM MoleculeNode m INNER JOIN m.children c WHERE c.id = :id";
            List<Integer> parentIds = entityManager.createQuery(queryString, Integer.class)
                    .setParameter("id", node.getId()).getResultList();

            if (parentIds.size() > 0) {
                int parentId = parentIds.get(0);
                queryString = "SELECT m FROM MoleculeNode m LEFT JOIN FETCH m.children WHERE m.id = :id";
                MoleculeNode joinedParent = entityManager.createQuery(queryString, MoleculeNode.class)
                        .setParameter("id", parentId).getSingleResult();

                joinedParent.getChildren().remove(node);
                entityManager.merge(joinedParent);
            }

            transaction.commit();
        } catch (RuntimeException e) {
            ExceptionHandler.logException(e, node);

            if (transaction != null && transaction.isActive()) {
                transaction.rollback();
            }

            ExceptionHandler.handleException(e, node);
            throw e;
        } finally {
            entityManager.close();
        }
    }
}
