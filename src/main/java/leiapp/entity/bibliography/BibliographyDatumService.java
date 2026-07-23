package leiapp.entity.bibliography;

import leiapp.data.ExceptionHandler;
import leiapp.data.GenericService;
import leiapp.entity.dating.Dating;
import leiapp.entity.geography.LangGeo;

import javax.persistence.EntityManager;
import javax.persistence.EntityTransaction;
import javax.persistence.TypedQuery;
import java.net.URL;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

/**
 * A bibliography datum service for data access.
 */
public class BibliographyDatumService extends GenericService<BibliographyDatum> {
    /**
     * Creates a bibliography datum service.
     */
    public BibliographyDatumService() {
        super(BibliographyDatum.class);
    }

    /**
     * Adds a transient dating mapping to a bibliography datum and merges it.
     *
     * @param bibliographyDatum a bibliography datum
     * @param datingMapping     a dating mapping
     * @return The merged dating mapping.
     */
    public BibliographyDatum addDatingMappingAndMerge(BibliographyDatum bibliographyDatum, DatingMapping datingMapping)
            throws RuntimeException {
        EntityManager entityManager = getEntityManager();
        EntityTransaction transaction = null;

        try {
            transaction = entityManager.getTransaction();
            transaction.begin();

            String bibliographyDatumQueryString = "SELECT bd FROM BibliographyDatum bd LEFT JOIN FETCH "
                    + "bd.datingMappings WHERE bd.id = :id";
            TypedQuery<BibliographyDatum> bibliographyDatumQuery = entityManager
                    .createQuery(bibliographyDatumQueryString, BibliographyDatum.class);
            BibliographyDatum fetchedBibliographyDatum = bibliographyDatumQuery
                    .setParameter("id", bibliographyDatum.getId()).getSingleResult();

            entityManager.persist(datingMapping);
            fetchedBibliographyDatum.getDatingMappings().add(datingMapping);
            BibliographyDatum mergedBibliographyDatum = entityManager.merge(fetchedBibliographyDatum);
            transaction.commit();

            return mergedBibliographyDatum;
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
     * Finds a siglum by a string its name starts with.
     *
     * @param siglumStart a siglum string
     * @param maxResults  maximum number of results
     * @return A list of bibliography datum entries.
     */
    public List<BibliographyDatum> findBySiglumStart(String siglumStart, int maxResults) throws RuntimeException {
        EntityManager entityManager = getEntityManager();
        EntityTransaction transaction = null;

        try {
            transaction = entityManager.getTransaction();
            transaction.begin();
            String queryString = "FROM BibliographyDatum WHERE bibliography.siglum LIKE :siglum "
                    + "ORDER BY bibliography.siglum";
            TypedQuery<BibliographyDatum> query = entityManager.createQuery(queryString, BibliographyDatum.class);
            List<BibliographyDatum> resultList = query.setParameter("siglum", siglumStart + "%")
                    .setMaxResults(maxResults).getResultList();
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
     * Returns the dating objects of a bibliography datum.
     *
     * @param bibliographyDatum a bibliography datum
     * @return A list of dating objects.
     */
    public List<Dating> getDatings(BibliographyDatum bibliographyDatum) {
        EntityManager entityManager = getEntityManager();
        EntityTransaction transaction = null;

        try {
            transaction = entityManager.getTransaction();
            transaction.begin();

            String bibliographyDatumQueryString = "SELECT bd FROM BibliographyDatum bd LEFT JOIN FETCH "
                    + "bd.datingMappings WHERE bd.id = :id";
            TypedQuery<BibliographyDatum> bibliographyDatumQuery = entityManager
                    .createQuery(bibliographyDatumQueryString, BibliographyDatum.class);
            BibliographyDatum fetchedBibliographyDatum = bibliographyDatumQuery
                    .setParameter("id", bibliographyDatum.getId()).getSingleResult();
            List<DatingMapping> datingMappings = fetchedBibliographyDatum.getDatingMappings();
            List<Dating> datings = new ArrayList<>();

            for (DatingMapping datingMapping : datingMappings) {
                Dating dating = datingMapping.getDating();

                if (dating != null) {
                    datings.add(dating);
                }
            }

            transaction.commit();
            // make sure, the order of datings is right
            Collections.sort(datings);
            return datings;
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
     * Returns the dating objects of a bibliography datum.
     *
     * @param bibliographyDatum a bibliography datum
     * @return A list of dating objects.
     */
    public List<DatingMapping> getDatingMappings(BibliographyDatum bibliographyDatum) {
        EntityManager entityManager = getEntityManager();
        EntityTransaction transaction = null;

        try {
            transaction = entityManager.getTransaction();
            transaction.begin();

            String bibliographyDatumQueryString = "SELECT bd FROM BibliographyDatum bd LEFT JOIN FETCH "
                    + "bd.datingMappings WHERE bd.id = :id";
            TypedQuery<BibliographyDatum> bibliographyDatumQuery = getEntityManager()
                    .createQuery(bibliographyDatumQueryString, BibliographyDatum.class);
            BibliographyDatum fetchedBibliographyDatum = bibliographyDatumQuery
                    .setParameter("id", bibliographyDatum.getId()).getSingleResult();

            transaction.commit();
            return fetchedBibliographyDatum.getDatingMappings().stream().sorted().collect(Collectors.toList());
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
     * Returns the hyperlinks of a bibliography datum.
     *
     * @param entity a bibliography datum
     * @return A list of URLs.
     */
    public List<URL> getHyperlinks(BibliographyDatum entity) {
        EntityManager entityManager = getEntityManager();
        EntityTransaction transaction = null;

        try {
            transaction = entityManager.getTransaction();
            transaction.begin();
            String queryString = "SELECT bd FROM BibliographyDatum bd LEFT JOIN FETCH bd.hyperlinks WHERE bd.id = :id";
            TypedQuery<BibliographyDatum> query = getEntityManager().createQuery(queryString, BibliographyDatum.class);
            BibliographyDatum bibliographyDatum = query.setParameter("id", entity.getId()).getSingleResult();
            transaction.commit();

            return bibliographyDatum.getHyperlinks();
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
     * Returns the language geography objects of a bibliography datum.
     *
     * @param bibliographyDatum a bibliography datum
     * @return A list of language geography objects.
     */
    public List<LangGeo> getLangGeos(BibliographyDatum bibliographyDatum) {
        EntityManager entityManager = getEntityManager();
        EntityTransaction transaction = null;

        try {
            transaction = entityManager.getTransaction();
            transaction.begin();

            String bibliographyDatumQueryString = "SELECT bd FROM BibliographyDatum bd LEFT JOIN FETCH "
                    + "bd.datingMappings WHERE bd.id = :id";
            TypedQuery<BibliographyDatum> bibliographyDatumQuery = getEntityManager()
                    .createQuery(bibliographyDatumQueryString, BibliographyDatum.class);
            BibliographyDatum fetchedBibliographyDatum = bibliographyDatumQuery
                    .setParameter("id", bibliographyDatum.getId()).getSingleResult();
            List<DatingMapping> datingMappings = fetchedBibliographyDatum.getDatingMappings();
            List<LangGeo> langGeos = new ArrayList<>();

            for (DatingMapping datingMapping : datingMappings) {
                String datingMappingQueryString = "SELECT dm FROM DatingMapping dm LEFT JOIN FETCH dm.langGeos " +
                        "WHERE dm.id = :id";
                TypedQuery<DatingMapping> datingMappingQuery = getEntityManager()
                        .createQuery(datingMappingQueryString, DatingMapping.class);
                DatingMapping fetchedDatingMapping = datingMappingQuery.setParameter("id", datingMapping.getId())
                        .getSingleResult();
                langGeos.addAll(fetchedDatingMapping.getLangGeos());
            }

            transaction.commit();
            return langGeos.stream().distinct().sorted().collect(Collectors.toList());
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
     * Returns the language geography objects of a bibliography datum with a specific dating.
     *
     * @param bibliographyDatum a bibliography datum
     * @param dating            a dating
     * @return A list of language geography objects.
     */
    public List<LangGeo> getLangGeos(BibliographyDatum bibliographyDatum, Dating dating) {
        EntityManager entityManager = getEntityManager();
        EntityTransaction transaction = null;

        try {
            transaction = entityManager.getTransaction();
            transaction.begin();

            String bibliographyDatumQueryString = "SELECT bd FROM BibliographyDatum bd LEFT JOIN FETCH "
                    + "bd.datingMappings dm WHERE bd.id = :id AND dm.dating.id = :datingId";
            TypedQuery<BibliographyDatum> bibliographyDatumQuery = getEntityManager()
                    .createQuery(bibliographyDatumQueryString, BibliographyDatum.class);
            BibliographyDatum fetchedBibliographyDatum = bibliographyDatumQuery
                    .setParameter("id", bibliographyDatum.getId()).setParameter("datingId", dating.getId())
                    .getSingleResult();
            List<DatingMapping> datingMappings = fetchedBibliographyDatum.getDatingMappings();
            List<LangGeo> langGeos = new ArrayList<>();

            for (DatingMapping datingMapping : datingMappings) {
                String datingMappingQueryString = "SELECT dm FROM DatingMapping dm LEFT JOIN FETCH dm.langGeos " +
                        "WHERE dm.id = :id";
                TypedQuery<DatingMapping> datingMappingQuery = getEntityManager()
                        .createQuery(datingMappingQueryString, DatingMapping.class);
                DatingMapping fetchedDatingMapping = datingMappingQuery.setParameter("id", datingMapping.getId())
                        .getSingleResult();
                langGeos.addAll(fetchedDatingMapping.getLangGeos());
            }

            transaction.commit();
            return langGeos.stream().distinct().sorted().collect(Collectors.toList());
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
    public Boolean isRemoved(EntityManager entityManager, BibliographyDatum entity) {
        return entity.getId() != null && entityManager.find(BibliographyDatum.class, entity.getId()) == null;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public Boolean isTransient(BibliographyDatum entity) {
        return entity.getId() == null;
    }

    /**
     * Merges a dating mapping to a bibliography datum and merges it.
     *
     * @param bibliographyDatum a bibliography datum
     * @param datingMapping     a dating mapping
     * @return The merged dating mapping.
     */
    public BibliographyDatum mergeDatingMappingAndMerge(BibliographyDatum bibliographyDatum, DatingMapping datingMapping)
            throws RuntimeException {
        EntityManager entityManager = getEntityManager();
        EntityTransaction transaction = null;

        try {
            transaction = entityManager.getTransaction();
            transaction.begin();

            String bibliographyDatumQueryString = "SELECT bd FROM BibliographyDatum bd LEFT JOIN FETCH "
                    + "bd.datingMappings WHERE bd.id = :id";
            TypedQuery<BibliographyDatum> bibliographyDatumQuery = entityManager
                    .createQuery(bibliographyDatumQueryString, BibliographyDatum.class);
            BibliographyDatum fetchedBibliographyDatum = bibliographyDatumQuery
                    .setParameter("id", bibliographyDatum.getId()).getSingleResult();

            int index = fetchedBibliographyDatum.getDatingMappings().indexOf(datingMapping);
            DatingMapping mergedDatingMapping = entityManager.merge(datingMapping);
            fetchedBibliographyDatum.getDatingMappings().set(index, mergedDatingMapping);
            BibliographyDatum mergedBibliographyDatum = entityManager.merge(fetchedBibliographyDatum);
            transaction.commit();

            return mergedBibliographyDatum;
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
     * Removes a dating mapping from a bibliography datum and merges it.
     *
     * @param bibliographyDatum a bibliography datum
     * @param datingMapping a dating mapping
     */
    public void removeDatingMappingAndMerge(BibliographyDatum bibliographyDatum, DatingMapping datingMapping)
            throws RuntimeException {
        EntityManager entityManager = getEntityManager();
        EntityTransaction transaction = null;

        try {
            transaction = entityManager.getTransaction();
            transaction.begin();

            String bibliographyDatumQueryString = "SELECT bd FROM BibliographyDatum bd LEFT JOIN FETCH "
                    + "bd.datingMappings WHERE bd.id = :id";
            TypedQuery<BibliographyDatum> bibliographyDatumQuery = getEntityManager()
                    .createQuery(bibliographyDatumQueryString, BibliographyDatum.class);
            BibliographyDatum fetchedBibliographyDatum = bibliographyDatumQuery
                    .setParameter("id", bibliographyDatum.getId()).getSingleResult();

            fetchedBibliographyDatum.getDatingMappings().remove(datingMapping);
            entityManager.merge(fetchedBibliographyDatum);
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
}
