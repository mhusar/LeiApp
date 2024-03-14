package leiapp.entity.atom;

import leiapp.data.MultiSortableDataProvider;
import leiapp.entity.article.Article;
import org.apache.wicket.extensions.markup.html.repeater.util.SortParam;
import org.apache.wicket.model.IModel;

import javax.persistence.criteria.*;
import java.util.List;
import java.util.Map;

/**
 * A data provider for atoms.
 */
public class AtomDataProviderForArticles extends MultiSortableDataProvider<Atom> {
    /**
     * Model of parent article.
     */
    private final IModel<Article> model;

    /**
     * Type of atoms.
     */
    private final AtomType.Type type;

    /**
     * Creates a data provider for atoms.
     *
     * @param model             model of parent article
     * @param defaultSortParams list of default sort params
     * @param type              type of atoms
     */
    public AtomDataProviderForArticles(IModel<Article> model, AtomType.Type type,
                                       List<SortParam<String>> defaultSortParams) {
        super(Atom.class, defaultSortParams);
        this.model = model;
        this.type = type;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    protected Expression<Boolean> getRestriction(CriteriaBuilder criteriaBuilder, Root<Atom> root,
                                                 Map<String, Join<?, ?>> joins) {
        Expression<Boolean> restriction = super.getRestriction(criteriaBuilder, root, joins);
        Predicate articleRestriction = criteriaBuilder.equal(root.get("article"), model.getObject().getId());
        Predicate combinedRestriction = (restriction != null) ? criteriaBuilder.and(restriction, articleRestriction) :
                articleRestriction;

        if (type == AtomType.Type.BODY) {
            return criteriaBuilder.and(combinedRestriction,
                    criteriaBuilder.equal(root.get("bibliographyDatum.bibliography.category"), ""));
        } else if (type == AtomType.Type.COMMENTARY) {
            return criteriaBuilder.and(combinedRestriction,
                    criteriaBuilder.equal(root.get("bibliographyDatum.bibliography.category"), ""));
        } else if (type == AtomType.Type.OBSOLETE) {
            return criteriaBuilder.and(combinedRestriction, criteriaBuilder.isTrue(root.get("obsolete")));
        }

        // AtomType.Type.ALL
        return combinedRestriction;
    }
}
