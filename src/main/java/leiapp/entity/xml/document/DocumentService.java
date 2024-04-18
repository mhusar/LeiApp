package leiapp.entity.xml.document;

import leiapp.data.ExceptionHandler;
import leiapp.data.GenericService;

import javax.persistence.EntityManager;
import javax.persistence.EntityTransaction;
import javax.persistence.TypedQuery;
import java.util.List;

/**
 * A document service for data access.
 */
public class DocumentService extends GenericService<Document> {
    /**
     * List of default documents.
     */
    private final List<Document> defaultDocuments = List.of(
            new Document(DocumentProfile.Profile.FOOTNOTE, "<note place=\"foot\"", "Footnote", "</note>", "")
    );

    /**
     * Creates a document service.
     */
    public DocumentService() {
        super(Document.class);
    }

    /**
     * Creates default documents.
     */
    public void createDefaultDocuments() {
        EntityManager entityManager = getEntityManager();
        EntityTransaction transaction = null;

        try {
            transaction = entityManager.getTransaction();
            transaction.begin();

            for (Document document : defaultDocuments) {
                TypedQuery<Document> query = getEntityManager()
                        .createQuery("FROM Document WHERE profile = :profile", Document.class);
                List<Document> resultList = query.setParameter("profile", document.getProfile()).getResultList();

                if (resultList.isEmpty()) {
                    entityManager.persist(document);
                }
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
     * Finds a document by its profile.
     *
     * @param profile profile
     * @return A list of Document objects.
     */
    public List<Document> findByProfile(DocumentProfile.Profile profile) throws RuntimeException {
        EntityManager entityManager = getEntityManager();
        EntityTransaction transaction = null;

        try {
            transaction = entityManager.getTransaction();
            transaction.begin();
            TypedQuery<Document> query = getEntityManager()
                    .createQuery("FROM Document WHERE profile = :profile", Document.class);
            List<Document> resultList = query.setParameter("profile", profile).getResultList();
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
     * Finds a document by name.
     *
     * @param name name
     * @return A list of Document objects.
     */
    public List<Document> findByName(String name) throws RuntimeException {
        EntityManager entityManager = getEntityManager();
        EntityTransaction transaction = null;

        try {
            transaction = entityManager.getTransaction();
            transaction.begin();
            TypedQuery<Document> query = getEntityManager()
                    .createQuery("FROM Document WHERE name = :name ORDER BY name", Document.class);
            List<Document> resultList = query.setParameter("name", name).getResultList();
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
     * {@inheritDoc}
     */
    @Override
    public Boolean isRemoved(EntityManager entityManager, Document document) {
        return document.getId() != null && entityManager.find(Document.class, document.getId()) == null;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public Boolean isTransient(Document document) {
        return document.getId() == null;
    }
}
