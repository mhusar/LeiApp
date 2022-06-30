package leiapp.data.multisort;

import org.apache.wicket.extensions.markup.html.repeater.data.sort.ISortState;
import org.apache.wicket.extensions.markup.html.repeater.data.sort.SortOrder;
import org.apache.wicket.extensions.markup.html.repeater.util.SortParam;
import org.apache.wicket.util.io.IClusterable;

import java.util.ArrayList;
import java.util.List;

/**
 * Implementation of ISortState that can keep track of sort information for multiple properties.
 *
 * @param <T> entity type
 */
public class MultiSortState<T> implements ISortState<T>, IClusterable {
    /**
     * A list of sort params.
     */
    List<SortParam<T>> sortParams = new ArrayList<>();

    /**
     * Return the sort order of a property.
     *
     * @param property a property
     * @return A sort order
     */
    @Override
    public SortOrder getPropertySortOrder(final T property) {
        for (SortParam<T> sortParam : sortParams) {
            if (sortParam.getProperty().equals(property)) {
                if (sortParam.isAscending()) {
                    return SortOrder.ASCENDING;
                } else if (!sortParam.isAscending()) {
                    return SortOrder.DESCENDING;
                }
            }
        }

        return SortOrder.NONE;
    }

    /**
     * Sets the sort order of a property.
     *
     * @param property  a property
     * @param sortOrder a sort order
     */
    @Override
    public void setPropertySortOrder(final T property, final SortOrder sortOrder) {
        for (SortParam<T> sortParam : sortParams) {
            int index = sortParams.indexOf(sortParam);

            if (sortParam.getProperty().equals(property)) {
                if (sortOrder == SortOrder.NONE) {
                    if (property.equals(sortParam.getProperty())) {
                        sortParams.remove(sortParam);
                    }
                } else {
                    sortParam = new SortParam<>(property, sortOrder == SortOrder.ASCENDING);
                    sortParams.set(index, sortParam);
                }
            }
        }
    }

    /**
     * Returns the list of sort params.
     *
     * @return A list of sort params.
     */
    public List<SortParam<T>> getSort() {
        return sortParams;
    }

    /**
     * Sets the list of sort params.
     *
     * @param sortParams a list of sort params
     */
    public void setSort(final List<SortParam<T>> sortParams) {
        this.sortParams = sortParams;
    }
}


