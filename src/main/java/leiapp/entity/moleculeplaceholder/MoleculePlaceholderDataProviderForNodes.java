package leiapp.entity.moleculeplaceholder;

import leiapp.data.MultiSortableDataProvider;
import leiapp.entity.moleculeplaceholder.node.MoleculePlaceholderNode;
import org.apache.wicket.extensions.markup.html.repeater.util.SortParam;
import org.apache.wicket.model.IModel;

import javax.persistence.criteria.*;
import java.util.List;
import java.util.Map;

/**
 * A data provider for molecule placeholders.
 */
public class MoleculePlaceholderDataProviderForNodes extends MultiSortableDataProvider<MoleculePlaceholder> {
    /**
     * Model of parent node.
     */
    private IModel<MoleculePlaceholderNode> model;

    /**
     * Creates a data provider for molecule nodes.
     *
     * @param model            model of parent node
     * @param defaultSortParams list of default sort params
     */
    public MoleculePlaceholderDataProviderForNodes(IModel<MoleculePlaceholderNode> model,
                                                   List<SortParam<String>> defaultSortParams) {
        super(MoleculePlaceholder.class, defaultSortParams);
        this.model = model;
    }

    /**
     * Sets the model of the parent node.
     *
     * @param model a molecule placeholder node model
     */
    public void setModel(IModel<MoleculePlaceholderNode> model) {
        this.model = model;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    protected Expression<Boolean> getRestriction(CriteriaBuilder criteriaBuilder, Root<MoleculePlaceholder> root,
                                                 Map<String, Join<?, ?>> joins) {
        Expression<Boolean> restriction = super.getRestriction(criteriaBuilder, root, joins);
        Expression<Boolean> articleRestriction = criteriaBuilder.equal(root.get("node"), model.getObject().getId());
        Expression<Boolean> isDefaultRestriction = criteriaBuilder
                .equal(root.get("type"), MoleculePlaceholder.Type.NORMAL);

        if (restriction != null) {
            return criteriaBuilder.and(criteriaBuilder.and(restriction, articleRestriction), isDefaultRestriction);
        } else {
            return articleRestriction;
        }
    }
}
