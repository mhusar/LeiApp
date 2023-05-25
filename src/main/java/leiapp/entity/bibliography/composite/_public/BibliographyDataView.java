package leiapp.entity.bibliography.composite._public;

import leiapp.ui.label.TitleAttributeLabel;
import org.apache.wicket.Component;
import org.apache.wicket.markup.repeater.Item;
import org.apache.wicket.markup.repeater.data.DataView;
import org.apache.wicket.markup.repeater.data.IDataProvider;
import org.apache.wicket.model.ResourceModel;

/**
 * A data view listing found composite bibliography data entries.
 */
class BibliographyDataView extends DataView<PublicCompositeBibliography> {
    /**
     * Creates a data view.
     *
     * @param dataProvider a data provider
     */
    protected BibliographyDataView(IDataProvider<PublicCompositeBibliography> dataProvider, long itemsPerPage) {
        super("bibliographyDataView", dataProvider, itemsPerPage);
    }

    /**
     * Tags source siglum string.
     *
     * @param sourceSiglum a siglum string
     * @return A property tagged HTML string.
     */
    private String tagSourceSiglum(String sourceSiglum) {
        String pageTitle = getString("SourceSiglum.page");
        String stanzaTitle = getString("SourceSiglum.stanza");
        String varTitle = getString("SourceSiglum.var");
        String verseTitle = getString("SourceSiglum.verse");

        // replace “forbidden” characters
        sourceSiglum = sourceSiglum.replaceAll("&", "&amp;");
        sourceSiglum = sourceSiglum.replaceAll("<", "&lt;");
        sourceSiglum = sourceSiglum.replaceAll(">", "&gt;");

        sourceSiglum = sourceSiglum.replaceAll("&lt;page&gt;(.*?)&lt;/page&gt;",
                String.format("<strong class=\"text-success\" title=\"%s\">$1</strong>", pageTitle));
        sourceSiglum = sourceSiglum.replaceAll("&lt;stanza&gt;(.*?)&lt;/stanza&gt;",
                String.format("<strong class=\"text-primary-emphasis\" title=\"%s\">$1</strong>", stanzaTitle));
        sourceSiglum = sourceSiglum.replaceAll("&lt;var&gt;(.*?)&lt;/var&gt;",
                String.format("<strong class=\"text-secondary\" title=\"%s\">$1</strong>", varTitle));
        sourceSiglum = sourceSiglum.replaceAll("&lt;verse&gt;(.*?)&lt;/verse&gt;",
                String.format("<strong class=\"text-primary\" title=\"%s\">$1</strong>", verseTitle));

        return sourceSiglum;
    }

    /**
     * Populates a row of the data view.
     *
     * @param item row item of the data view
     */
    @Override
    protected void populateItem(Item<PublicCompositeBibliography> item) {
        PublicCompositeBibliography compositeBibliography = item.getModelObject();
        Component parent = BibliographyDataView.this.getParent();
        String typeClassName = compositeBibliography.getType().getClass().getSimpleName();
        String typeString = compositeBibliography.getType().toString();
        ResourceModel typeResourceModel = new ResourceModel(String.format("%s.%s", typeClassName, typeString));
        String sourceSiglum = (compositeBibliography.getSourceSiglumTagged() != null)
                ? tagSourceSiglum(compositeBibliography.getSourceSiglumTagged()) : null;

        item.add(new TitleAttributeLabel("type", typeResourceModel, typeResourceModel.getObject()));
        item.add(new TitleAttributeLabel("datingString", compositeBibliography.getDatingString(),
                compositeBibliography.getDatingString()));
        item.add(new TitleAttributeLabel("siglum", compositeBibliography.getSiglum(),
                compositeBibliography.getSiglum()));
        item.add(new TitleAttributeLabel("sourceSiglum", sourceSiglum, compositeBibliography.getSourceSiglum())
                .setEscapeModelStrings(false));
        item.add(new TitleAttributeLabel("langGeoString", compositeBibliography.getLangGeoString(),
                compositeBibliography.getLangGeoString()));
        item.add(new DescriptionButton(item.getModel(), (DescriptionOffCanvasPanel) parent.get("descriptionPanel")));
    }
}
