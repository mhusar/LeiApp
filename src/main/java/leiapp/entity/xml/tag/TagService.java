package leiapp.entity.xml.tag;

import leiapp.data.ExceptionHandler;
import leiapp.data.GenericService;
import leiapp.entity.xml.document.Document;

import javax.persistence.EntityManager;
import javax.persistence.EntityTransaction;
import javax.persistence.TypedQuery;
import java.util.List;

/**
 * A tag service for data access.
 */
public class TagService extends GenericService<Tag> {
    /**
     * Parent document of tags.
     */
    private final Document document;

    /**
     * Creates a tag service.
     */
    public TagService(Document document) {
        super(Tag.class);
        this.document = document;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public Boolean isRemoved(EntityManager entityManager, Tag tag) {
        return tag.getId() != null && entityManager.find(Tag.class, tag.getId()) == null;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public Boolean isTransient(Tag tag) {
        return tag.getId() == null;
    }

    /**
     * Finds a tag by name.
     *
     * @param name name
     * @return A list of Tag objects.
     */
    public List<Tag> findByName(String name) throws RuntimeException {
        EntityManager entityManager = getEntityManager();
        EntityTransaction transaction = null;

        try {
            transaction = entityManager.getTransaction();
            transaction.begin();
            TypedQuery<Tag> query = getEntityManager()
                    .createQuery("FROM Tag WHERE name = :name ORDER BY name", Tag.class);
            List<Tag> resultList = query.setParameter("name", name).getResultList();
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
     * Delivers a list with all tags.
     *
     * @return A list of tags.
     */
    @Override
    public List<Tag> getAll() throws RuntimeException {
        EntityManager entityManager = getEntityManager();
        EntityTransaction transaction = null;

        try {
            transaction = entityManager.getTransaction();
            transaction.begin();
            TypedQuery<Tag> query = entityManager.createQuery("FROM Tag WHERE document = :document", Tag.class);
            List<Tag> resultList = query.setParameter("document", document).getResultList();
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
}
