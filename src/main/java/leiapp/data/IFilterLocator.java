package leiapp.data;

import org.apache.wicket.util.io.IClusterable;

import java.util.Map;

/**
 * Locator that locates the object that represents the state of the filter.
 */
public interface IFilterLocator extends IClusterable {
    /**
     * Returns a map of filters.
     *
     * @return  A map of filters.
     */
    Map<String, Object> getFilter();

    /**
     * Sets a map of filters.
     *
     * @param filter a map of filters
     */
    void setFilter(Map<String, Object> filter);
}
