package leiapp.entity.stamp;

import leiapp.auth.WebSession;
import leiapp.entity.bibliography.supplement.Supplement;
import leiapp.entity.bibliography.supplement.SupplementService;
import leiapp.ui.panel.FeedbackPanel;
import leiapp.ui.panel.ModalFormPanel;
import leiapp.ui.table.GenericDataTable;
import org.apache.wicket.ajax.AjaxRequestTarget;
import org.apache.wicket.authorization.Action;
import org.apache.wicket.authroles.authorization.strategies.role.annotations.AuthorizeAction;
import org.apache.wicket.markup.html.WebMarkupContainer;
import org.apache.wicket.markup.html.form.Form;
import org.apache.wicket.markup.html.form.RequiredTextField;
import org.apache.wicket.markup.html.form.TextArea;
import org.apache.wicket.model.ChainingModel;
import org.apache.wicket.model.IModel;

/**
 * A panel containing a modal window dialog to edit a stamp.
 */
@AuthorizeAction(action = Action.RENDER, roles = {"SIGNED_IN"})
public class StampEditPanel extends ModalFormPanel<Stamp> {
    /**
     * A data table.
     */
    private final GenericDataTable<Stamp> dataTable;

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
    public StampEditPanel(GenericDataTable<Stamp> dataTable, WebMarkupContainer container) {
        super("stampEditPanel");
        this.dataTable = dataTable;
        this.container = container;
        feedbackPanel = new FeedbackPanel();

        getForm().add(feedbackPanel);
        getForm().add(new RequiredTextField<>("identifier"));
        getForm().add(new TextArea<>("text").setRequired(true));
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public String getTitleString() {
        Stamp stamp = (Stamp) getForm().getDefaultModelObject();
        String titleString;

        if (stamp == null) {
            titleString = getString("StampEditPanel.createTitle");
        } else {
            if (new StampService().isTransient(stamp)) {
                titleString = getString("StampEditPanel.createTitle");
            } else {
                titleString = getString("StampEditPanel.editTitle");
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
     * Persists or merges the stamp of the parent supplement object.
     *
     * @param target target that produces an Ajax response
     */
    @Override
    @SuppressWarnings("unused")
    public void onConfirm(AjaxRequestTarget target, Form<?> form) {
        StampService stampService = new StampService();
        IModel<?> defaultModel = getDefaultModel();

        if (defaultModel instanceof ChainingModel) {
            ChainingModel<?> chainingModel = (ChainingModel<?>) defaultModel;
            IModel<?> chainedModel = chainingModel.getChainedModel();
            Stamp stamp = (Stamp) chainingModel.getObject();
            Supplement supplement = (Supplement) chainedModel.getObject();

            if (stampService.isTransient(stamp)) {
                new SupplementService().merge(supplement);
            } else {
                stampService.merge(stamp);
            }

            if (dataTable != null) {
                target.add(dataTable);
            }

            if (container != null) {
                target.add(container);
            }
        } else {
            throw new IllegalStateException();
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