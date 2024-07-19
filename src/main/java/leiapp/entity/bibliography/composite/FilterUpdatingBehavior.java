package leiapp.entity.bibliography.composite;

import leiapp.data.MultiSortableDataProvider;
import leiapp.entity.bibliography.BibliographyOrigin;
import org.apache.wicket.ajax.AjaxRequestTarget;
import org.apache.wicket.ajax.form.AjaxFormComponentUpdatingBehavior;

import java.util.Map;

/**
 * A filter updating behavior for form components.
 */
public class FilterUpdatingBehavior extends AjaxFormComponentUpdatingBehavior {
    /**
     * The data view which is updated.
     */
    private final BibliographyDataView dataView;

    /**
     * Creates a behavior.
     *
     * @param dataView a data view
     */
    public FilterUpdatingBehavior(BibliographyDataView dataView) {
        super("input");
        this.dataView = dataView;
    }

    /**
     * Called on update.
     *
     * @param target target that produces an Ajax response
     */
    @Override
    protected void onUpdate(AjaxRequestTarget target) {
        MultiSortableDataProvider<CompositeBibliography> dataProvider =
                (MultiSortableDataProvider<CompositeBibliography>) dataView.getDataProvider();
        Map<String, Object> filter = dataProvider.getFilter();
        String property = getFormComponent().getId();
        String input = getFormComponent().getInput();

        filter.remove(property);

        if (input != null && input.length() > 0) {
            if (property.equals("origin")) {
                BibliographyOrigin.Origin type = BibliographyOrigin.Origin.valueOf(input);

                if (type != BibliographyOrigin.Origin.NONE) {
                    filter.put(property, BibliographyOrigin.Origin.valueOf(input));
                }
            } else {
                filter.put(property, input);
            }
        }

        dataProvider.setFilter(filter);
        target.add(dataView.getParent());
        onUpdateExternal(target);
    }

    /**
     * Called on update. Overridden in external class.
     *
     * @param target target that produces an Ajax response
     */
    protected void onUpdateExternal(AjaxRequestTarget target) {
    }
}
