package leiapp.entity.atom;

import leiapp.data.MultiSortableDataProvider;
import leiapp.entity.article.ArticlePlaceholder;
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
public class AtomDataProviderForArticles extends MultiSortableDataProvider<Atom> {
    /**
     * Model of parent article.
     */
    private final IModel<ArticlePlaceholder> model;

    /**
     * Creates a data provider for atoms.
     *
     * @param model             model of parent article
     * @param defaultSortParams list of default sort params
     */
    public AtomDataProviderForArticles(IModel<ArticlePlaceholder> model,
                                       List<SortParam<String>> defaultSortParams) {
        super(Atom.class, defaultSortParams);
        this.model = model;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    protected Expression<Boolean> getRestriction(CriteriaBuilder criteriaBuilder, Root<Atom> root,
                                                 Map<String, Join<?, ?>> joins) {
        Expression<Boolean> restriction = super.getRestriction(criteriaBuilder, root, joins);
        Expression<Boolean> articleRestriction = criteriaBuilder.equal(root.get("article"), model.getObject().getId());

        if (restriction != null) {
            return criteriaBuilder.and(restriction, articleRestriction);
        } else {
            return articleRestriction;
        }
    }
}
