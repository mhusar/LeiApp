package leiapp.entity.bibliography.composite;

import leiapp.data.MultiSortableDataProvider;
import org.apache.wicket.extensions.markup.html.repeater.util.SortParam;

import java.util.List;

/**
 * A data provider for composite bibliography objects.
 */
class BibliographyDataProvider extends MultiSortableDataProvider<CompositeBibliography> {
    /**
     * Creates a data provider.
     *
     * @param defaultSortParams default sort params.
     */
    public BibliographyDataProvider(List<SortParam<String>> defaultSortParams) {
        super(CompositeBibliography.class, defaultSortParams);
    }
}
