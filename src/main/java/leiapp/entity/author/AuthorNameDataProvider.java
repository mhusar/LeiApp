package leiapp.entity.author;

import leiapp.data.GenericDataProvider;
import org.apache.wicket.extensions.markup.html.repeater.util.SortParam;
import org.apache.wicket.model.IModel;

import javax.persistence.criteria.CriteriaBuilder;
import javax.persistence.criteria.Expression;
import javax.persistence.criteria.Join;
import javax.persistence.criteria.Root;
import java.util.Map;

/**
 * A data provider for author names.
 */
public class AuthorNameDataProvider extends GenericDataProvider<AuthorName> {
    /**
     * Model of parent author.
     */
    private final IModel<Author> authorModel;

    /**
     * Creates a data provider for author names.
     *
     * @param authorModel model of parent author
     * @param defaultSortParam default sort param
     */
    public AuthorNameDataProvider(IModel<Author> authorModel, SortParam<String> defaultSortParam) {
        super(AuthorName.class, defaultSortParam);
        this.authorModel = authorModel;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    protected Expression<Boolean> getRestriction(CriteriaBuilder criteriaBuilder, Root<AuthorName> root,
                                                 Map<String, Join<?, ?>> joins) {
        Expression<Boolean> restriction = super.getRestriction(criteriaBuilder, root, joins);
        Expression<Boolean> authorRestriction = criteriaBuilder.equal(root.get("author"),
                authorModel.getObject().getId());

        if (restriction != null) {
            return criteriaBuilder.and(restriction, authorRestriction);
        } else {
            return authorRestriction;
        }
    }
}
