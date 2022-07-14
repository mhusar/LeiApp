package leiapp.entity.atom;

import leiapp.data.MultiSortableDataProvider;
import leiapp.entity.molecule.Molecule;
import leiapp.entity.molecule.node.MoleculeNode;
import org.apache.wicket.extensions.markup.html.repeater.util.SortParam;
import org.apache.wicket.model.IModel;

import javax.persistence.criteria.CriteriaBuilder;
import javax.persistence.criteria.Expression;
import javax.persistence.criteria.Join;
import javax.persistence.criteria.Root;
import java.util.List;
import java.util.Map;

/**
 * A data provider for atoms.
 */
public class AtomDataProviderForMolecules extends MultiSortableDataProvider<Atom> {
    /**
     * Model of parent molecule.
     */
    private IModel<Molecule> model;

    /**
     * Creates a data provider for atoms.
     *
     * @param model             model of parent molecule
     * @param defaultSortParams list of default sort params
     */
    public AtomDataProviderForMolecules(IModel<Molecule> model, List<SortParam<String>> defaultSortParams) {
        super(Atom.class, defaultSortParams);
        this.model = model;
    }

    /**
     * Sets the model of the parent molecule.
     *
     * @param model a molecule model
     */
    public void setModel(IModel<Molecule> model) {
        this.model = model;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    protected Expression<Boolean> getRestriction(CriteriaBuilder criteriaBuilder, Root<Atom> root,
                                                 Map<String, Join<?, ?>> joins) {
        Expression<Boolean> restriction = super.getRestriction(criteriaBuilder, root, joins);
        Expression<Boolean> moleculeRestriction = criteriaBuilder.equal(root.get("molecule"),
                model.getObject().getId());

        if (restriction != null) {
            return criteriaBuilder.and(restriction, moleculeRestriction);
        } else {
            return moleculeRestriction;
        }
    }
}
