package leiapp.entity.molecule;

import leiapp.data.MultiSortableDataProvider;
import leiapp.entity.molecule.node.MoleculeNode;
import org.apache.wicket.extensions.markup.html.repeater.util.SortParam;
import org.apache.wicket.model.IModel;

import javax.persistence.criteria.*;
import java.util.List;
import java.util.Map;

/**
 * A data provider for molecules.
 */
public class MoleculeDataProviderForNodes extends MultiSortableDataProvider<Molecule> {
    /**
     * Model of parent node.
     */
    private IModel<MoleculeNode> model;

    /**
     * Creates a data provider for molecule nodes.
     *
     * @param model            model of parent node
     * @param defaultSortParams list of default sort params
     */
    public MoleculeDataProviderForNodes(IModel<MoleculeNode> model,
                                        List<SortParam<String>> defaultSortParams) {
        super(Molecule.class, defaultSortParams);
        this.model = model;
    }

    /**
     * Sets the model of the parent node.
     *
     * @param model a molecule node model
     */
    public void setModel(IModel<MoleculeNode> model) {
        this.model = model;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    protected Expression<Boolean> getRestriction(CriteriaBuilder criteriaBuilder, Root<Molecule> root,
                                                 Map<String, Join<?, ?>> joins) {
        Expression<Boolean> restriction = super.getRestriction(criteriaBuilder, root, joins);
        Expression<Boolean> nodeRestriction = criteriaBuilder.equal(root.get("node"), model.getObject().getId());
        Expression<Boolean> isNormalRestriction = criteriaBuilder.equal(root.get("type"), Molecule.Type.NORMAL);

        if (restriction != null) {
            return criteriaBuilder.and(criteriaBuilder.and(restriction, nodeRestriction), isNormalRestriction);
        } else {
            return criteriaBuilder.and(nodeRestriction, isNormalRestriction);
        }
    }
}
