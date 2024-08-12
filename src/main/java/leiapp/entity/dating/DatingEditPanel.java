package leiapp.entity.dating;

import leiapp.entity.atom.Atom;
import leiapp.entity.atom.AtomEditPanel;
import leiapp.entity.atom.AtomService;
import leiapp.entity.bibliography.DatingMapping;
import leiapp.entity.bibliography.DatingMappingEditPanel;
import org.apache.wicket.Component;
import org.apache.wicket.ajax.AjaxRequestTarget;
import org.apache.wicket.extensions.markup.html.repeater.data.table.DataTable;
import org.apache.wicket.markup.html.WebMarkupContainer;
import org.apache.wicket.markup.html.form.Form;
import org.apache.wicket.model.IModel;

/**
 * A dating edit panel used to edit the alternative dating of an atom.
 */
public class DatingEditPanel extends BaseDatingEditPanel {
    /**
     * Model of an atom object.
     */
    private IModel<Atom> atomModel;

    /**
     * Model of a dating mapping object.
     */
    private IModel<DatingMapping> datingMappingModel;

    /**
     * An edit panel for atoms.
     */
    private AtomEditPanel atomEditPanel;

    /**
     * A data table.
     */
    private DataTable<Atom, String> dataTable;

    /**
     * An edit panel for dating mappings.
     */
    private DatingMappingEditPanel datingMappingEditPanel;

    /**
     * A container with data table controls.
     */
    private WebMarkupContainer container;

    /**
     * Creates a modal window with a form.
     *
     * @param atomEditPanel an edit panel for atoms
     */
    public DatingEditPanel(AtomEditPanel atomEditPanel) {
        super("datingEditPanel1");
        this.atomEditPanel = atomEditPanel;
    }

    /**
     * Creates a modal window with a form.
     *
     * @param dataTable a data table
     * @param container a container with data table controls
     */
    public DatingEditPanel(DataTable<Atom, String> dataTable, WebMarkupContainer container) {
        super("datingEditPanel2");
        this.dataTable = dataTable;
        this.container = container;
    }

    /**
     * Creates a modal window with a form.
     *
     * @param datingMappingEditPanel an edit panel for dating mappings
     */
    public DatingEditPanel(DatingMappingEditPanel datingMappingEditPanel) {
        super("datingEditPanel3");
        this.datingMappingEditPanel = datingMappingEditPanel;
    }

    /**
     * Called when the modal dialog is confirmed for atoms.
     *
     * @param target target that produces an Ajax response
     * @param form   form of the modal window
     */
    private void onConfirmForAtoms(AjaxRequestTarget target, Form<?> form) {
        Dating alternativeDating = (Dating) form.getDefaultModelObject();
        DatingService datingService = new DatingService();

        if (atomEditPanel != null) { // the AtomEditPanel will save the Atom object
            atomModel.getObject().setAlternativeDating(alternativeDating);
        } else { // the Atom object will be saved directly
            if (alternativeDating != null) {
                if (datingService.isTransient(alternativeDating)) {
                    datingService.persist(alternativeDating);
                    atomModel.getObject().setAlternativeDating(alternativeDating);
                } else {
                    atomModel.getObject().setAlternativeDating(datingService.merge(alternativeDating));
                }

                new AtomService().merge(atomModel.getObject());
            }
        }

        if (atomEditPanel != null) {
            Component dating2TextField = atomEditPanel.getForm().get("alternativeDating.datingString");
            target.add(dating2TextField);
        }

        if (dataTable != null) {
            target.add(dataTable);
        }

        if (container != null) {
            target.add(container);
        }
    }

    /**
     * Called when the modal dialog is confirmed for dating mappings.
     *
     * @param target target that produces an Ajax response
     * @param form   form of the modal window
     */
    private void onConfirmForDatingMappings(AjaxRequestTarget target, Form<?> form) {
        Dating dating = (Dating) form.getDefaultModelObject();
        datingMappingModel.getObject().setDating(dating);

        if (datingMappingEditPanel != null) {
            Component datingTextField = datingMappingEditPanel.getForm().get("dating.datingString");
            target.add(datingTextField);
            datingMappingEditPanel.show(target);
        }
    }

    /**
     * Called on cancel.
     *
     * @param target target that produces an Ajax response
     */
    @Override
    protected void onCancel(AjaxRequestTarget target) {
        super.onCancel(target);

        if (datingMappingEditPanel != null) {
            datingMappingEditPanel.show(target);
        }
    }

    /**
     * {@inheritDoc}
     */
    @Override
    protected void onConfirm(AjaxRequestTarget target, Form<?> form) {
        super.onConfirm(target, form);

        if (atomModel != null) {
            onConfirmForAtoms(target, form);
        }

        if (datingMappingModel != null) {
            onConfirmForDatingMappings(target, form);
        }
    }

    /**
     * Sets the current atom model
     *
     * @param atomModel model of an atom
     */
    public void setAtomModel(IModel<Atom> atomModel) {
        this.atomModel = atomModel;
    }

    /**
     * Sets the current dating mapping model.
     *
     * @param datingMappingModel model of a dating mapping
     */
    public void setDatingMappingModel(IModel<DatingMapping> datingMappingModel) {
        this.datingMappingModel = datingMappingModel;
    }
}
