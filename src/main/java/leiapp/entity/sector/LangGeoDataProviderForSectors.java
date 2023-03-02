package leiapp.entity.sector;

import leiapp.data.MultiSortableDataProvider;
import leiapp.entity.geography.LangGeo;
import org.apache.wicket.extensions.markup.html.repeater.util.SortParam;
import org.apache.wicket.model.IModel;

import javax.persistence.criteria.CriteriaBuilder;
import javax.persistence.criteria.Expression;
import javax.persistence.criteria.Join;
import javax.persistence.criteria.Root;
import java.util.List;
import java.util.Map;

/**
 * A data provider for language geography entities.
 */
public class LangGeoDataProviderForSectors extends MultiSortableDataProvider<LangGeo> {
    /**
     * Model of parent sector.
     */
    private IModel<Sector> model;

    /**
     * Creates a data provider for language geography entities.
     *
     * @param model             model of parent sector
     * @param defaultSortParams list of default sort params
     */
    public LangGeoDataProviderForSectors(IModel<Sector> model,
                                         List<SortParam<String>> defaultSortParams) {
        super(LangGeo.class, defaultSortParams);
        this.model = model;
    }

    /**
     * Sets the model of the parent sector.
     *
     * @param model a sector model
     */
    public void setModel(IModel<Sector> model) {
        this.model = model;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    protected Expression<Boolean> getRestriction(CriteriaBuilder criteriaBuilder, Root<LangGeo> root,
                                                 Map<String, Join<?, ?>> joins) {
        Expression<Boolean> restriction = super.getRestriction(criteriaBuilder, root, joins);
        Expression<Boolean> sectorRestriction = criteriaBuilder.equal(root.get("sector"), model.getObject().getId());

        if (restriction != null) {
            return criteriaBuilder.and(restriction, sectorRestriction);
        } else {
            return sectorRestriction;
        }
    }
}
