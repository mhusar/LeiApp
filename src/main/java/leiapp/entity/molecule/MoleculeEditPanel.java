package leiapp.entity.molecule;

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
 * A panel containing a modal window dialog to edit a molecule.
 */
@AuthorizeAction(action = Action.RENDER, roles = {"SIGNED_IN"})
public class MoleculeEditPanel extends ModalFormPanel<Molecule> {
    /**
     * A data table.
     */
    private final DataTable<Molecule, String> dataTable;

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
    public MoleculeEditPanel(DataTable<Molecule, String> dataTable,
                             WebMarkupContainer container) {
        super("moleculeEditPanel");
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
        Molecule molecule = (Molecule) getForm().getDefaultModelObject();
        String titleString;

        if (molecule == null) {
            titleString = getString("MoleculeEditPanel.createTitle");
        } else {
            if (new MoleculeService().isTransient(molecule)) {
                titleString = getString("MoleculeEditPanel.createTitle");
            } else {
                titleString = getString("MoleculeEditPanel.editTitle");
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
     * Persists or merges a molecule.
     *
     * @param target target that produces an Ajax response
     */
    @Override
    @SuppressWarnings("unused")
    public void onConfirm(AjaxRequestTarget target, Form<?> form) {
        MoleculeService moleculeService = new MoleculeService();
        Molecule molecule = (Molecule) getForm().getDefaultModelObject();

        if (moleculeService.isTransient(molecule)) {
            molecule.setType(Molecule.Type.NORMAL);
            moleculeService.persist(molecule);
        } else {
            moleculeService.merge(molecule);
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