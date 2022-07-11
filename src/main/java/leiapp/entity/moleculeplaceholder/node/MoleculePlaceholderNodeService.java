package leiapp.entity.moleculeplaceholder.node;

import leiapp.data.ExceptionHandler;
import leiapp.data.GenericService;
import leiapp.entity.article.ArticlePlaceholder;
import leiapp.entity.moleculeplaceholder.MoleculePlaceholder;

import javax.persistence.EntityManager;
import javax.persistence.EntityTransaction;
import javax.persistence.TypedQuery;
import java.util.ArrayList;
import java.util.List;

/**
 * A molecule placeholder node service for data access.
 */
public class MoleculePlaceholderNodeService extends GenericService<MoleculePlaceholderNode> {
    /**
     * Creates a molecule placeholder node service.
     */
    public MoleculePlaceholderNodeService() {
        super(MoleculePlaceholderNode.class);
    }

    /**
     * Adds a node to a parent node.
     *
     * @param node   a node
     * @param parent a parent node
     */
    public void addToParent(MoleculePlaceholderNode node, MoleculePlaceholderNode parent) {
        EntityManager entityManager = getEntityManager();
        EntityTransaction transaction = null;

        try {
            transaction = entityManager.getTransaction();
            transaction.begin();

            String queryString = "FROM MoleculePlaceholderNode m LEFT JOIN FETCH m.children c WHERE m = :parent";
            parent = entityManager.createQuery(queryString, MoleculePlaceholderNode.class)
                    .setParameter("parent", parent).getSingleResult();
            List<MoleculePlaceholderNode> children = parent.getChildren();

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
    public List<MoleculePlaceholderNode> getChildren(MoleculePlaceholderNode parent) throws RuntimeException {
        EntityManager entityManager = getEntityManager();
        EntityTransaction transaction = null;

        try {
            transaction = entityManager.getTransaction();
            transaction.begin();
            String queryString = "FROM MoleculePlaceholderNode m LEFT JOIN FETCH m.children c WHERE m = :parent";
            parent = entityManager.createQuery(queryString, MoleculePlaceholderNode.class)
                    .setParameter("parent", parent).getSingleResult();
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
     * Returns the parent node of a node.
     *
     * @param node a node
     * @return The parent node or null.
     */
    public MoleculePlaceholderNode getParent(MoleculePlaceholderNode node) throws RuntimeException {
        EntityManager entityManager = getEntityManager();
        EntityTransaction transaction = null;

        try {
            transaction = entityManager.getTransaction();
            transaction.begin();

            String queryString = "SELECT m FROM MoleculePlaceholderNode m INNER JOIN m.children c WHERE c.id = :id";
            List<MoleculePlaceholderNode> parentNodes = entityManager
                    .createQuery(queryString, MoleculePlaceholderNode.class)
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
    public List<MoleculePlaceholderNode> getRoots(ArticlePlaceholder article) throws RuntimeException {
        EntityManager entityManager = getEntityManager();
        EntityTransaction transaction = null;

        try {
            transaction = entityManager.getTransaction();
            transaction.begin();

            String queryString = "FROM MoleculePlaceholderNode WHERE article = :article AND type = :type";
            TypedQuery<MoleculePlaceholderNode> query = getEntityManager().createQuery(queryString,
                    MoleculePlaceholderNode.class);
            List<MoleculePlaceholderNode> resultList = query.setParameter("article", article)
                    .setParameter("type", MoleculePlaceholderNode.Type.ROOT).getResultList();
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
    public Boolean isChildOfParent(MoleculePlaceholderNode child, MoleculePlaceholderNode parent) throws RuntimeException {
        EntityManager entityManager = getEntityManager();
        EntityTransaction transaction = null;

        try {
            transaction = entityManager.getTransaction();
            transaction.begin();

            String queryString = "SELECT m FROM MoleculePlaceholderNode m INNER JOIN m.children c WHERE c.id = :id";
            List<MoleculePlaceholderNode> parentNodes = entityManager
                    .createQuery(queryString, MoleculePlaceholderNode.class)
                    .setParameter("id", child.getId()).getResultList();
            boolean isChildOfParent = Boolean.FALSE;

            while (parentNodes.size() > 0) {
                MoleculePlaceholderNode parentNode = parentNodes.get(0);

                if (parentNode.equals(parent)) {
                    isChildOfParent = Boolean.TRUE;
                    break;
                }

                parentNodes = entityManager
                        .createQuery(queryString, MoleculePlaceholderNode.class)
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
    public Boolean isRemoved(EntityManager entityManager, MoleculePlaceholderNode node) {
        return node.getId() != null && entityManager.find(MoleculePlaceholderNode.class, node.getId()) == null;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public Boolean isTransient(MoleculePlaceholderNode node) {
        return node.getId() == null;
    }

    /**
     * {@inheritDoc}
     */
    public MoleculePlaceholderNode merge(MoleculePlaceholderNode node) throws RuntimeException {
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

            MoleculePlaceholderNode mergedNode = entityManager.merge(node);
            String queryString = "SELECT m FROM MoleculePlaceholderNode m INNER JOIN m.children c WHERE c.id = :id";
            List<MoleculePlaceholderNode> parentNodes = entityManager
                    .createQuery(queryString, MoleculePlaceholderNode.class)
                    .setParameter("id", mergedNode.getId()).getResultList();

            if (parentNodes.size() > 0) { // sort children of parent node
                MoleculePlaceholderNode parentNode = parentNodes.get(0);
                queryString = "FROM MoleculePlaceholderNode m LEFT JOIN FETCH m.children c WHERE m.id = :id";
                parentNode = entityManager.createQuery(queryString, MoleculePlaceholderNode.class)
                        .setParameter("id", parentNode.getId()).getSingleResult();
                List<MoleculePlaceholderNode> children = parentNode.getChildren();
                List<MoleculePlaceholderNode> childrenCopy = new ArrayList<>(children);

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
    public void remove(MoleculePlaceholderNode node) throws RuntimeException {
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
            String queryString = "SELECT m FROM MoleculePlaceholderNode m LEFT JOIN FETCH m.moleculePlaceholders "
                    + "WHERE m.id = :id";
            MoleculePlaceholderNode joinedNode = entityManager.createQuery(queryString, MoleculePlaceholderNode.class)
                    .setParameter("id", node.getId()).getSingleResult();

            // find default node
            queryString = "FROM MoleculePlaceholderNode WHERE article = :article AND type = :type";
            TypedQuery<MoleculePlaceholderNode> query = getEntityManager().createQuery(queryString,
                    MoleculePlaceholderNode.class);
            MoleculePlaceholderNode defaultNode = query.setParameter("article", node.getArticle())
                    .setParameter("type", MoleculePlaceholderNode.Type.DEFAULT).getSingleResult();

            //  get parent and fetch child nodes
            queryString = "SELECT m.id FROM MoleculePlaceholderNode m INNER JOIN m.children c WHERE c.id = :id";
            Integer parentId = entityManager.createQuery(queryString, Integer.class)
                    .setParameter("id", node.getId()).getSingleResult();
            queryString = "SELECT m FROM MoleculePlaceholderNode m LEFT JOIN FETCH m.children WHERE m.id = :id";
            MoleculePlaceholderNode joinedParent = entityManager.createQuery(queryString, MoleculePlaceholderNode.class)
                    .setParameter("id", parentId).getSingleResult();

            joinedParent.getChildren().remove(node);
            entityManager.merge(joinedParent);

            for (MoleculePlaceholder molecule : joinedNode.getMoleculePlaceholders()) {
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
    public void removeFromParent(MoleculePlaceholderNode node) throws RuntimeException {
        EntityManager entityManager = getEntityManager();
        EntityTransaction transaction = null;

        try {
            transaction = entityManager.getTransaction();
            transaction.begin();
            String queryString = "SELECT m.id FROM MoleculePlaceholderNode m INNER JOIN m.children c WHERE c.id = :id";
            List<Integer> parentIds = entityManager.createQuery(queryString, Integer.class)
                    .setParameter("id", node.getId()).getResultList();

            if (parentIds.size() > 0) {
                int parentId = parentIds.get(0);
                queryString = "SELECT m FROM MoleculePlaceholderNode m LEFT JOIN FETCH m.children WHERE m.id = :id";
                MoleculePlaceholderNode joinedParent = entityManager
                        .createQuery(queryString, MoleculePlaceholderNode.class)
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
