package leiapp.entity.bibliography.composite.public2;

import leiapp.entity.bibliography.BibliographyType;
import leiapp.ui.label.MultiLineTitleAttributeLabel;
import leiapp.ui.label.TitleAttributeLabel;
import org.apache.wicket.markup.repeater.Item;
import org.apache.wicket.markup.repeater.data.DataView;
import org.apache.wicket.markup.repeater.data.IDataProvider;
import org.apache.wicket.model.Model;

/**
 * A data view listing found composite bibliography data entries.
 */
class PublicBibliographyDataView extends DataView<PublicCompositeBibliography2> {
    /**
     * Creates a data view.
     *
     * @param dataProvider a data provider
     */
    protected PublicBibliographyDataView(IDataProvider<PublicCompositeBibliography2> dataProvider, long itemsPerPage) {
        super("bibliographyDataView", dataProvider, itemsPerPage);
    }

    /**
     * Populates a row of the data view.
     *
     * @param item row item of the data view
     */
    @Override
    protected void populateItem(Item<PublicCompositeBibliography2> item) {
        PublicCompositeBibliography2 compositeBibliography = item.getModelObject();
        String datingString = (compositeBibliography.getSiglumDated()) ? compositeBibliography.getDatingString() : null;

        item.add(new TitleAttributeLabel("siglum", compositeBibliography.getSiglum(),
                compositeBibliography.getSiglum()));
        item.add(new MultiLineTitleAttributeLabel("description", Model.of(compositeBibliography.getDescription()),
                compositeBibliography.getDescription()));
        item.add(new MultiLineTitleAttributeLabel("datingString", Model.of(datingString), datingString));
        item.add(new MultiLineTitleAttributeLabel("langGeoString", Model.of(compositeBibliography.getLangGeoString()),
                compositeBibliography.getLangGeoString()));
    }
}
