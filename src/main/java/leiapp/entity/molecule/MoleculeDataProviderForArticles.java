package leiapp.entity.molecule;

import leiapp.data.MultiSortableDataProvider;
import leiapp.entity.article.Article;
import org.apache.wicket.extensions.markup.html.repeater.util.SortParam;
import org.apache.wicket.model.IModel;

import javax.persistence.criteria.CriteriaBuilder;
import javax.persistence.criteria.Expression;
import javax.persistence.criteria.Join;
import javax.persistence.criteria.Root;
import java.util.List;
import java.util.Map;

/**
 * A data provider for molecules.
 */
public class MoleculeDataProviderForArticles extends MultiSortableDataProvider<Molecule> {
    /**
     * Model of parent article.
     */
    private final IModel<Article> model;

    /**
     * Creates a data provider for molecules.
     *
     * @param model            model of parent article
     * @param defaultSortParams list of default sort params
     */
    public MoleculeDataProviderForArticles(IModel<Article> model,
                                           List<SortParam<String>> defaultSortParams) {
        super(Molecule.class, defaultSortParams);
        this.model = model;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    protected Expression<Boolean> getRestriction(CriteriaBuilder criteriaBuilder, Root<Molecule> root,
                                                 Map<String, Join<?, ?>> joins) {
        Expression<Boolean> restriction = super.getRestriction(criteriaBuilder, root, joins);
        Expression<Boolean> articleRestriction = criteriaBuilder.equal(root.get("article"), model.getObject().getId());
        Expression<Boolean> isDefaultRestriction = criteriaBuilder
                .equal(root.get("type"), Molecule.Type.NORMAL);

        if (restriction != null) {
            return criteriaBuilder.and(criteriaBuilder.and(restriction, articleRestriction), isDefaultRestriction);
        } else {
            return articleRestriction;
        }
    }
}
