package leiapp.entity.bibliography;

import leiapp.auth.WebSession;
import leiapp.entity.dating.DatingEditPanel;
import leiapp.entity.geography.LangGeoAutoCompletePalette;
import leiapp.ui.panel.FeedbackPanel;
import leiapp.ui.panel.ModalFormPanel;
import org.apache.wicket.ajax.AjaxRequestTarget;
import org.apache.wicket.ajax.markup.html.AjaxLink;
import org.apache.wicket.authorization.Action;
import org.apache.wicket.authroles.authorization.strategies.role.annotations.AuthorizeAction;
import org.apache.wicket.core.util.lang.WicketObjects;
import org.apache.wicket.markup.html.form.Form;
import org.apache.wicket.markup.html.form.TextField;
import org.apache.wicket.model.CompoundPropertyModel;
import org.apache.wicket.model.IModel;
import org.apache.wicket.model.Model;
import org.apache.wicket.model.PropertyModel;

import java.util.ArrayList;
import java.util.List;

/**
 * A panel containing a modal window dialog to edit a dating mapping.
 */
@AuthorizeAction(action = Action.RENDER, roles = {"ADMIN"})
public class DatingMappingEditPanel extends ModalFormPanel<DatingMapping> {
    /**
     * A model of the bibliography entity.
     */
    private IModel<Bibliography> bibliographyModel;

    /**
     * An index panel for dating mappings.
     */
    private final DatingMappingIndexPanel datingMappingIndexPanel;

    /**
     * An auto-complete palette for language geography objects.
     */
    private final LangGeoAutoCompletePalette langGeoAutoCompletePalette;

    /**
     * A backup of the current model object.
     */
    private DatingMapping backupDatingMapping = null;

    /**
     * A feedback panel.
     */
    private final FeedbackPanel feedbackPanel;

    /**
     * Creates a panel.
     *
     * @param datingMappingIndexPanel an index panel for dating mappings
     */
    public DatingMappingEditPanel(DatingMappingIndexPanel datingMappingIndexPanel) {
        super("datingMappingEditPanel");
        this.datingMappingIndexPanel = datingMappingIndexPanel;

        // set initial data
        DatingMapping datingMapping = new DatingMapping();
        datingMapping.setLangGeos(new ArrayList<>());
        getForm().setDefaultModel(new CompoundPropertyModel<>(datingMapping));

        feedbackPanel = new FeedbackPanel();
        TextField<String> datingTextField = new TextField<>("dating.datingString");
        AjaxLink<Void> datingEditLink = new DatingEditLink();
        langGeoAutoCompletePalette = new LangGeoAutoCompletePalette("langGeos",
                new PropertyModel<>(getForm().getDefaultModel(), "langGeos"));

        getForm().add(feedbackPanel);
        getForm().add(datingTextField.setEnabled(false).setOutputMarkupId(true));
        getForm().add(datingEditLink);
        getForm().add(langGeoAutoCompletePalette);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void show(AjaxRequestTarget target, CompoundPropertyModel<DatingMapping> model) {
        backupDatingMapping = WicketObjects.cloneObject(model.getObject());

        getForm().setDefaultModel(model);
        langGeoAutoCompletePalette.setDefaultModel(new PropertyModel<>(model, "langGeos"));
        super.show(target, model);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public String getTitleString() {
        DatingMapping datingMapping = (DatingMapping) getForm().getDefaultModelObject();
        String titleString;

        if (datingMapping == null) { // if no dating mapping is set
            titleString = "";
        } else if (new DatingMappingService().isTransient(datingMapping)) {
            titleString = getString("DatingMappingEditPanel.createTitle");
        } else {
            titleString = getString("DatingMappingEditPanel.editTitle");
        }

        return titleString;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public String getConfirmationString() {
        return getString("Action.save");
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void onCancel(AjaxRequestTarget target) {
        DatingMapping datingMapping = (DatingMapping) getForm().getDefaultModelObject();

        datingMapping.setDating(backupDatingMapping.getDating());
        datingMapping.setLangGeos(backupDatingMapping.getLangGeos());
        WebSession.get().clearFeedbackMessages();
        target.add(feedbackPanel);
    }

    /**
     * Persists or merges a dating mapping.
     *
     * @param target target that produces an Ajax response
     */
    @Override
    public void onConfirm(AjaxRequestTarget target, Form<?> form) {
        DatingMapping datingMapping = (DatingMapping) getForm().getDefaultModelObject();
        DatingMappingService datingMappingService = new DatingMappingService();
        BibliographyDatum bibliographyDatum = (BibliographyDatum) datingMappingIndexPanel.getDefaultModelObject();
        BibliographyDatum mergedBibliographyDatum;
        BibliographyDatumService bibliographyDatumService = new BibliographyDatumService();

        if (datingMappingService.isTransient(datingMapping)) {
            mergedBibliographyDatum = bibliographyDatumService
                    .addDatingMappingAndMerge(bibliographyDatum, datingMapping);
        } else {
            mergedBibliographyDatum = bibliographyDatumService
                    .mergeDatingMappingAndMerge(bibliographyDatum, datingMapping);
        }

        List<BibliographyDatum> bibliographyData = bibliographyModel.getObject().getBibliographyData();
        int index = bibliographyData.indexOf(bibliographyDatum);

        if (index != -1) {
            bibliographyData.set(index, mergedBibliographyDatum);
        }

        datingMappingIndexPanel.setDefaultModelObject(mergedBibliographyDatum);
        target.add(datingMappingIndexPanel.get("offCanvasPanel:body:container"));
        target.add(feedbackPanel);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    protected void onError(AjaxRequestTarget target, Form<?> form) {
        target.add(feedbackPanel);
    }

    public void setBibliographyModel(IModel<Bibliography> bibliographyModel) {
        this.bibliographyModel = bibliographyModel;
    }

    /**
     * Creates a link which opens a DatingEditPanel.
     */
    private class DatingEditLink extends AjaxLink<Void> {
        /**
         * Creates a link.
         */
        public DatingEditLink() {
            super("datingEditLink");
        }

        /**
         * Called on click.
         *
         * @param target target that produces an Ajax response
         */
        @Override
        public void onClick(AjaxRequestTarget target) {
            DatingEditPanel datingEditPanel = (DatingEditPanel) getPage().get("datingEditPanel3");
            DatingMapping datingMapping = (DatingMapping) getForm().getDefaultModelObject();

            DatingMappingEditPanel.this.hide(target);
            datingEditPanel.setDatingMappingModel(Model.of(datingMapping));
            datingEditPanel.show(target, new CompoundPropertyModel<>(datingMapping.getDating()));
        }
    }
}