package leiapp.entity.stamp;

import leiapp.data.SortableDataProvider;
import leiapp.entity.bibliography.supplement.Supplement;
import org.apache.wicket.extensions.markup.html.repeater.util.SortParam;
import org.apache.wicket.model.IModel;

import javax.persistence.criteria.*;
import java.util.Map;

/**
 * A data provider for stamps.
 */
public class StampDataProvider extends SortableDataProvider<Stamp> {
    /**
     * Model of parent supplement object.
     */
    private final IModel<Supplement> model;

    /**
     * Creates a data provider for stamps.
     *
     * @param model            model of parent supplement object
     * @param defaultSortParam default sort param
     */
    public StampDataProvider(IModel<Supplement> model, SortParam<String> defaultSortParam) {
        super(Stamp.class, defaultSortParam);
        this.model = model;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    protected Expression<Boolean> getRestriction(CriteriaBuilder criteriaBuilder, Root<Stamp> root,
                                                 Map<String, Join<?, ?>> joins) {
        Expression<Boolean> restriction = super.getRestriction(criteriaBuilder, root, joins);

        Join<?, ?> supplementsJoin = joins.get("supplements");
        Expression<Boolean> supplementRestriction = criteriaBuilder.equal(supplementsJoin, model.getObject());

        if (restriction != null) {
            return criteriaBuilder.and(restriction, supplementRestriction);
        } else {
            return supplementRestriction;
        }
    }
}
