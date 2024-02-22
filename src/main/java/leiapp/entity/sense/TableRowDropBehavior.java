package leiapp.entity.sense;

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
     * A container for a sense data view.
     */
    private final WebMarkupContainer senseDataViewContainer;

    /**
     * Creates a behavior.
     *
     * @param senseDataViewContainer a container for a sense data view
     * @param atomDataTable          a data table for atoms
     * @param container              container of data table for atoms
     */
    public TableRowDropBehavior(WebMarkupContainer senseDataViewContainer, AtomDataTable atomDataTable,
                                WebMarkupContainer container) {
        super("drop");
        this.senseDataViewContainer = senseDataViewContainer;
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
     * Called when multiple atoms are dragged with a drag handle to a destination sense.
     *
     * @param target target that produces an Ajax response
     */
    @SuppressWarnings("unchecked")
    protected void onAtomMoveEvent(AjaxRequestTarget target) {
        List<Item<Atom>> rowItems = atomDataTable.getRowItems();
        Sense destination = null;

        if (getComponent() instanceof Item) {
            Item<Sense> item = (Item<Sense>) getComponent();
            destination = item.getModelObject();
        } else if (getComponent() instanceof WebMarkupContainer) {
            WebMarkupContainer container = (WebMarkupContainer) getComponent();
            destination = (Sense) container.getDefaultModelObject();
        }

        if (destination != null) {
            if (rowItems.isEmpty()) {
                return;
            }

            EntityManager entityManager = new AtomService().getEntityManager();
            EntityTransaction transaction = null;

            try {
                transaction = entityManager.getTransaction();
                transaction.begin();

                for (Item<Atom> rowItem : rowItems) {
                    Atom atom = rowItem.getModelObject();

                    if (atom.getSelected()) {
                        atom.setSense(destination);
                        atom.setSelected(false);
                        AtomService.merge(entityManager, atom);
                    }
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

            target.add(senseDataViewContainer);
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
        Sense destination = null;

        if (getComponent() instanceof Item) {
            Item<Sense> item = (Item<Sense>) getComponent();
            destination = item.getModelObject();
        } else if (getComponent() instanceof WebMarkupContainer) {
            WebMarkupContainer container = (WebMarkupContainer) getComponent();
            destination = (Sense) container.getDefaultModelObject();
        }

        if (destination != null && sourceClassName.equals(Atom.class.getSimpleName())) {
            Atom source = new AtomService().find(sourceId);

            if (addAtomToSense(source, destination)) {
                target.add(senseDataViewContainer);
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
     * Adds an atom to a sense.
     *
     * @param source      a source atom
     * @param destination a destination sense
     * @return True if it worked, false otherwise.
     */
    private boolean addAtomToSense(Atom source, Sense destination) {
        if (source.getSense().equals(destination)) {
            return false;
        }

        EntityManager entityManager = new AtomService().getEntityManager();
        EntityTransaction transaction = null;

        try {
            transaction = entityManager.getTransaction();
            transaction.begin();

            source.setSense(destination);
            source.setSelected(false);
            AtomService.merge(entityManager, source);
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
