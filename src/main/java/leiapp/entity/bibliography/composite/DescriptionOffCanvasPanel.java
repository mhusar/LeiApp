package leiapp.entity.bibliography.composite;

import leiapp.ui.panel.OffCanvasPanel;
import org.apache.wicket.markup.html.basic.MultiLineLabel;

/**
 * A panel for bibliography descriptions.
 */
public class DescriptionOffCanvasPanel extends OffCanvasPanel<CompositeBibliography> {
    /**
     * Multi-line description label.
     */
    private final MultiLineLabel descriptionLabel;

    /**
     * Create an off-canvas panel.
     */
    public DescriptionOffCanvasPanel() {
        super("descriptionPanel");

        descriptionLabel = new MultiLineLabel("description", "");
        getBody().add(descriptionLabel);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    protected void updateContent() {
        CompositeBibliography bibliography = (CompositeBibliography) getDefaultModelObject();
        descriptionLabel.setDefaultModelObject(bibliography.getDescription());
    }

    /**
     * {@inheritDoc}
     */
    @Override
    protected String getTitleString() {
        return getString("DescriptionOffCanvasPanel.title");
    }
}
