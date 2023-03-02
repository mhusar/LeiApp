package leiapp.entity.sector;

import leiapp.ui.tree.ISelectableTreeProvider;
import org.apache.wicket.model.IModel;
import org.apache.wicket.model.Model;

import java.util.Iterator;

/**
 * A tree provider for sectors.
 */
public class SectorTreeProvider implements ISelectableTreeProvider<Sector> {
    /**
     * Creates a tree provider for sectors.
     */
    public SectorTreeProvider() {}

    /**
     * Detaches models of the tree.
     */
    @Override
    public void detach() {
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public IModel<Sector> getDefaultSelected() throws IllegalStateException {
        Iterator<? extends Sector> iterator = getRoots();

        if (iterator.hasNext()) {
            Sector rootNode = iterator.next();
            Iterator<? extends Sector> childIterator = getChildren(rootNode);

            if (childIterator.hasNext()) {
                Sector firstChildOfRootNode = childIterator.next();

                return model(firstChildOfRootNode);
            }
        }

        throw new IllegalStateException();
    }

    /**
     * Returns the root nodes of the tree.
     *
     * @return An iterator over sector.
     */
    @Override
    public Iterator<? extends Sector> getRoots() {
        return new SectorService().getRoots().iterator();
    }

    /**
     * Determines if a node has children.
     *
     * @param sector a sector
     * @return True or false.
     */
    @Override
    public boolean hasChildren(Sector sector) {
        return new SectorService().getChildren(sector).size() > 0;
    }

    /**
     * Returns the children of a sector.
     *
     * @param sector a sector
     * @return An iterator over a list of sectors.
     */
    @Override
    public Iterator<? extends Sector> getChildren(Sector sector) {
        return new SectorService().getChildren(sector).iterator();
    }

    /**
     * Create a model for a sector.
     *
     * @param sector a sector
     * @return A sector model.
     */
    @Override
    public IModel<Sector> model(Sector sector) {
        return Model.of(sector);
    }
}
