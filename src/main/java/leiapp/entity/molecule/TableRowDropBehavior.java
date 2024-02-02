package leiapp.entity.molecule;

import leiapp.data.ExceptionHandler;
import leiapp.entity.atom.Atom;
import leiapp.entity.atom.AtomDataTable;
import leiapp.entity.atom.AtomService;
import org.apache.wicket.ajax.AjaxEventBehavior;
import org.apache.wicket.ajax.AjaxRequestTarget;
import org.apache.wicket.ajax.attributes.AjaxRequestAttributes;
import org.apache.wicket.markup.html.WebMarkupContainer;
import org.apache.wicket.markup.repeater.Item;
import org.apache.wicket.request.Request;

import javax.persistence.EntityManager;
import javax.persistence.EntityTransaction;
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
     * A container for a molecule data view.
     */
    private final WebMarkupContainer moleculeDataViewContainer;

    /**
     * Creates a behavior.
     *
     * @param moleculeDataViewContainer a container for a molecule data view
     * @param atomDataTable             a data table for atoms
     * @param container                 container of data table for atoms
     */
    public TableRowDropBehavior(WebMarkupContainer moleculeDataViewContainer, AtomDataTable atomDataTable,
                                WebMarkupContainer container) {
        super("drop");
        this.moleculeDataViewContainer = moleculeDataViewContainer;
        this.atomDataTable = atomDataTable;
        this.container = container;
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

            EntityManager entityManager = new AtomService().getEntityManager();
            EntityTransaction transaction = null;
            boolean anyAtomsSelected = false;

            try {
                transaction = entityManager.getTransaction();
                transaction.begin();

                for (Item<Atom> rowItem : rowItems) {
                    Atom atom = rowItem.getModelObject();

                    if (atom.getSelected()) {
                        anyAtomsSelected = true;

                        atom.setMolecule(destination);
                        atom.setSelected(false);
                        AtomService.merge(entityManager, atom);
                    }
                }

                if (anyAtomsSelected) {
                    MoleculeService.setBaseAtom(entityManager, sourceMolecule);
                    MoleculeService.setBaseAtom(entityManager, destination);
                }

                transaction.commit();
            } catch (RuntimeException e) {
                ExceptionHandler.logException(e);

                if (transaction != null && transaction.isActive()) {
                    transaction.rollback();
                }

                ExceptionHandler.handleException(e);
                throw e;
            } finally {
                entityManager.close();
            }

            target.add(moleculeDataViewContainer);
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
                target.add(moleculeDataViewContainer);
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
        Molecule sourceMolecule = source.getMolecule();

        if (source.getMolecule().equals(destination)) {
            return false;
        }

        EntityManager entityManager = new AtomService().getEntityManager();
        EntityTransaction transaction = null;

        try {
            transaction = entityManager.getTransaction();
            transaction.begin();

            source.setMolecule(destination);
            source.setSelected(false);
            AtomService.merge(entityManager, source);
            MoleculeService.setBaseAtom(entityManager, sourceMolecule);
            MoleculeService.setBaseAtom(entityManager, destination);
            transaction.commit();
        } catch (RuntimeException e) {
            ExceptionHandler.logException(e);

            if (transaction != null && transaction.isActive()) {
                transaction.rollback();
            }

            ExceptionHandler.handleException(e);
            throw e;
        } finally {
            entityManager.close();
        }

        return true;
    }
}
