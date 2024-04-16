package leiapp.entity.xml.attribute;

import leiapp.data.ExceptionHandler;
import leiapp.data.GenericService;
import leiapp.entity.xml.tag.Tag;

import javax.persistence.EntityManager;
import javax.persistence.EntityTransaction;
import javax.persistence.TypedQuery;
import java.util.List;

/**
 * A attribute service for data access.
 */
public class AttributeService extends GenericService<Attribute> {
    /**
     * Parent tag of attributes.
     */
    private final Tag tag;

    /**
     * Creates an attribute service.
     */
    public AttributeService(Tag tag) {
        super(Attribute.class);
        this.tag = tag;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public Boolean isRemoved(EntityManager entityManager, Attribute attribute) {
        return attribute.getId() != null && entityManager.find(Attribute.class, attribute.getId()) == null;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public Boolean isTransient(Attribute attribute) {
        return attribute.getId() == null;
    }

    /**
     * Finds an attribute by name.
     *
     * @param name name
     * @return A list of Attribute objects.
     */
    public List<Attribute> findByName(String name) throws RuntimeException {
        EntityManager entityManager = getEntityManager();
        EntityTransaction transaction = null;

        try {
            transaction = entityManager.getTransaction();
            transaction.begin();
            TypedQuery<Attribute> query = getEntityManager()
                    .createQuery("FROM Attribute WHERE name = :name ORDER BY name", Attribute.class);
            List<Attribute> resultList = query.setParameter("name", name).getResultList();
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
     * Delivers a list with all attributes.
     *
     * @return A list of attributes.
     */
    @Override
    public List<Attribute> getAll() throws RuntimeException {
        EntityManager entityManager = getEntityManager();
        EntityTransaction transaction = null;

        try {
            transaction = entityManager.getTransaction();
            transaction.begin();
            TypedQuery<Attribute> query = entityManager
                    .createQuery("FROM Attribute WHERE tag = :tag", Attribute.class);
            List<Attribute> resultList = query.setParameter("tag", tag).getResultList();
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
