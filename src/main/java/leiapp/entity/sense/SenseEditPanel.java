package leiapp.entity.sense;

import leiapp.auth.WebSession;
import leiapp.ui.panel.FeedbackPanel;
import leiapp.ui.panel.ModalFormPanel;
import org.apache.wicket.ajax.AjaxRequestTarget;
import org.apache.wicket.authorization.Action;
import org.apache.wicket.authroles.authorization.strategies.role.annotations.AuthorizeAction;
import org.apache.wicket.markup.html.WebMarkupContainer;
import org.apache.wicket.markup.html.form.Form;
import org.apache.wicket.markup.html.form.TextArea;

/**
 * A panel containing a modal window dialog to edit a sense.
 */
@AuthorizeAction(action = Action.RENDER, roles = {"SIGNED_IN"})
public class SenseEditPanel extends ModalFormPanel<Sense> {
    /**
     * A data table or the container of a data view.
     */
    private final WebMarkupContainer repeater;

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
     * @param repeater data table or data view container that is refreshed
     * @param container a container with data table controls.
     */
    public SenseEditPanel(WebMarkupContainer repeater, WebMarkupContainer container) {
        super("senseEditPanel");
        this.repeater = repeater;
        this.container = container;
        this.feedbackPanel = new FeedbackPanel();
        TextArea<String> shortDefinitionTextarea = new TextArea<>("shortDefinition");
        TextArea<String> definitionTextarea = new TextArea<>("definition");

        getForm().add(feedbackPanel);
        getForm().add(shortDefinitionTextarea.setRequired(true));
        getForm().add(definitionTextarea.setRequired(true));
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public String getTitleString() {
        Sense sense = (Sense) getForm().getDefaultModelObject();
        String titleString;

        if (sense == null) {
            titleString = getString("SenseEditPanel.createTitle");
        } else {
            if (new SenseService().isTransient(sense)) {
                titleString = getString("SenseEditPanel.createTitle");
            } else {
                titleString = getString("SenseEditPanel.editTitle");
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
     * Persists or merges a sense.
     *
     * @param target target that produces an Ajax response
     */
    @Override
    @SuppressWarnings("unused")
    public void onConfirm(AjaxRequestTarget target, Form<?> form) {
        SenseService senseService = new SenseService();
        Sense sense = (Sense) getForm().getDefaultModelObject();

        if (senseService.isTransient(sense)) {
            sense.setType(Sense.Type.NORMAL);
            senseService.persist(sense);
        } else {
            senseService.merge(sense);
        }

        if (repeater != null) {
            target.add(repeater);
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