package leiapp.entity.sector;

import leiapp.data.ExceptionHandler;
import leiapp.data.GenericService;
import leiapp.entity.geography.LangGeo;

import javax.persistence.EntityManager;
import javax.persistence.EntityTransaction;
import javax.persistence.TypedQuery;
import java.util.ArrayList;
import java.util.List;

/**
 * A sector service for data access.
 */
public class SectorService extends GenericService<Sector> {
    /**
     * Creates a sector service.
     */
    public SectorService() {
        super(Sector.class);
    }

    /**
     * Adds a sector to a parent sector.
     *
     * @param sector   a sector
     * @param parent a parent sector
     */
    public void addToParent(Sector sector, Sector parent) {
        EntityManager entityManager = getEntityManager();
        EntityTransaction transaction = null;

        try {
            transaction = entityManager.getTransaction();
            transaction.begin();

            String queryString = "FROM Sector s LEFT JOIN FETCH s.children c WHERE s = :parent";
            parent = entityManager.createQuery(queryString, Sector.class).setParameter("parent", parent)
                    .getSingleResult();
            List<Sector> children = parent.getChildren();

            children.add(sector);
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
     * Finds a sector by a abbreviation string.
     *
     * @param abbreviationString a abbreviation string
     * @return An object.
     */
    public Sector findByAbbreviation(String abbreviationString) throws RuntimeException {
        EntityManager entityManager = getEntityManager();
        EntityTransaction transaction = null;

        try {
            transaction = entityManager.getTransaction();
            transaction.begin();
            String queryString = "FROM Sector WHERE abbreviation = :abbreviation";
            TypedQuery<Sector> query = getEntityManager().createQuery(queryString, Sector.class);
            Sector result = query.setParameter("abbreviation", abbreviationString).getSingleResult();
            transaction.commit();

            return result;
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
     * Returns the child sectors of the parent sector.
     *
     * @param parent parent sector
     * @return A list of child sectors.
     */
    public List<Sector> getChildren(Sector parent) throws RuntimeException {
        EntityManager entityManager = getEntityManager();
        EntityTransaction transaction = null;

        try {
            transaction = entityManager.getTransaction();
            transaction.begin();
            String queryString = "FROM Sector s LEFT JOIN FETCH s.children c WHERE s = :parent";
            parent = entityManager.createQuery(queryString, Sector.class).setParameter("parent", parent)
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
     * Returns a list of default sectors.
     *
     * @return A list of default sectors.
     */
    public List<Sector> getDefaults() throws RuntimeException {
        EntityManager entityManager = getEntityManager();
        EntityTransaction transaction = null;

        try {
            transaction = entityManager.getTransaction();
            transaction.begin();

            String queryString = "FROM Sector WHERE type = :type";
            TypedQuery<Sector> query = getEntityManager().createQuery(queryString, Sector.class);
            List<Sector> resultList = query.setParameter("type", Sector.Type.DEFAULT).getResultList();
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
     * Returns the parent sector of a sector.
     *
     * @param sector a sector
     * @return The parent sector or null.
     */
    public Sector getParent(Sector sector) throws RuntimeException {
        EntityManager entityManager = getEntityManager();
        EntityTransaction transaction = null;

        try {
            transaction = entityManager.getTransaction();
            transaction.begin();

            String queryString = "SELECT s FROM Sector s INNER JOIN s.children c WHERE c.id = :id";
            List<Sector> parents = entityManager.createQuery(queryString, Sector.class)
                    .setParameter("id", sector.getId()).getResultList();

            transaction.commit();

            if (parents.size() > 0) {
                return parents.get(0);
            } else {
                return null;
            }
        } catch (RuntimeException e) {
            ExceptionHandler.logException(e, sector);

            if (transaction != null && transaction.isActive()) {
                transaction.rollback();
            }

            ExceptionHandler.handleException(e, sector);
            throw e;
        } finally {
            entityManager.close();
        }
    }

    /**
     * Returns a list of root sectors.
     *
     * @return A list of root sectors.
     */
    public List<Sector> getRoots() throws RuntimeException {
        EntityManager entityManager = getEntityManager();
        EntityTransaction transaction = null;

        try {
            transaction = entityManager.getTransaction();
            transaction.begin();

            String queryString = "FROM Sector WHERE type = :type";
            TypedQuery<Sector> query = getEntityManager().createQuery(queryString, Sector.class);
            List<Sector> resultList = query.setParameter("type", Sector.Type.ROOT).getResultList();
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
     * Creates the default sector and the root sector.
     */
    public void init() {
        EntityManager entityManager = getEntityManager();
        EntityTransaction transaction = null;

        try {
            transaction = entityManager.getTransaction();
            transaction.begin();

            String queryString = "FROM Sector WHERE type = :type";
            Sector defaultSector = null;

            // find default sector
            TypedQuery<Sector> defaultQuery = getEntityManager().createQuery(queryString, Sector.class);
            List<Sector> defaultSectors = defaultQuery.setParameter("type", Sector.Type.DEFAULT).getResultList();

            if (defaultSectors.isEmpty()) { // create default sector
                defaultSector = new Sector();

                defaultSector.setAbbreviation("");
                defaultSector.setAvailable(Boolean.FALSE);
                defaultSector.setDescription("");
                defaultSector.setName("");
                defaultSector.setPath("");
                defaultSector.setType(Sector.Type.DEFAULT);
                entityManager.persist(defaultSector);
            }

            // find root sectors
            TypedQuery<Sector> rootQuery = getEntityManager().createQuery(queryString, Sector.class);
            List<Sector> resultList = rootQuery.setParameter("type", Sector.Type.ROOT).getResultList();

            if (resultList.isEmpty()) { // create root sector
                Sector rootSector = new Sector();

                rootSector.getChildren().add(defaultSector);
                rootSector.setAbbreviation("");
                rootSector.setAvailable(Boolean.FALSE);
                rootSector.setDescription("");
                rootSector.setName("");
                rootSector.setPath("");
                rootSector.setType(Sector.Type.ROOT);
                entityManager.persist(rootSector);
            }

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
     * Checks if a sector is the child of another sector.
     *
     * @param child  child sector
     * @param parent parent sector
     * @return True or false.
     */
    public Boolean isChildOfParent(Sector child, Sector parent) throws RuntimeException {
        EntityManager entityManager = getEntityManager();
        EntityTransaction transaction = null;

        try {
            transaction = entityManager.getTransaction();
            transaction.begin();

            String queryString = "SELECT s FROM Sector s INNER JOIN s.children c WHERE c.id = :id";
            List<Sector> parents = entityManager.createQuery(queryString, Sector.class)
                    .setParameter("id", child.getId()).getResultList();
            boolean isChildOfParent = Boolean.FALSE;

            while (parents.size() > 0) {
                Sector parentSector = parents.get(0);

                if (parentSector.equals(parent)) {
                    isChildOfParent = Boolean.TRUE;
                    break;
                }

                parents = entityManager.createQuery(queryString, Sector.class)
                        .setParameter("id", parentSector.getId()).getResultList();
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
    public Boolean isRemoved(EntityManager entityManager, Sector sector) {
        return sector.getId() != null && entityManager.find(Sector.class, sector.getId()) == null;
    }

    /**
     * {@inheritDoc}
     */
    public Boolean isTransient(Sector sector) {
        return sector.getId() == null;
    }

    /**
     * {@inheritDoc}
     */
    public Sector merge(Sector sector) throws RuntimeException {
        EntityManager entityManager = getEntityManager();
        EntityTransaction transaction = null;

        if (isTransient(sector)) {
            throw new IllegalArgumentException("Merging a transient entity is not allowed.");
        }

        try {
            transaction = entityManager.getTransaction();
            transaction.begin();

            if (isRemoved(entityManager, sector)) {
                throw new IllegalArgumentException("Merging a removed entity is not allowed.");
            }

            Sector mergedSector = entityManager.merge(sector);
            String queryString = "SELECT s FROM Sector s INNER JOIN s.children c WHERE c.id = :id";
            List<Sector> parentSectors = entityManager.createQuery(queryString, Sector.class)
                    .setParameter("id", mergedSector.getId()).getResultList();

            if (parentSectors.size() > 0) { // sort children of parent sector
                Sector parentSector = parentSectors.get(0);
                queryString = "FROM Sector s LEFT JOIN FETCH s.children c WHERE m.id = :id";
                parentSector = entityManager.createQuery(queryString, Sector.class)
                        .setParameter("id", parentSector.getId()).getSingleResult();
                List<Sector> children = parentSector.getChildren();
                List<Sector> childrenCopy = new ArrayList<>(children);

                childrenCopy.sort(new SectorComparator());
                children.clear();
                entityManager.merge(parentSector);
                entityManager.flush();
                children.addAll(childrenCopy);
                entityManager.merge(parentSector);
            }

            transaction.commit();
            return mergedSector;
        } catch (RuntimeException e) {
            ExceptionHandler.logException(e, sector);

            if (transaction != null && transaction.isActive()) {
                transaction.rollback();
            }

            ExceptionHandler.handleException(e, sector);
            throw e;
        } finally {
            entityManager.close();
        }
    }

    /**
     * {@inheritDoc}
     */
    public void remove(Sector sector) throws RuntimeException {
        EntityManager entityManager = getEntityManager();
        EntityTransaction transaction = null;

        if (isTransient(sector)) {
            throw new IllegalArgumentException("Removing a transient entity is not allowed.");
        }

        try {
            transaction = entityManager.getTransaction();
            transaction.begin();

            if (isRemoved(entityManager, sector)) {
                throw new IllegalArgumentException("Removing an already removed entity is not allowed.");
            }

            // fetch language geography entities
            String queryString = "SELECT s FROM Sector s LEFT JOIN FETCH s.langGeos "
                    + "WHERE s.id = :id";
            Sector joinedSector = entityManager.createQuery(queryString, Sector.class)
                    .setParameter("id", sector.getId()).getSingleResult();

            // find default sector
            queryString = "FROM Sector WHERE type = :type";
            TypedQuery<Sector> query = getEntityManager().createQuery(queryString, Sector.class);
            Sector defaultSector = query.setParameter("type", Sector.Type.DEFAULT).getSingleResult();

            //  get parent and fetch child sectors
            queryString = "SELECT s.id FROM Sector s INNER JOIN s.children c WHERE c.id = :id";
            Integer parentId = entityManager.createQuery(queryString, Integer.class)
                    .setParameter("id", sector.getId()).getSingleResult();
            queryString = "SELECT s FROM Sector s LEFT JOIN FETCH s.children WHERE s.id = :id";
            Sector joinedParent = entityManager.createQuery(queryString, Sector.class)
                    .setParameter("id", parentId).getSingleResult();

            joinedParent.getChildren().remove(sector);
            entityManager.merge(joinedParent);

            for (LangGeo langGeo : joinedSector.getLangGeos()) {
                langGeo.setSector(defaultSector);
                entityManager.merge(langGeo);
            }

            entityManager.remove(entityManager.contains(sector) ? sector : entityManager.merge(sector));
            transaction.commit();
        } catch (RuntimeException e) {
            ExceptionHandler.logException(e, sector);

            if (transaction != null && transaction.isActive()) {
                transaction.rollback();
            }

            ExceptionHandler.handleException(e, sector);
            throw e;
        } finally {
            entityManager.close();
        }
    }

    /**
     * Removes a sector from its parent sector.
     *
     * @param sector a sector
     */
    public void removeFromParent(Sector sector) throws RuntimeException {
        EntityManager entityManager = getEntityManager();
        EntityTransaction transaction = null;

        try {
            transaction = entityManager.getTransaction();
            transaction.begin();
            String queryString = "SELECT s.id FROM Sector s INNER JOIN s.children c WHERE c.id = :id";
            List<Integer> parentIds = entityManager.createQuery(queryString, Integer.class)
                    .setParameter("id", sector.getId()).getResultList();

            if (parentIds.size() > 0) {
                int parentId = parentIds.get(0);
                queryString = "SELECT s FROM Sector s LEFT JOIN FETCH s.children WHERE s.id = :id";
                Sector joinedParent = entityManager.createQuery(queryString, Sector.class)
                        .setParameter("id", parentId).getSingleResult();

                joinedParent.getChildren().remove(sector);
                entityManager.merge(joinedParent);
            }

            transaction.commit();
        } catch (RuntimeException e) {
            ExceptionHandler.logException(e, sector);

            if (transaction != null && transaction.isActive()) {
                transaction.rollback();
            }

            ExceptionHandler.handleException(e, sector);
            throw e;
        } finally {
            entityManager.close();
        }
    }
}
