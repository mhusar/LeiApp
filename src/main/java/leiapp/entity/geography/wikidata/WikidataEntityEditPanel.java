package leiapp.entity.geography.wikidata;

import leiapp.auth.WebSession;
import leiapp.entity.geography.LangGeoService;
import leiapp.ui.panel.FeedbackPanel;
import leiapp.ui.panel.ModalFormPanel;
import leiapp.ui.table.GenericDataTable;
import org.apache.wicket.ajax.AjaxRequestTarget;
import org.apache.wicket.authorization.Action;
import org.apache.wicket.authroles.authorization.strategies.role.annotations.AuthorizeAction;
import org.apache.wicket.markup.html.WebMarkupContainer;
import org.apache.wicket.markup.html.form.DropDownChoice;
import org.apache.wicket.markup.html.form.EnumChoiceRenderer;
import org.apache.wicket.markup.html.form.Form;
import org.apache.wicket.markup.html.form.RequiredTextField;

import java.util.ArrayList;
import java.util.Arrays;

/**
 * A panel containing a modal window dialog to edit an Wikidata entity.
 */
@AuthorizeAction(action = Action.RENDER, roles = {"SIGNED_IN"})
public class WikidataEntityEditPanel extends ModalFormPanel<WikidataEntity> {
    /**
     * A data table.
     */
    private final GenericDataTable<WikidataEntity> dataTable;

    /**
     * A container with data table controls.
     */
    private final WebMarkupContainer container;

    /**
     * A feedback panel.
     */
    private final FeedbackPanel feedbackPanel;

    /**
     * Creates a panel.
     *
     * @param dataTable data table that is refreshed
     * @param container a container with data table controls.
     */
    public WikidataEntityEditPanel(GenericDataTable<WikidataEntity> dataTable, WebMarkupContainer container) {
        super("wikidataEntityEditPanel");
        this.dataTable = dataTable;
        this.container = container;
        feedbackPanel = new FeedbackPanel();
        DropDownChoice<WikidataClass.Class> wikidataClassChoice = new DropDownChoice<>("wikidataClass",
                new ArrayList<>(Arrays.asList(WikidataClass.Class.values())),
                new EnumChoiceRenderer<>());

        getForm().add(feedbackPanel);
        getForm().add(new RequiredTextField<>("qid"));
        getForm().add(new RequiredTextField<>("label"));
        getForm().add(wikidataClassChoice);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public String getTitleString() {
        WikidataEntity wikidataEntity = (WikidataEntity) getForm().getDefaultModelObject();
        String titleString;

        if (wikidataEntity == null) {
            titleString = getString("WikidataEntityEditPanel.createTitle");
        } else {
            if (new WikidataEntityService().isTransient(wikidataEntity)) {
                titleString = getString("WikidataEntityEditPanel.createTitle");
            } else {
                titleString = getString("WikidataEntityEditPanel.editTitle");
            }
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
        WebSession.get().clearFeedbackMessages();
        target.add(feedbackPanel);
    }

    /**
     * Persists or merges the Wikidata entity of the parent language geography object.
     *
     * @param target target that produces an Ajax response
     */
    @Override
    @SuppressWarnings("unused")
    public void onConfirm(AjaxRequestTarget target, Form<?> form) {
        WikidataEntityService wikidataEntityService = new WikidataEntityService();
        WikidataEntity wikidataEntity = (WikidataEntity) getForm().getDefaultModelObject();

        if (wikidataEntityService.isTransient(wikidataEntity)) {
            new LangGeoService().merge(wikidataEntity.getLangGeo());
        } else {
            wikidataEntityService.merge(wikidataEntity);
        }

        if (dataTable != null) {
            target.add(dataTable);
        }

        if (container != null) {
            target.add(container);
        }

        target.add(feedbackPanel);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    protected void onError(AjaxRequestTarget target, Form<?> form) {
        target.add(feedbackPanel);
    }
}