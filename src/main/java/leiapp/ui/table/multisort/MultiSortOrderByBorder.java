package leiapp.ui.table.multisort;

import org.apache.wicket.core.util.string.CssUtils;
import org.apache.wicket.extensions.markup.html.repeater.data.sort.ISortState;
import org.apache.wicket.extensions.markup.html.repeater.data.sort.OrderByLink;
import org.apache.wicket.extensions.markup.html.repeater.data.sort.SortOrder;
import org.apache.wicket.markup.ComponentTag;
import org.apache.wicket.markup.html.border.Border;
import org.apache.wicket.util.string.Strings;

/**
 * An order-by border.
 *
 * @param <S> sort entity type
 */
public class MultiSortOrderByBorder<S> extends Border {
    /**
     * Ascending CSS class key.
     */
    public static final String SORT_ASCENDING_CSS_CLASS_KEY = CssUtils.key(OrderByLink.class, "ascending");

    /**
     * Descending CSS class key.
     */
    public static final String SORT_DESCENDING_CSS_CLASS_KEY = CssUtils.key(OrderByLink.class, "descending");

    /**
     * None CSS class key.
     */
    public static final String SORT_NONE_CSS_CLASS_KEY = CssUtils.key(OrderByLink.class, "none");

    /**
     * A state locator.
     */
    private final IMultiSortStateLocator<S> stateLocator;

    /**
     * The sort property.
     */
    private final S property;

    /**
     * Creates an order-by border.
     *
     * @param id           ID of the border
     * @param property     sort property
     * @param stateLocator state locator
     */
    public MultiSortOrderByBorder(final String id, final S property, final IMultiSortStateLocator<S> stateLocator) {
        super(id);

        this.stateLocator = stateLocator;
        this.property = property;

        MultiOrderByLink<S> link = newMultiOrderByLink(property, stateLocator);
        addToBorder(link);
    }

    /**
     * create new sort order toggling link
     *
     * @param property     sort property
     * @param stateLocator sort state locator
     * @return link
     */
    protected MultiOrderByLink<S> newMultiOrderByLink(final S property, final IMultiSortStateLocator<S> stateLocator) {
        return new MultiOrderByLink<>("orderByLink", property, stateLocator) {
            @Override
            protected void onSortChanged() {
                MultiSortOrderByBorder.this.onSortChanged();
            }
        };
    }

    /**
     * This method is a hook for subclasses to perform an action after sort has changed.
     */
    protected void onSortChanged() {
    }

    /**
     * Called on component tag.
     *
     * @param tag a component tag
     */
    @Override
    public void onComponentTag(final ComponentTag tag) {
        super.onComponentTag(tag);

        final ISortState<S> sortState = stateLocator.getSortState();
        SortOrder dir = sortState.getPropertySortOrder(property);
        String cssClass;

        if (dir == SortOrder.ASCENDING) {
            cssClass = getString(SORT_ASCENDING_CSS_CLASS_KEY);
        } else if (dir == SortOrder.DESCENDING) {
            cssClass = getString(SORT_DESCENDING_CSS_CLASS_KEY);
        } else {
            cssClass = getString(SORT_NONE_CSS_CLASS_KEY);
        }

        if (!Strings.isEmpty(cssClass)) {
            tag.append("class", cssClass, " ");
        }
    }
}
