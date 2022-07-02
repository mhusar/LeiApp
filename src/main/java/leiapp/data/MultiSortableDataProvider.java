package leiapp.data;

import leiapp.ui.table.multisort.IMultiSortStateLocator;
import leiapp.ui.table.multisort.MultiSortState;
import org.apache.wicket.extensions.markup.html.repeater.util.SortParam;

import javax.persistence.criteria.CriteriaBuilder;
import javax.persistence.criteria.Join;
import javax.persistence.criteria.Order;
import javax.persistence.criteria.Root;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/**
 * Provides data for data table views with a single sort state.
 *
 * @param <T> entity type
 */
public class MultiSortableDataProvider<T> extends GenericDataProvider<T> implements IMultiSortStateLocator<String> {
    /**
     * A single sort state.
     */
    private final MultiSortState<String> state = new MultiSortState<>();

    /**
     * Creates a data provider.
     *
     * @param typeClass class type that is provided
     */
    public MultiSortableDataProvider(Class<T> typeClass, List<SortParam<String>> defaultSortParams) {
        super(typeClass);
        state.setSort(defaultSortParams);
    }

    /**
     * Returns the current sort state
     *
     * @return The current sort state.
     */
    public List<SortParam<String>> getSort() {
        return state.getSort();
    }

    /**
     * Sets the current sort state
     *
     * @param sortParams parameters containing new sorting information
     */
    public void setSort(final List<SortParam<String>> sortParams) {
        state.setSort(sortParams);
    }

    /**
     * Returns the current sort state.
     *
     * @return A sort state.
     */
    @Override
    public MultiSortState<String> getSortState() {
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
        List<Order> orders = new ArrayList<>();

        for (SortParam<String> sortParam : getSort()) {
            String property = sortParam.getProperty();
            boolean isAscending = sortParam.isAscending();

            orders.addAll(CriteriaUtil.getOrder(criteriaBuilder, root, joins, property, isAscending));
        }

        return orders;
    }
}
