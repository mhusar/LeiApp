package leiapp.data;

import leiapp.entity.atom.Atom;
import leiapp.entity.inventory.IiifInventory;
import leiapp.entity.molecule.Molecule;
import leiapp.entity.stamp.Stamp;

import javax.persistence.criteria.*;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * A helper class for criteria restrictions.
 */
final class CriteriaUtil {
    /**
     * Returns automatically created restrictions for an integer filter with property.
     *
     * @param criteriaBuilder constructor for criteria queries
     * @param path            path of property related to root
     * @param value           filter value
     * @return An expression of type boolean, or null.
     */
    static Expression<Boolean> getDefaultFilterIntegerRestriction(CriteriaBuilder criteriaBuilder, Path<String> path,
                                                                  String value) {
        if (value.matches("^\\d+$")) {
            return criteriaBuilder.equal(path, Integer.valueOf(value));
        } else {
            return criteriaBuilder.equal(path, -1);
        }
    }

    /**
     * Returns automatically created restrictions for a string filter with property.
     *
     * @param criteriaBuilder constructor for criteria queries
     * @param path            path of property related to root
     * @param value           filter value
     * @return An expression of type boolean, or null.
     */
    static Expression<Boolean> getDefaultFilterStringRestriction(CriteriaBuilder criteriaBuilder, Path<String> path,
                                                                 String value) {
        return criteriaBuilder.like(criteriaBuilder.lower(path), value.toLowerCase() + "%");
    }

    /**
     * Returns automatically created restrictions for a filter map.
     *
     * @param criteriaBuilder constructor for criteria queries
     * @param root            query root referencing entities
     * @param joins           map of joins
     * @param filter          filter map
     * @param typeClass       data type
     * @return An expression of type boolean, or null.
     */
    @SuppressWarnings("unused")
    public static Expression<Boolean> getFilterMapRestriction(CriteriaBuilder criteriaBuilder, Root<?> root,
                                                              Map<String, Join<?, ?>> joins,
                                                              Map<String, Object> filter, Class<?> typeClass) {
        List<Expression<Boolean>> restrictions = new ArrayList<>();

        for (String property : filter.keySet()) {
            Object value = filter.get(property);
            String[] splitProperty = property.split("\\.");
            Path<String> path;

            if (Array.getLength(splitProperty) == 2) {
                Join<?, ?> join = joins.get(splitProperty[0]);
                path = join.get(splitProperty[1]);
            } else if (Array.getLength(splitProperty) == 3) {
                Join<?, ?> join = joins.get(splitProperty[0] + "." + splitProperty[1]);
                path = join.get(splitProperty[2]);
            } else {
                path = root.get(property);
            }

            Class<?> propertyType = path.getJavaType();

            if (propertyType.equals(Integer.class)) {
                restrictions.add(getDefaultFilterIntegerRestriction(criteriaBuilder, path, (String) value));
            } else if (propertyType.equals(String.class)) {
                restrictions.add(getDefaultFilterStringRestriction(criteriaBuilder, path, (String) value));
            } else if (propertyType.isEnum()) {
                restrictions.add(criteriaBuilder.equal(path, value));
            } else {
                throw new IllegalArgumentException();
            }
        }

        Predicate[] predicates = new Predicate[restrictions.size()];

        for (int i = 0; i < restrictions.size(); i++) {
            predicates[i] = (Predicate) restrictions.get(i);
        }

        return criteriaBuilder.and(predicates);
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
        Map<String,Join<?,?>> joins = new HashMap<>();

        if (typeClass.equals(Atom.class)) {
            Join<Object, Object> bibliographyDatumJoin = root.join("bibliographyDatum", JoinType.LEFT);

            joins.put("bibliographyDatum", bibliographyDatumJoin);
            joins.put("bibliographyDatum.bibliography", bibliographyDatumJoin.join("bibliography", JoinType.LEFT));
            joins.put("dating", root.join("dating", JoinType.LEFT));
            joins.put("grammCat", root.join("grammCat", JoinType.LEFT));
            joins.put("langGeo", root.join("langGeo", JoinType.LEFT));
            joins.put("sense", root.join("sense", JoinType.INNER));
        } else if (typeClass.equals(IiifInventory.class)) {
            joins.put("langGeo", root.join("langGeo", JoinType.LEFT));
            joins.put("sector", root.join("sector", JoinType.INNER));
        } else if (typeClass.equals(Molecule.class)) {
            // allow molecules to have no base atom or atom at all
            Join<Object, Object> baseAtomJoin = root.join("baseAtom", JoinType.LEFT);

            joins.put("baseAtom", baseAtomJoin);
            joins.put("baseAtom.bibliographyDatum", baseAtomJoin.join("bibliographyDatum", JoinType.LEFT));
            joins.put("baseAtom.dating", baseAtomJoin.join("dating", JoinType.LEFT));
            joins.put("baseAtom.grammCat", baseAtomJoin.join("grammCat", JoinType.LEFT));
            joins.put("baseAtom.langGeo", baseAtomJoin.join("langGeo", JoinType.LEFT));
            joins.put("baseAtom.sense", baseAtomJoin.join("sense", JoinType.INNER));
        } else if (typeClass.equals(Stamp.class)) {
            joins.put("supplements", root.joinList("supplements"));
        }

        return (joins.isEmpty()) ? null : joins;
    }

    /**
     * Returns an automatically created list of order objects for a property string.
     *
     * @param criteriaBuilder constructor for criteria queries
     * @param root            query root referencing entities
     * @param joins           map of joins
     * @param property        sort property
     * @param isAscending     sort direction
     * @return A list of order objects.
     */
    @SuppressWarnings("unused")
    public static List<Order> getOrder(CriteriaBuilder criteriaBuilder, Root<?> root, Map<String, Join<?, ?>> joins,
                                       String property, Boolean isAscending) {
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
        } else if (Array.getLength(splitProperty) == 3) {
            Join<?, ?> join = joins.get(splitProperty[0] + "." + splitProperty[1]);

            if (join != null) {
                expression = join.get(splitProperty[2]);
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
