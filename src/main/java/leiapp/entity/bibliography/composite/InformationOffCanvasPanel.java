package leiapp.entity.bibliography.composite;

import leiapp.entity.bibliography.BibliographyInformation;
import leiapp.entity.bibliography.BibliographyInformationService;
import leiapp.ui.panel.OffCanvasPanel;
import org.apache.wicket.markup.html.WebMarkupContainer;
import org.apache.wicket.markup.html.basic.MultiLineLabel;

/**
 * A panel for bibliography information.
 */
public class InformationOffCanvasPanel extends OffCanvasPanel<CompositeBibliography> {
    /**
     * Multi-line label with information about datings.
     */
    private final MultiLineLabel datingsLabel;

    /**
     * Multi-line label with information about definitions.
     */
    private final MultiLineLabel definitionsLabel;

    /**
     * Multi-line label with information about lexicography.
     */
    private final MultiLineLabel lexicographyLabel;

    /**
     * Multi-line label with information about localisations.
     */
    private final MultiLineLabel localisationsLabel;

    /**
     * Multi-line label with information about observations.
     */
    private final MultiLineLabel observationsLabel;

    /**
     * Multi-line label with information about other editions.
     */
    private final MultiLineLabel otherEditionsLabel;

    /**
     * Multi-line label with information about phonetics.
     */
    private final MultiLineLabel phoneticsLabel;

    /**
     * Multi-line label with information about siglums.
     */
    private final MultiLineLabel siglumsLabel;

    /**
     * Multi-line label with information about technical details.
     */
    private final MultiLineLabel technicalDetailsLabel;

    /**
     * Multi-line label with information about word classes.
     */
    private final MultiLineLabel wordClassesLabel;

    /**
     * Item wrapping information about datings.
     */
    private final WebMarkupContainer datingsItem;

    /**
     * Item wrapping information about definitions.
     */
    private final WebMarkupContainer definitionsItem;

    /**
     * Item wrapping information about lexicography.
     */
    private final WebMarkupContainer lexicographyItem;

    /**
     * Item wrapping information about localisations.
     */
    private final WebMarkupContainer localisationsItem;

    /**
     * Item wrapping information about observations.
     */
    private final WebMarkupContainer observationsItem;

    /**
     * Item wrapping information about other editions.
     */
    private final WebMarkupContainer otherEditionsItem;

    /**
     * Item wrapping information about phonetics.
     */
    private final WebMarkupContainer phoneticsItem;

    /**
     * Item wrapping information about siglums.
     */
    private final WebMarkupContainer siglumsItem;

    /**
     * Item wrapping information about technical details.
     */
    private final WebMarkupContainer technicalDetailsItem;

    /**
     * Item wrapping information about word classes.
     */
    private final WebMarkupContainer wordClassesItem;

    /**
     * Create an off-canvas panel.
     */
    public InformationOffCanvasPanel() {
        super("informationPanel");

        datingsLabel = new MultiLineLabel("datingsLabel", "");
        datingsItem = new WebMarkupContainer("datingsItem");
        definitionsLabel = new MultiLineLabel("definitionsLabel", "");
        definitionsItem = new WebMarkupContainer("definitionsItem");
        lexicographyLabel = new MultiLineLabel("lexicographyLabel", "");
        lexicographyItem = new WebMarkupContainer("lexicographyItem");
        localisationsLabel = new MultiLineLabel("localisationsLabel", "");
        localisationsItem = new WebMarkupContainer("localisationsItem");
        observationsLabel = new MultiLineLabel("observationsLabel", "");
        observationsItem = new WebMarkupContainer("observationsItem");
        otherEditionsLabel = new MultiLineLabel("otherEditionsLabel", "");
        otherEditionsItem = new WebMarkupContainer("otherEditionsItem");
        phoneticsLabel = new MultiLineLabel("phoneticsLabel", "");
        phoneticsItem = new WebMarkupContainer("phoneticsItem");
        siglumsLabel = new MultiLineLabel("siglumsLabel", "");
        siglumsItem = new WebMarkupContainer("siglumsItem");
        technicalDetailsLabel = new MultiLineLabel("technicalDetailsLabel", "");
        technicalDetailsItem = new WebMarkupContainer("technicalDetailsItem");
        wordClassesLabel = new MultiLineLabel("wordClassesLabel", "");
        wordClassesItem = new WebMarkupContainer("wordClassesItem");

        datingsItem.add(datingsLabel);
        definitionsItem.add(definitionsLabel);
        lexicographyItem.add(lexicographyLabel);
        localisationsItem.add(localisationsLabel);
        observationsItem.add(observationsLabel);
        otherEditionsItem.add(otherEditionsLabel);
        phoneticsItem.add(phoneticsLabel);
        siglumsItem.add(siglumsLabel);
        technicalDetailsItem.add(technicalDetailsLabel);
        wordClassesItem.add(wordClassesLabel);
        getBody().add(datingsItem);
        getBody().add(definitionsItem);
        getBody().add(lexicographyItem);
        getBody().add(localisationsItem);
        getBody().add(observationsItem);
        getBody().add(otherEditionsItem);
        getBody().add(phoneticsItem);
        getBody().add(siglumsItem);
        getBody().add(technicalDetailsItem);
        getBody().add(wordClassesItem);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    protected void updateContent() {
        CompositeBibliography bibliography = (CompositeBibliography) getDefaultModelObject();
        Integer id = bibliography.getBibliographyInformationId();
        BibliographyInformation bibliographyInformation = new BibliographyInformationService().find(id);

        if (bibliographyInformation != null) {
            if (bibliographyInformation.getDatings() != null) {
                datingsItem.setVisible(true);
                datingsLabel.setDefaultModelObject(bibliographyInformation.getDatings());
            } else {
                datingsItem.setVisible(false);
            }

            if (bibliographyInformation.getDefinitions() != null) {
                definitionsItem.setVisible(true);
                definitionsLabel.setDefaultModelObject(bibliographyInformation.getDefinitions());
            } else {
                definitionsItem.setVisible(false);
            }

            if (bibliographyInformation.getLexicography() != null) {
                lexicographyItem.setVisible(true);
                lexicographyLabel.setDefaultModelObject(bibliographyInformation.getLexicography());
            } else {
                lexicographyItem.setVisible(false);
            }

            if (bibliographyInformation.getLocalisations() != null) {
                localisationsItem.setVisible(true);
                localisationsLabel.setDefaultModelObject(bibliographyInformation.getLocalisations());
            } else {
                localisationsItem.setVisible(false);
            }

            if (bibliographyInformation.getObservations() != null) {
                observationsItem.setVisible(true);
                observationsLabel.setDefaultModelObject(bibliographyInformation.getObservations());
            } else {
                observationsItem.setVisible(false);
            }

            if (bibliographyInformation.getOtherEditions() != null) {
                otherEditionsItem.setVisible(true);
                otherEditionsLabel.setDefaultModelObject(bibliographyInformation.getOtherEditions());
            } else {
                otherEditionsItem.setVisible(false);
            }

            if (bibliographyInformation.getPhonetics() != null) {
                phoneticsItem.setVisible(true);
                phoneticsLabel.setDefaultModelObject(bibliographyInformation.getPhonetics());
            } else {
                phoneticsItem.setVisible(false);
            }

            if (bibliographyInformation.getSiglums() != null) {
                siglumsLabel.setVisible(true);
                siglumsLabel.setDefaultModelObject(bibliographyInformation.getSiglums());
            } else {
                siglumsItem.setVisible(false);
            }

            if (bibliographyInformation.getTechnicalDetails() != null) {
                technicalDetailsItem.setVisible(true);
                technicalDetailsLabel.setDefaultModelObject(bibliographyInformation.getTechnicalDetails());
            } else {
                technicalDetailsItem.setVisible(false);
            }

            if (bibliographyInformation.getWordClasses() != null) {
                wordClassesItem.setVisible(true);
                wordClassesLabel.setDefaultModelObject(bibliographyInformation.getWordClasses());
            } else {
                wordClassesItem.setVisible(false);
            }
        }
    }

    /**
     * {@inheritDoc}
     */
    @Override
    protected String getTitleString() {
        return getString("InformationOffCanvasPanel.title");
    }
}
