package leiapp.entity.molecule;

import leiapp.entity.atom.Atom;
import leiapp.entity.atom.AtomDataTable;
import leiapp.entity.atom.AtomService;
import org.apache.wicket.ajax.AjaxEventBehavior;
import org.apache.wicket.ajax.AjaxRequestTarget;
import org.apache.wicket.ajax.attributes.AjaxRequestAttributes;
import org.apache.wicket.markup.html.WebMarkupContainer;
import org.apache.wicket.markup.repeater.Item;
import org.apache.wicket.request.Request;

import java.util.List;

/**
 * Adds a behavior to table rows to be able to react to drop events.
 */
public class TableRowDropBehavior extends AjaxEventBehavior {
    /**
     * A data table that is added to a request target.
     */
    private final AtomDataTable atomDataTable;

    /**
     * A container for data table controls.
     */
    private final WebMarkupContainer container;

    /**
     * Creates a behavior.
     *
     * @param atomDataTable a data table for atoms
     */
    public TableRowDropBehavior(AtomDataTable atomDataTable, WebMarkupContainer container) {
        super("drop");
        this.atomDataTable = atomDataTable;
        this.container = container;
    }

    /**
     * Computes the base atom for the destination molecule.
     *
     * @param destinationMolecule the destination molecule
     */
    private void computeDestinationMoleculeBaseAtom(Molecule destinationMolecule) {
        MoleculeService moleculeService = new MoleculeService();

        // don’t allow a molecule to be moved to the default molecule
        if (destinationMolecule.getType().equals(Molecule.Type.NORMAL)) {
            Atom newBaseAtom = moleculeService.computeBaseAtom(destinationMolecule);

            // if there is a different new base atom
            if (!newBaseAtom.equals(destinationMolecule.getBaseAtom())) {
                destinationMolecule.setBaseAtom(newBaseAtom);
                moleculeService.merge(destinationMolecule);
            }
        }
    }

    /**
     * Computes the base atom for the source molecule.
     *
     * @param sourceMolecule the source molecule
     */
    private void computeSourceMoleculeBaseAtom(Molecule sourceMolecule) {
        MoleculeService moleculeService = new MoleculeService();

        if (sourceMolecule.getType().equals(Molecule.Type.NORMAL)) {
            Atom newBaseAtom = moleculeService.computeBaseAtom(sourceMolecule);

            if (newBaseAtom != null) { // if there is still a molecule
                if (!newBaseAtom.equals(sourceMolecule.getBaseAtom())) {
                    sourceMolecule.setBaseAtom(newBaseAtom);
                    moleculeService.merge(sourceMolecule);
                }
            } else { // if there is at least one molecule
                sourceMolecule.setBaseAtom(null);
                moleculeService.merge(sourceMolecule);
            }
        }
    }

    /**
     * Called when an event occurs.
     *
     * @param target target that produces an Ajax response
     */
    @Override
    protected void onEvent(AjaxRequestTarget target) {
        Request request = getComponent().getRequest();
        String data = request.getRequestParameters().getParameterValue("data").toString();

        if (data.contains("#")) {
            onSourceDestinationEvent(target, data);
        } else if (data.equals("atoms")) {
            onAtomMoveEvent(target);
        }
    }

    /**
     * Called when multiple atoms are dragged with a drag handle to a destination molecule.
     *
     * @param target target that produces an Ajax response
     */
    @SuppressWarnings("unchecked")
    protected void onAtomMoveEvent(AjaxRequestTarget target) {
        AtomService atomService = new AtomService();

        List<Item<Atom>> rowItems = atomDataTable.getRowItems();
        Molecule destination = null;
        Molecule sourceMolecule;

        if (getComponent() instanceof Item) {
            Item<Molecule> item = (Item<Molecule>) getComponent();
            destination = item.getModelObject();
        } else if (getComponent() instanceof WebMarkupContainer) {
            WebMarkupContainer container = (WebMarkupContainer) getComponent();
            destination = (Molecule) container.getDefaultModelObject();
        }

        if (destination != null) {
            if (rowItems.size() > 0) {
                sourceMolecule = rowItems.get(0).getModelObject().getMolecule();
            } else {
                return;
            }

            for (Item<Atom> rowItem : rowItems) {
                Atom atom = rowItem.getModelObject();

                if (atom.getSelected()) {
                    atom.setMolecule(destination);
                    atom.setSelected(false);
                    atomService.merge(atom);
                }
            }

            computeDestinationMoleculeBaseAtom(destination);
            computeSourceMoleculeBaseAtom(sourceMolecule);
            target.add(atomDataTable);
            target.add(container);
        }
    }

    /**
     * Called when something is dragged from a source to a destination.
     *
     * @param target target that produces an Ajax response
     * @param data   data of the drop event
     */
    @SuppressWarnings("unchecked")
    protected void onSourceDestinationEvent(AjaxRequestTarget target, String data) {
        Integer sourceId = Integer.valueOf(data.split("#")[0]);
        String sourceClassName = data.split("#")[1];
        Molecule destination = null;

        if (getComponent() instanceof Item) {
            Item<Molecule> item = (Item<Molecule>) getComponent();
            destination = item.getModelObject();
        } else if (getComponent() instanceof WebMarkupContainer) {
            WebMarkupContainer container = (WebMarkupContainer) getComponent();
            destination = (Molecule) container.getDefaultModelObject();
        }

        if (destination != null && sourceClassName.equals(Atom.class.getSimpleName())) {
            Atom source = new AtomService().find(sourceId);

            if (addAtomToMolecule(source, destination)) {
                target.add(atomDataTable);
                target.add(container);
            }
        }
    }

    /**
     * Modifies Ajax request attributes.
     *
     * @param attributes Ajax request attributes
     */
    @Override
    protected void updateAjaxAttributes(AjaxRequestAttributes attributes) {
        super.updateAjaxAttributes(attributes);
        StringBuilder buffer = new StringBuilder();

        buffer.append("const dataTransfer = attrs.event.originalEvent.dataTransfer;");
        buffer.append("return { data: (!dataTransfer ? '' : dataTransfer.getData('text/plain')) };");
        attributes.getDynamicExtraParameters().add(buffer);
    }

    /**
     * Adds an atom to a molecule.
     *
     * @param source      a source atom
     * @param destination a destination molecule
     * @return True if it worked, false otherwise.
     */
    private boolean addAtomToMolecule(Atom source, Molecule destination) {
        if (source.getMolecule().equals(destination)) {
            return false;
        }

        Molecule sourceMolecule = source.getMolecule();

        source.setMolecule(destination);
        source.setSelected(false);
        new AtomService().merge(source);

        computeDestinationMoleculeBaseAtom(destination);
        computeSourceMoleculeBaseAtom(sourceMolecule);
        return true;
    }
}
