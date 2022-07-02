package leiapp.ui.table.multisort;

import leiapp.data.multisort.IMultiSortStateLocator;
import org.apache.wicket.AttributeModifier;
import org.apache.wicket.Component;
import org.apache.wicket.behavior.Behavior;
import org.apache.wicket.extensions.markup.html.repeater.data.table.AbstractToolbar;
import org.apache.wicket.extensions.markup.html.repeater.data.table.DataTable;
import org.apache.wicket.extensions.markup.html.repeater.data.table.IColumn;
import org.apache.wicket.extensions.markup.html.repeater.data.table.IStyledColumn;
import org.apache.wicket.markup.ComponentTag;
import org.apache.wicket.markup.html.WebMarkupContainer;
import org.apache.wicket.markup.repeater.Item;
import org.apache.wicket.markup.repeater.RefreshingView;
import org.apache.wicket.model.IModel;
import org.apache.wicket.model.Model;
import org.apache.wicket.util.string.Strings;

import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

/**
 * A multi-sort headers toolbar.
 *
 * @param <S> sort entity type
 */
public class MultiSortHeadersToolbar<S> extends AbstractToolbar {
    /**
     * Creates a multi-sort headers toolbar.
     *
     * @param <T>          the column data type
     * @param table        data table this toolbar will be attached to
     * @param stateLocator locator for the ISortState implementation used by sortable headers
     */
    public <T> MultiSortHeadersToolbar(final DataTable<T, S> table, final IMultiSortStateLocator<S> stateLocator) {
        super(table);

        RefreshingView<IColumn<T, S>> headers = new RefreshingView<>("headers") {
            /**
             * Returns an iterator for all item models.
             *
             * @return Iterator for item models.
             */
            @Override
            protected Iterator<IModel<IColumn<T, S>>> getItemModels() {
                List<IModel<IColumn<T, S>>> columnsModels = new LinkedList<>();

                for (IColumn<T, S> column : table.getColumns()) {
                    columnsModels.add(Model.of(column));
                }

                return columnsModels.iterator();
            }

            /**
             * Populates a list item.
             *
             * @param item a list item
             */
            @Override
            protected void populateItem(Item<IColumn<T, S>> item) {
                final IColumn<T, S> column = item.getModelObject();

                WebMarkupContainer header;

                if (column.isSortable()) {
                    header = newSortableHeader(column.getSortProperty(), stateLocator);
                } else {
                    header = new WebMarkupContainer("header");
                }

                if (column instanceof IStyledColumn) {
                    CssAttributeBehavior cssAttributeBehavior = new CssAttributeBehavior() {
                        @Override
                        protected String getCssClass() {
                            return ((IStyledColumn<?, S>) column).getCssClass();
                        }
                    };

                    header.add(cssAttributeBehavior);
                }

                if (column.getHeaderColspan() > 1) {
                    header.add(AttributeModifier.replace("colspan", column.getHeaderColspan()));
                    header.add(AttributeModifier.replace("scope", "colgroup"));
                } else {
                    header.add(AttributeModifier.replace("scope", "col"));
                }

                if (column.getHeaderRowspan() > 1) {
                    header.add(AttributeModifier.replace("rowspan", column.getHeaderRowspan()));
                }

                item.add(header);
                item.setRenderBodyOnly(true);
                header.add(column.getHeader("label"));
            }
        };

        add(headers);
    }

    /**
     * Factory method for sortable header components.
     *
     * @param property property this header represents
     * @param locator  sort state locator
     * @return A header component.
     */
    protected WebMarkupContainer newSortableHeader(final S property, final IMultiSortStateLocator<S> locator) {
        return new MultiSortOrderByBorder<>("header", property, locator) {
            @Override
            protected void onSortChanged() {
                getTable().setCurrentPage(0);
            }
        };
    }

    /**
     * A behavior for class attributes.
     */
    static abstract class CssAttributeBehavior extends Behavior {
        /**
         * Returns a CSS class.
         *
         * @return A CSS class string.
         */
        protected abstract String getCssClass();

        /**
         * Called on component tag.
         *
         * @param component a component
         * @param tag tag of component
         */
        @Override
        public void onComponentTag(final Component component, final ComponentTag tag) {
            String className = getCssClass();

            if (!Strings.isEmpty(className)) {
                tag.append("class", className, " ");
            }
        }
    }
}
