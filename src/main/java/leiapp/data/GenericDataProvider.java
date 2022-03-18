package leiapp.data;

import org.apache.wicket.extensions.markup.html.repeater.data.table.filter.IFilterStateLocator;
import org.apache.wicket.extensions.markup.html.repeater.util.SortParam;
import org.apache.wicket.extensions.markup.html.repeater.util.SortableDataProvider;
import org.apache.wicket.model.IModel;

import javax.persistence.EntityManager;
import javax.persistence.EntityTransaction;
import javax.persistence.TypedQuery;
import javax.persistence.criteria.*;
import java.util.*;

/**
 * Provides data for data table views.
 *
 * @param <T> data type that is provided
 */
public class GenericDataProvider<T> extends SortableDataProvider<T, String> implements IFilterStateLocator<T> {
    /**
     * The data type that is provided.
     */
    private final Class<T> typeClass;

    /**
     * Defines the default sort order.
     */
    private final SortParam<String> defaultSortParam;

    /**
     * The state defined by a filter form.
     */
    private T state;

    /**
     * The state defined by a string filter.
     */
    private String filter;

    /**
     * The state defined by a filter property.
     */
    private String property;

    /**
     * Creates a data provider.
     *
     * @param typeClass        class type that is provided
     * @param defaultSortParam default sort param
     */
    public GenericDataProvider(Class<T> typeClass, SortParam<String> defaultSortParam) {
        this.typeClass = typeClass;
        this.defaultSortParam = defaultSortParam;
    }

    /**
     * Creates an entity manager.
     *
     * @return An entity manager.
     */
    public EntityManager getEntityManager() {
        return EntityManagerListener.createEntityManager();
    }

    /**
     * Returns an iterator for a subset of total data.
     *
     * @param first first row of data
     * @param count minimum number of rows retrieved
     * @return Iterator capable of iterating over row data.
     */
    @Override
    public Iterator<T> iterator(long first, long count) {
        EntityManager entityManager = getEntityManager();
        CriteriaBuilder criteriaBuilder = entityManager.getCriteriaBuilder();
        CriteriaQuery<T> criteriaQuery = criteriaBuilder.createQuery(typeClass);
        Root<T> root = criteriaQuery.from(typeClass);
        EntityTransaction transaction = entityManager.getTransaction();

        if (getSort() == null) {
            setSort(defaultSortParam);
        }

        Selection<T> selection = getSelection(root);
        Map<String, Join<?, ?>> joins = CriteriaHelper.getJoins(root, typeClass);
        Expression<Boolean> restriction = getRestriction(criteriaBuilder, root, joins);
        List<Order> orderList = getOrder(criteriaBuilder, root, joins);
        TypedQuery<T> typedQuery;

        if (restriction == null) {
            typedQuery = entityManager.createQuery(criteriaQuery.select(selection).orderBy(orderList))
                    .setFirstResult((int) first).setMaxResults((int) count);
        } else {
            typedQuery = entityManager.createQuery(criteriaQuery.select(selection).where(restriction)
                    .orderBy(orderList)).setFirstResult((int) first).setMaxResults((int) count);
        }

        try {
            transaction.begin();
            Iterator<T> iterator = typedQuery.getResultList().iterator();
            transaction.commit();
            return iterator;
        } catch (RuntimeException e) {
            e.printStackTrace();

            if (transaction != null && transaction.isActive()) {
                transaction.rollback();
            }

            throw e;
        } finally {
            entityManager.close();
        }
    }

    /**
     * Wraps objects retrieved from an iterator as models.
     *
     * @param object object that needs to be wrapped
     * @return The model representation of an object.
     */
    @Override
    public IModel<T> model(T object) {
        return new IModel<>() {
            /**
             * Returns the model object.
             *
             * @return The model object.
             */
            public T getObject() {
                return object;
            }
        };
    }

    /**
     * Returns the total number of items in the collection represented by the DataProvider.
     *
     * @return Total number of items.
     */
    @Override
    public long size() {
        EntityManager entityManager = getEntityManager();
        CriteriaBuilder criteriaBuilder = entityManager.getCriteriaBuilder();
        CriteriaQuery<Long> criteriaQuery = criteriaBuilder.createQuery(Long.class);
        Root<T> root = criteriaQuery.from(typeClass);
        EntityTransaction transaction = entityManager.getTransaction();

        if (getSort() == null) {
            setSort(defaultSortParam);
        }

        Map<String, Join<?, ?>> joins = CriteriaHelper.getJoins(root, typeClass);
        Expression<Boolean> restriction = getRestriction(criteriaBuilder, root, joins);
        criteriaQuery.select(criteriaBuilder.count(criteriaQuery.from(typeClass)));

        if (restriction != null) {
            criteriaQuery.where(restriction);
        }

        try {
            transaction.begin();
            Long size = entityManager.createQuery(criteriaQuery).getSingleResult();
            transaction.commit();
            return size;
        } catch (RuntimeException e) {
            e.printStackTrace();

            if (transaction != null && transaction.isActive()) {
                transaction.rollback();
            }

            throw e;
        } finally {
            entityManager.close();
        }
    }

    /**
     * Returns the state defined by a filter form.
     *
     * @return A state object.
     */
    @Override
    public T getFilterState() {
        return state;
    }

    /**
     * Sets the state defined by a filter form.
     *
     * @param state state object
     */
    @Override
    public void setFilterState(T state) {
        this.state = state;
    }

    /**
     * Returns automatically created restrictions for a filter string.
     *
     * @param criteriaBuilder constructor for criteria queries
     * @param root            query root referencing entities
     * @return An expression of type boolean, or null.
     */
    private Expression<Boolean> getFilterStringRestriction(CriteriaBuilder criteriaBuilder, Root<T> root,
                                                           Map<String, Join<?, ?>> joins) {
        if (filter != null) {
            return CriteriaHelper.getFilterStringRestriction(criteriaBuilder, root, joins, filter, property, typeClass);
        }

        return null;
    }

    /**
     * Updates the string filter and filter property of the DataProvider.
     *
     * @param filter   string filter
     * @param property filter property
     */
    public void updateFilter(String filter, String property) {
        this.filter = filter;
        this.property = property;
        this.state = null;
    }

    /**
     * Return the selection for criteria queries.
     *
     * @param root query root referencing entities
     * @return A selection.
     */
    private Selection<T> getSelection(Root<T> root) {
        return root;
    }

    /**
     * Returns filter string or filter state restrictions.
     *
     * @param criteriaBuilder constructor for criteria queries
     * @param root            query root referencing entities
     * @return An expression of type boolean, or null.
     */
    private Expression<Boolean> getRestriction(CriteriaBuilder criteriaBuilder, Root<T> root,
                                               Map<String, Join<?, ?>> joins) {
        return getFilterStringRestriction(criteriaBuilder, root, joins);
    }

    /**
     * Returns a list of orders matching sort properties.
     *
     * @param criteriaBuilder constructor for criteria queries
     * @param root            query root referencing entities
     * @param joins           map of joins
     * @return A list of order objects.
     */
    private List<Order> getOrder(CriteriaBuilder criteriaBuilder, Root<T> root, Map<String, Join<?, ?>> joins) {
        String property = getSort().getProperty();

        return CriteriaHelper.getOrder(criteriaBuilder, root, joins, property, getSort().isAscending(), typeClass);
    }
}
