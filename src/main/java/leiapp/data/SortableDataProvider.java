package leiapp.data;

import org.apache.wicket.extensions.markup.html.repeater.data.sort.ISortState;
import org.apache.wicket.extensions.markup.html.repeater.data.sort.ISortStateLocator;
import org.apache.wicket.extensions.markup.html.repeater.util.SingleSortState;
import org.apache.wicket.extensions.markup.html.repeater.util.SortParam;

import javax.persistence.criteria.CriteriaBuilder;
import javax.persistence.criteria.Join;
import javax.persistence.criteria.Order;
import javax.persistence.criteria.Root;
import java.util.List;
import java.util.Map;

/**
 * Provides data for data table views with a single sort state.
 *
 * @param <T> entity type
 */
public class SortableDataProvider<T> extends GenericDataProvider<T> implements ISortStateLocator<String> {
    /**
     * A single sort state.
     */
    private final SingleSortState<String> state = new SingleSortState<>();

    /**
     * Creates a data provider.
     *
     * @param typeClass class type that is provided
     */
    public SortableDataProvider(Class<T> typeClass, SortParam<String> defaultSortParam) {
        super(typeClass);
        setSort(defaultSortParam);
    }

    /**
     * Returns the current sort state
     *
     * @return The current sort state.
     */
    public SortParam<String> getSort() {
        return state.getSort();
    }

    /**
     * Sets the current sort state
     *
     * @param sortParam parameter containing new sorting information
     */
    public void setSort(final SortParam<String> sortParam) {
        state.setSort(sortParam);
    }

    /**
     * Returns a sort state object.
     *
     * @return A sort state object.
     */
    @Override
    public ISortState<String> getSortState() {
        return state;
    }

    /**
     * Returns a list of orders matching sort properties.
     *
     * @param criteriaBuilder constructor for criteria queries
     * @param root            query root referencing entities
     * @param joins           map of joins
     * @return A list of order objects.
     */
    @Override
    protected List<Order> getOrder(CriteriaBuilder criteriaBuilder, Root<T> root, Map<String, Join<?, ?>> joins) {
        String property = getSort().getProperty();
        boolean isAscending = getSort().isAscending();

        return CriteriaUtil.getOrder(criteriaBuilder, root, joins, property, isAscending);
    }
}
