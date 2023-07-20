package leiapp.entity.bibliography.composite._public2;

import leiapp.data.MultiSortableDataProvider;
import org.apache.wicket.extensions.markup.html.repeater.util.SortParam;

import java.util.List;

/**
 * A data provider for composite bibliography objects.
 */
class PublicBibliographyDataProvider extends MultiSortableDataProvider<PublicCompositeBibliography> {
    /**
     * Creates a data provider.
     *
     * @param defaultSortParams default sort params.
     */
    public PublicBibliographyDataProvider(List<SortParam<String>> defaultSortParams) {
        super(PublicCompositeBibliography.class, defaultSortParams);
    }
}
