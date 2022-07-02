package leiapp.data.multisort;

import leiapp.ui.page.EmptyBasePage;
import leiapp.ui.table.multisort.MultiSortableDataTable;
import org.apache.wicket.ajax.AjaxEventBehavior;
import org.apache.wicket.ajax.AjaxRequestTarget;
import org.apache.wicket.ajax.attributes.AjaxRequestAttributes;
import org.apache.wicket.extensions.markup.html.repeater.data.sort.SortOrder;
import org.apache.wicket.markup.html.link.Link;

/**
 * A component that represents a sort header.
 *
 * @param <S> order entity type
 */
public class MultiOrderByLink<S> extends Link<Void> {
    /**
     * A sort property.
     */
    private final S property;

    /**
     * A state locator.
     */
    private final IMultiSortStateLocator<S> stateLocator;

    /**
     * Creates a link.
     *
     * @param id           ID of the link
     * @param property     sort property
     * @param stateLocator a state locator
     */
    public MultiOrderByLink(final String id, final S property, final IMultiSortStateLocator<S> stateLocator) {
        super(id);
        this.property = property;
        this.stateLocator = stateLocator;
    }

    /**
     * Called on initialize.
     */
    @Override
    protected void onInitialize() {
        super.onInitialize();
        add(newOnClickBehavior());
    }

    /**
     * Creates a new click behavior to prevent default behavior (control + click opens a new tab).
     *
     * @return A click behavior.
     */
    protected AjaxEventBehavior newOnClickBehavior() {
        return new AjaxEventBehavior("click") {
            @Override
            protected void onEvent(final AjaxRequestTarget target) {
                MultiOrderByLink.this.onClick();
                MultiOrderByLink.this.onSortChanged(target);
            }

            @Override
            protected void updateAjaxAttributes(AjaxRequestAttributes attributes) {
                super.updateAjaxAttributes(attributes);
                attributes.setPreventDefault(true);
            }
        };
    }

    /**
     * Computes the next sort order.
     *
     * @param sortOrder sort order
     * @param controlPressed control pressed state
     * @return The next sort order.
     */
    protected SortOrder nextSortOrder(final SortOrder sortOrder, final boolean controlPressed) {
        if (sortOrder == SortOrder.NONE) {
            return SortOrder.ASCENDING;
        } else if (sortOrder == SortOrder.ASCENDING) {
            return SortOrder.DESCENDING;
        } else { // sortOrder == SortOrder.DESCENDING
            if (controlPressed) {
                return SortOrder.NONE;
            } else {
                return SortOrder.ASCENDING;
            }
        }
    }

    /**
     * Called on click.
     */
    @Override
    public void onClick() {
        EmptyBasePage page = (EmptyBasePage) getPage();

        sort(page.isControlPressed());
        onSortChanged();
    }

    /**
     * Called when the sort order changed.
     */
    protected void onSortChanged() {
    }

    /**
     * Called when the sort order changed.
     *
     * @param target target that produces an Ajax response
     */
    protected void onSortChanged(AjaxRequestTarget target) {
        target.add(findParent(MultiSortableDataTable.class));
    }

    /**
     * Creates a link with next sort order.
     *
     * @param controlPressed control pressed state
     * @return A link.
     */
    public final MultiOrderByLink<S> sort(final boolean controlPressed) {
        if (isVersioned()) {
            addStateChange();
        }

        MultiSortState<S> state = stateLocator.getSortState();
        SortOrder order = state.getPropertySortOrder(property);

        if (controlPressed) {
            state.setPropertySortOrder(property, nextSortOrder(order, true));
        } else {
            state.clear();
            state.setPropertySortOrder(property, nextSortOrder(order, false));
        }

        return this;
    }
}
