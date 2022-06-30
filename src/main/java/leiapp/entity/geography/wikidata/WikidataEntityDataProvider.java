package leiapp.entity.geography.wikidata;

import leiapp.data.SortableDataProvider;
import leiapp.entity.geography.LangGeo;
import org.apache.wicket.extensions.markup.html.repeater.util.SortParam;
import org.apache.wicket.model.IModel;

import javax.persistence.criteria.CriteriaBuilder;
import javax.persistence.criteria.Expression;
import javax.persistence.criteria.Join;
import javax.persistence.criteria.Root;
import java.util.Map;

/**
 * A data provider for Wikidata entities.
 */
public class WikidataEntityDataProvider extends SortableDataProvider<WikidataEntity> {
    /**
     * Model of parent language geography object.
     */
    private final IModel<LangGeo> model;

    /**
     * Creates a data provider for Wikidata entities.
     *
     * @param model            model of parent language geography object
     * @param defaultSortParam default sort param
     */
    public WikidataEntityDataProvider(IModel<LangGeo> model, SortParam<String> defaultSortParam) {
        super(WikidataEntity.class, defaultSortParam);
        this.model = model;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    protected Expression<Boolean> getRestriction(CriteriaBuilder criteriaBuilder, Root<WikidataEntity> root,
                                                 Map<String, Join<?, ?>> joins) {
        Expression<Boolean> restriction = super.getRestriction(criteriaBuilder, root, joins);
        Expression<Boolean> langGeoRestriction = criteriaBuilder.equal(root.get("langGeo"), model.getObject().getId());

        if (restriction != null) {
            return criteriaBuilder.and(restriction, langGeoRestriction);
        } else {
            return langGeoRestriction;
        }
    }
}
