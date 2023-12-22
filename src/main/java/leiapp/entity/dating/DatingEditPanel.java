package leiapp.entity.dating;

import leiapp.entity.atom.Atom;
import leiapp.entity.atom.AtomEditPanel;
import leiapp.entity.atom.AtomService;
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
     * A edit panel for atoms.
     */
    private AtomEditPanel atomEditPanel;

    /**
     * A data table.
     */
    private DataTable<Atom, String> dataTable;

    /**
     * A container with data table controls.
     */
    private WebMarkupContainer container;

    /**
     * Creates a modal window with a form.
     */
    public DatingEditPanel(AtomEditPanel atomEditPanel) {
        super("datingEditPanel1");
        this.atomEditPanel = atomEditPanel;
    }

    /**
     * Creates a modal window with a form.
     */
    public DatingEditPanel(DataTable<Atom, String> dataTable, WebMarkupContainer container) {
        super("datingEditPanel2");
        this.dataTable = dataTable;
        this.container = container;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    protected void onCancel(AjaxRequestTarget target) {
        super.onCancel(target);

        if (atomEditPanel != null) {
            atomEditPanel.show(target);
            target.add(atomEditPanel);
        }
    }

    /**
     * {@inheritDoc}
     */
    @Override
    protected void onConfirm(AjaxRequestTarget target, Form<?> form) {
        super.onConfirm(target, form);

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
            atomEditPanel.show(target);
            target.add(atomEditPanel);
        }

        if (dataTable != null) {
            target.add(dataTable);
        }

        if (container != null) {
            target.add(container);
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
}
