/*
 * Copyright 2015-2022 the original author or authors.
 *
 * Licensed under the Apache License, Version 2.0.
 * See the LICENSE.txt file for the full license.
 * https://www.apache.org/licenses/LICENSE-2.0
 */
package net.hasor.dbvisitor.mapping.def;
import net.hasor.cobble.StringUtils;
import net.hasor.dbvisitor.dynamic.DynamicParsed;
import net.hasor.dbvisitor.dynamic.DynamicSql;

/** 注册时解析动态名称。映射只保留表达式，不保存本次操作的实际名称。 */
public final class DynamicTableDef {
    private final DynamicSql catalog;
    private final DynamicSql schema;
    private final DynamicSql table;

    public DynamicTableDef(String catalog, String schema, String table) {
        this.catalog = StringUtils.isBlank(catalog) ? null : DynamicParsed.getParsedSql(catalog);
        this.schema = StringUtils.isBlank(schema) ? null : DynamicParsed.getParsedSql(schema);
        this.table = StringUtils.isBlank(table) ? null : DynamicParsed.getParsedSql(table);
    }

    public void validateStaticNames(Class<?> entityType, String catalog, String schema, String table) {
        if (this.catalog != null && StringUtils.isNotBlank(catalog)) {
            throw new IllegalArgumentException(entityType.getName() + " cannot specify both catalog and dynamicCatalog.");
        }
        if (this.schema != null && StringUtils.isNotBlank(schema)) {
            throw new IllegalArgumentException(entityType.getName() + " cannot specify both schema and dynamicSchema.");
        }
        if (this.table != null && StringUtils.isNotBlank(table)) {
            throw new IllegalArgumentException(entityType.getName() + " cannot specify both table (or value) and dynamicTable.");
        }
    }

    public DynamicSql getCatalog() {
        return this.catalog;
    }

    public DynamicSql getSchema() {
        return this.schema;
    }

    public DynamicSql getTable() {
        return this.table;
    }
}
