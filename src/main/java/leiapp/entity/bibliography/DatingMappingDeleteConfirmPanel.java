package leiapp.entity.bibliography;

import leiapp.ui.panel.ModalMessagePanel;
import org.apache.wicket.ajax.AjaxRequestTarget;
import org.apache.wicket.authorization.Action;
import org.apache.wicket.authroles.authorization.strategies.role.annotations.AuthorizeAction;
import org.apache.wicket.model.StringResourceModel;

/**
 * A panel containing a modal window dialog asking if a dating mapping shall be deleted.
 */
@AuthorizeAction(action = Action.RENDER, roles = {"ADMIN"})
public class DatingMappingDeleteConfirmPanel extends ModalMessagePanel {
    /**
     * A panel displaying dating mappings of a bibliography datum.
     */
    private final DatingMappingIndexPanel datingMappingIndexPanel;

    /**
     * Creates a panel.
     *
     * @param datingMappingIndexPanel a panel displaying dating mappings of a bibliography datum
     */
    public DatingMappingDeleteConfirmPanel(DatingMappingIndexPanel datingMappingIndexPanel) {
        super("datingMappingDeleteConfirmPanel", DialogType.YES_NO);
        this.datingMappingIndexPanel = datingMappingIndexPanel;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public String getTitleString() {
        return getString("DatingMappingDeleteConfirmPanel.title");
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public StringResourceModel getMessageModel() {
        DatingMapping datingMapping = (DatingMapping) getDefaultModelObject();
        String datingStringParameter = String.format("<b>%s</b>", datingMapping.getDating().getDatingString());

        return new StringResourceModel("DatingMappingDeleteConfirmPanel.message", this, getDefaultModel())
                .setParameters(datingStringParameter);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public String getConfirmationString() {
        return getString("Action.delete");
    }

    /**
     * Does nothing.
     */
    @Override
    public void onCancel() {
    }

    /**
     * Removes the article of the default model.
     *
     * @param target target that produces an Ajax response
     */
    @Override
    @SuppressWarnings("unused")
    public void onConfirm(AjaxRequestTarget target) {
        BibliographyDatum bibliographyDatum = (BibliographyDatum) datingMappingIndexPanel.getDefaultModelObject();
        DatingMapping datingMapping = (DatingMapping) getDefaultModelObject();

        new BibliographyDatumService().removeDatingMappingAndMerge(bibliographyDatum, datingMapping);
        target.add(datingMappingIndexPanel.get("offCanvasPanel:body:container"));
    }
}
