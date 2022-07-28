package leiapp.entity.author.authorname;

import leiapp.data.SortableDataProvider;
import leiapp.entity.author.Author;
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
public class AuthorNameDataProvider extends SortableDataProvider<AuthorName> {
    /**
     * Model of parent author.
     */
    private final IModel<Author> model;

    /**
     * Creates a data provider for author names.
     *
     * @param model            model of parent author
     * @param defaultSortParam default sort param
     */
    public AuthorNameDataProvider(IModel<Author> model, SortParam<String> defaultSortParam) {
        super(AuthorName.class, defaultSortParam);
        this.model = model;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    protected Expression<Boolean> getRestriction(CriteriaBuilder criteriaBuilder, Root<AuthorName> root,
                                                 Map<String, Join<?, ?>> joins) {
        Expression<Boolean> restriction = super.getRestriction(criteriaBuilder, root, joins);
        Expression<Boolean> authorRestriction = criteriaBuilder.equal(root.get("author"),
                model.getObject().getId());

        if (restriction != null) {
            return criteriaBuilder.and(restriction, authorRestriction);
        } else {
            return authorRestriction;
        }
    }
}
