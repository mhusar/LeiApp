package leiapp.entity.bibliography.composite;

import leiapp.ui.label.TitleAttributeLabel;
import org.apache.wicket.Component;
import org.apache.wicket.ajax.AjaxRequestTarget;
import org.apache.wicket.ajax.markup.html.AjaxLink;
import org.apache.wicket.markup.repeater.Item;
import org.apache.wicket.markup.repeater.data.DataView;
import org.apache.wicket.markup.repeater.data.IDataProvider;
import org.apache.wicket.model.IModel;
import org.apache.wicket.model.ResourceModel;

/**
 * A data view listing found composite bibliography data entries.
 */
class BibliographyDataView extends DataView<CompositeBibliography> {
    /**
     * Creates a data view.
     *
     * @param dataProvider a data provider
     * @param itemsPerPage items per page
     */
    protected BibliographyDataView(IDataProvider<CompositeBibliography> dataProvider, long itemsPerPage) {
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
                String.format("<strong class=\"text-info\" title=\"%s\">$1</strong>", varTitle));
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
    protected void populateItem(Item<CompositeBibliography> item) {
        CompositeBibliography compositeBibliography = item.getModelObject();
        Component parent = BibliographyDataView.this.getParent();

        item.add(new SelectButton(item.getModel()) {
            @Override
            void onSelect(AjaxRequestTarget target, IModel<CompositeBibliography> model) {
                BibliographyDataView.this.onSelect(target, this, model);
            }
        });
        String originClassName = compositeBibliography.getOrigin().getClass().getSimpleName();
        String originString = compositeBibliography.getOrigin().toString();
        ResourceModel typeResourceModel = new ResourceModel(String.format("%s.%s", originClassName, originString));
        String sourceSiglum = (compositeBibliography.getSourceSiglumTagged() != null)
                ? tagSourceSiglum(compositeBibliography.getSourceSiglumTagged()) : null;
        String langGeoTitle = "";

        if (compositeBibliography.getLangGeoCode1() != null && compositeBibliography.getLangGeoString() != null) {
            if (compositeBibliography.getLangGeoCode2() != null) {
                langGeoTitle = String.format("%s [%s.%s]", compositeBibliography.getLangGeoString(),
                        compositeBibliography.getLangGeoCode1(), compositeBibliography.getLangGeoCode2());
            } else {
                langGeoTitle = String.format("%s [%s]", compositeBibliography.getLangGeoString(),
                        compositeBibliography.getLangGeoCode1());
            }
        }

        item.add(new TitleAttributeLabel("type", typeResourceModel, typeResourceModel.getObject()));
        item.add(new TitleAttributeLabel("siglum", compositeBibliography.getSiglum(),
                compositeBibliography.getSiglum()));
        item.add(new TitleAttributeLabel("sourceSiglum", sourceSiglum, compositeBibliography.getSourceSiglum())
                .setEscapeModelStrings(false));
        item.add(new TitleAttributeLabel("pageNumbers", compositeBibliography.getPageNumbers(),
                compositeBibliography.getPageNumbers()));
        item.add(new TitleAttributeLabel("datingString", compositeBibliography.getDatingString(),
                compositeBibliography.getDatingString()));
        item.add(new TitleAttributeLabel("langGeoString", compositeBibliography.getLangGeoString(),
                langGeoTitle));
        item.add(new TitleAttributeLabel("stampText", compositeBibliography.getStampText(),
                compositeBibliography.getStampText()));
        item.add(new DescriptionButton(item.getModel(), (DescriptionOffCanvasPanel) parent.get("descriptionPanel")));
        item.add(new InformationButton(item.getModel(), (InformationOffCanvasPanel) parent.get("informationPanel")));
    }

    /**
     * Called when a model is selected.
     *
     * @param target target that produces an Ajax response
     * @param button a select button
     * @param model  the selected model
     */
    protected void onSelect(AjaxRequestTarget target, SelectButton button, IModel<CompositeBibliography> model) {
    }

    /**
     * A select button for bibliography data entries.
     */
    abstract static class SelectButton extends AjaxLink<CompositeBibliography> {
        /**
         * Creates a button.
         *
         * @param model model of selected row
         */
        public SelectButton(IModel<CompositeBibliography> model) {
            super("selectButton", model);
            setOutputMarkupId(true);
        }

        /**
         * Called on click.
         *
         * @param target target that produces an Ajax response
         */
        @Override
        public void onClick(AjaxRequestTarget target) {
            onSelect(target, getModel());
        }

        /**
         * Called when a model is selected.
         *
         * @param target target that produces an Ajax response
         * @param model  the selected model
         */
        abstract void onSelect(AjaxRequestTarget target, IModel<CompositeBibliography> model);
    }
}
