package leiapp.data;

import leiapp.entity.bibliography.composite.CompositeBibliography;
import leiapp.entity.bibliography.composite.public1.PublicCompositeBibliography1;
import leiapp.entity.bibliography.composite.public2.PublicCompositeBibliography2;
import org.hibernate.boot.model.relational.Namespace;
import org.hibernate.boot.model.relational.Sequence;
import org.hibernate.mapping.Table;
import org.hibernate.tool.schema.internal.DefaultSchemaFilter;

/**
 * A schema filter provider to prevent materialized views to re-created as tables automatically.
 */
public class SchemaFilterProvider implements org.hibernate.tool.schema.spi.SchemaFilterProvider {
    /**
     * Returns a create filter.
     *
     * @return A schema filter.
     */
    @Override
    public org.hibernate.tool.schema.spi.SchemaFilter getCreateFilter() {
        return SchemaFilter.INSTANCE;
    }

    /**
     * Returns a drop filter.
     *
     * @return A schema filter.
     */
    @Override
    public org.hibernate.tool.schema.spi.SchemaFilter getDropFilter() {
        return SchemaFilter.INSTANCE;
    }

    /**
     * Returns a migrate filter.
     *
     * @return A schema filter.
     */
    @Override
    public org.hibernate.tool.schema.spi.SchemaFilter getMigrateFilter() {
        return SchemaFilter.INSTANCE;
    }

    /**
     * Returns a validate filter.
     *
     * @return A schema filter.
     */
    @Override
    public org.hibernate.tool.schema.spi.SchemaFilter getValidateFilter() {
        return new DefaultSchemaFilter();
    }

    /**
     * A schema filter.
     */
    static class SchemaFilter implements org.hibernate.tool.schema.spi.SchemaFilter {
        /**
         * A schema filter instance.
         */
        public static final SchemaFilter INSTANCE = new SchemaFilter();

        /**
         * Includes all namespaces
         *
         * @param namespace a namespace
         * @return A boolean value.
         */
        @Override
        public boolean includeNamespace(Namespace namespace) {
            return true;
        }

        /**
         * Includes or excludes tables.
         *
         * @param table a table
         * @return A boolean value.
         */
        @Override
        public boolean includeTable(Table table) {
            javax.persistence.Table table1 = CompositeBibliography.class
                    .getAnnotation(javax.persistence.Table.class);
            javax.persistence.Table table2 = PublicCompositeBibliography2.class
                    .getAnnotation(javax.persistence.Table.class);
            javax.persistence.Table table3 = PublicCompositeBibliography1.class
                    .getAnnotation(javax.persistence.Table.class);

            return !table.getName().equals(table1.name()) && !table.getName().equals(table2.name())
                    && !table.getName().equals(table3.name());
        }

        /**
         * Includes all sequences.
         *
         * @param sequence a sequence
         * @return A boolean value.
         */
        @Override
        public boolean includeSequence(Sequence sequence) {
            return true;
        }
    }
}
