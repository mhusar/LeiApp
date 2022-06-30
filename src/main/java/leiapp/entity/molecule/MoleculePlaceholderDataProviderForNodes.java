package leiapp.entity.molecule;

import leiapp.data.SortableDataProvider;
import leiapp.entity.molecule.node.MoleculePlaceholderNode;
import org.apache.wicket.extensions.markup.html.repeater.util.SortParam;
import org.apache.wicket.model.IModel;

import javax.persistence.criteria.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/**
 * A data provider for molecule placeholders.
 */
public class MoleculePlaceholderDataProviderForNodes extends SortableDataProvider<MoleculePlaceholder> {
    /**
     * Model of parent node.
     */
    private IModel<MoleculePlaceholderNode> model;

    /**
     * Creates a data provider for molecule nodes.
     *
     * @param model            model of parent node
     * @param defaultSortParam default sort param
     */
    public MoleculePlaceholderDataProviderForNodes(IModel<MoleculePlaceholderNode> model,
                                                   SortParam<String> defaultSortParam) {
        super(MoleculePlaceholder.class, defaultSortParam);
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
    protected List<Order> getOrder(CriteriaBuilder criteriaBuilder, Root<MoleculePlaceholder> root,
                                   Map<String, Join<?, ?>> joins) {
        List<Order> orderList = new ArrayList<>();
        boolean isAscending = getSort().isAscending();

        if (isAscending) {
            orderList.add(criteriaBuilder.asc(root.get("identifier")));
            orderList.add(criteriaBuilder.asc(root.get("code")));
            orderList.add(criteriaBuilder.asc(root.get("dating")));
        } else {
            orderList.add(criteriaBuilder.desc(root.get("identifier")));
            orderList.add(criteriaBuilder.desc(root.get("code")));
            orderList.add(criteriaBuilder.desc(root.get("dating")));
        }

        return orderList;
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
