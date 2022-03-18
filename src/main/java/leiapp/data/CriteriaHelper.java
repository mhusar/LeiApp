package leiapp.data;

import leiapp.entity.author.Author;
import leiapp.user.User;

import javax.persistence.criteria.*;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/**
 * A helper class for criteria restrictions.
 */
final class CriteriaHelper {
    /**
     * Returns automatically created author restrictions for a string filter with property.
     *
     * @param criteriaBuilder constructor for criteria queries
     * @param root            query root referencing entities
     * @param filter          string filter
     * @param property        property filter
     * @return An expression of type boolean, or null.
     */
    private static Expression<Boolean> getAuthorFilterStringRestriction(CriteriaBuilder criteriaBuilder,
                                                                        Root<?> root, String filter, String property) {
        return criteriaBuilder.like(root.get(property), filter + "%");
    }

    /**
     * Returns automatically created author restrictions for a string filter with property.
     *
     * @param criteriaBuilder constructor for criteria queries
     * @param root            query root referencing entities
     * @param filter          string filter
     * @param property        property filter
     * @return An expression of type boolean, or null.
     */
    private static Expression<Boolean> getUserFilterStringRestriction(CriteriaBuilder criteriaBuilder,
                                                                      Root<?> root, String filter, String property) {
        return criteriaBuilder.like(root.get(property), filter + "%");
    }

    /**
     * Returns automatically created restrictions for a string filter.
     *
     * @param criteriaBuilder constructor for criteria queries
     * @param root            query root referencing entities
     * @param joins           map of joins
     * @param filter          string filter
     * @param typeClass       data type
     * @return An expression of type boolean, or null.
     */
    @SuppressWarnings("unused")
    public static Expression<Boolean> getFilterStringRestriction(CriteriaBuilder criteriaBuilder, Root<?> root,
                                                                 Map<String, Join<?, ?>> joins, String filter,
                                                                 String property, Class<?> typeClass) {
        if (typeClass.equals(Author.class)) {
            return getAuthorFilterStringRestriction(criteriaBuilder, root, filter, property);
        } else if (typeClass.equals(User.class)) {
            return getUserFilterStringRestriction(criteriaBuilder, root, filter, property);
        }

        return null;
    }

    /**
     * Returns automatically created joins for some classes.
     *
     * @param root      query root referencing entities
     * @param typeClass data type
     * @return A map of joins, or null.
     */
    @SuppressWarnings({"SameReturnValue", "unused"})
    public static Map<String, Join<?, ?>> getJoins(Root<?> root, Class<?> typeClass) {
        return null;
    }

    /**
     * Returns an automatically created list of order objects for a property string.
     *
     * @param criteriaBuilder constructor for criteria queries
     * @param root            query root referencing entities
     * @param joins           map of joins
     * @param property        sort property
     * @param isAscending     sort direction
     * @param typeClass       data type
     * @return A list of order objects.
     */
    @SuppressWarnings("unused")
    public static List<Order> getOrder(CriteriaBuilder criteriaBuilder, Root<?> root, Map<String, Join<?, ?>> joins,
                                       String property, Boolean isAscending, Class<?> typeClass) {
        List<Order> orderList = new ArrayList<>();
        String[] splitProperty = property.split("\\.");
        Expression<String> expression;

        if (Array.getLength(splitProperty) == 2) {
            Join<?, ?> join = joins.get(splitProperty[0]);

            if (join != null) {
                expression = join.get(splitProperty[1]);
            } else {
                throw new IllegalStateException("Join for sort property " + property + " is missing.");
            }
        } else {
            expression = root.get(property);
        }

        if (isAscending) {
            orderList.add(criteriaBuilder.asc(expression));
        } else {
            orderList.add(criteriaBuilder.desc(expression));
        }

        return orderList;
    }
}
