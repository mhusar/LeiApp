package leiapp.entity.bibliography;

import leiapp.data.ExceptionHandler;
import leiapp.data.GenericService;
import leiapp.entity.dating.Dating;
import leiapp.entity.geography.LangGeo;

import javax.persistence.EntityManager;
import javax.persistence.EntityTransaction;
import javax.persistence.TypedQuery;
import java.net.URL;
import java.util.List;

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
     * Finds a siglum by a string its name starts with.
     *
     * @param siglumStart a siglum string
     * @param maxResults maximum number of results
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
            TypedQuery<BibliographyDatum> query = getEntityManager().createQuery(queryString, BibliographyDatum.class);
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
     * @param entity a bibliography datum
     * @return A list of dating objects.
     */
    public List<Dating> getDatings(BibliographyDatum entity) {
        EntityManager entityManager = getEntityManager();
        EntityTransaction transaction = null;

        try {
            transaction = entityManager.getTransaction();
            transaction.begin();
            String queryString = "SELECT bd FROM BibliographyDatum bd LEFT JOIN FETCH bd.datings WHERE bd.id = :id";
            TypedQuery<BibliographyDatum> query = getEntityManager().createQuery(queryString, BibliographyDatum.class);
            BibliographyDatum bibliographyDatum= query.setParameter("id", entity.getId()).getSingleResult();
            transaction.commit();

            return bibliographyDatum.getDatings();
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
            BibliographyDatum bibliographyDatum= query.setParameter("id", entity.getId()).getSingleResult();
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
     * @param entity a bibliography datum
     * @return A list of language geography objects.
     */
    public List<LangGeo> getLangGeos(BibliographyDatum entity) {
        EntityManager entityManager = getEntityManager();
        EntityTransaction transaction = null;

        try {
            transaction = entityManager.getTransaction();
            transaction.begin();
            String queryString = "SELECT bd FROM BibliographyDatum bd LEFT JOIN FETCH bd.langGeos WHERE bd.id = :id";
            TypedQuery<BibliographyDatum> query = getEntityManager().createQuery(queryString, BibliographyDatum.class);
            BibliographyDatum bibliographyDatum= query.setParameter("id", entity.getId()).getSingleResult();
            transaction.commit();

            return bibliographyDatum.getLangGeos();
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
}
