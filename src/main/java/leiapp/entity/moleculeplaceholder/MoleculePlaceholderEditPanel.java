package leiapp.entity.moleculeplaceholder;

import leiapp.auth.WebSession;
import leiapp.ui.panel.FeedbackPanel;
import leiapp.ui.panel.ModalFormPanel;
import org.apache.wicket.ajax.AjaxRequestTarget;
import org.apache.wicket.authorization.Action;
import org.apache.wicket.authroles.authorization.strategies.role.annotations.AuthorizeAction;
import org.apache.wicket.extensions.markup.html.repeater.data.table.DataTable;
import org.apache.wicket.markup.html.WebMarkupContainer;
import org.apache.wicket.markup.html.form.Form;
import org.apache.wicket.markup.html.form.RequiredTextField;
import org.apache.wicket.markup.html.form.TextArea;
import org.apache.wicket.markup.html.form.TextField;

/**
 * A panel containing a modal window dialog to edit a molecule placeholder.
 */
@AuthorizeAction(action = Action.RENDER, roles = {"SIGNED_IN"})
public class MoleculePlaceholderEditPanel extends ModalFormPanel<MoleculePlaceholder> {
    /**
     * A data table.
     */
    private final DataTable<MoleculePlaceholder, String> dataTable;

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
    public MoleculePlaceholderEditPanel(DataTable<MoleculePlaceholder, String> dataTable,
                                        WebMarkupContainer container) {
        super("moleculePlaceholderEditPanel");
        this.dataTable = dataTable;
        this.container = container;
        this.feedbackPanel = new FeedbackPanel();
        TextField<String> identifierTextField = new RequiredTextField<>("identifier");
        TextField<String> grammCatTextField = new RequiredTextField<>("grammCat");
        TextArea<String> definitionTextarea = new TextArea<>("definition");
        TextField<String> codeTextField = new RequiredTextField<>("code");
        TextField<String> datingTextField = new RequiredTextField<>("dating");

        getForm().add(feedbackPanel);
        getForm().add(identifierTextField);
        getForm().add(definitionTextarea.setRequired(true));
        getForm().add(codeTextField);
        getForm().add(datingTextField);
        getForm().add(grammCatTextField);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public String getTitleString() {
        MoleculePlaceholder moleculePlaceholder = (MoleculePlaceholder) getForm().getDefaultModelObject();
        String titleString;

        if (moleculePlaceholder == null) {
            titleString = getString("MoleculePlaceholderEditPanel.createTitle");
        } else {
            if (new MoleculePlaceholderService().isTransient(moleculePlaceholder)) {
                titleString = getString("MoleculePlaceholderEditPanel.createTitle");
            } else {
                titleString = getString("MoleculePlaceholderEditPanel.editTitle");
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
     * Persists or merges a molecule placeholder.
     *
     * @param target target that produces an Ajax response
     */
    @Override
    @SuppressWarnings("unused")
    public void onConfirm(AjaxRequestTarget target, Form<?> form) {
        MoleculePlaceholderService moleculePlaceholderService = new MoleculePlaceholderService();
        MoleculePlaceholder moleculePlaceholder = (MoleculePlaceholder) getForm().getDefaultModelObject();

        if (moleculePlaceholderService.isTransient(moleculePlaceholder)) {
            moleculePlaceholder.setType(MoleculePlaceholder.Type.NORMAL);
            moleculePlaceholderService.persist(moleculePlaceholder);
        } else {
            moleculePlaceholderService.merge(moleculePlaceholder);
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