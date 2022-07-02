package leiapp.ui.table.multisort;

import org.apache.wicket.util.io.IClusterable;

/**
 * Locator interface for ISortState implementations.
 *
 * @param <T> entity type
 */
public interface IMultiSortStateLocator<T> extends IClusterable {
    /**
     * Returns a multi sort state.
     *
     * @return A MultiSortState object.
     */
    MultiSortState<T> getSortState();
}
