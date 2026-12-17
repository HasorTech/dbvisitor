/*
 * Copyright 2015-2022 the original author or authors.
 *
 * Licensed under the Apache License, Version 2.0.
 * See the LICENSE.txt file for the full license.
 * https://www.apache.org/licenses/LICENSE-2.0
 */
package net.hasor.dbvisitor.lambda.core;
import java.sql.SQLException;
import java.util.Locale;
import java.util.function.Supplier;
import java.util.regex.Pattern;
import net.hasor.dbvisitor.dialect.SqlCommandBuilder;
import net.hasor.dbvisitor.dynamic.*;
import net.hasor.dbvisitor.dynamic.args.BindSqlArgSource;
import net.hasor.dbvisitor.dynamic.args.StackSqlArgSource;
import net.hasor.dbvisitor.mapping.def.DynamicTableDef;
import net.hasor.dbvisitor.mapping.def.TableMapping;

/** 一次命令构建使用的物理名称，不能写回共享的 TableMapping。 */
public final class DynamicTableName {
    private static final Pattern IDENTIFIER = Pattern.compile("[\\p{L}_][\\p{L}\\p{N}_]*");
    private final        String  catalog;
    private final        String  schema;
    private final        String  table;

    DynamicTableName(TableMapping<?> mapping, DynamicTableDef dynamic, QueryType command, Object entity, Supplier<SqlArgSource> supplier, QueryContext context) throws SQLException {
        SqlArgSource business = supplier == null ? new BindSqlArgSource() : supplier.get();
        if (business == null) {
            throw new SQLException("Dynamic table argument source returned null.");
        }

        StackSqlArgSource bindings = new StackSqlArgSource(business) {
            @Override
            public Object getValue(String name) {
                if (!hasValue(name)) {
                    throw new IllegalArgumentException("Missing dynamic table argument: " + name);
                }
                Object value = super.getValue(name);
                if (value == null && !this.bindValues.containsKey(name)) {
                    throw new IllegalArgumentException("Null dynamic table argument: " + name);
                }
                return value;
            }
        };
        BindSqlArgSource args = new BindSqlArgSource() {
            @Override
            public Object getValue(String name) {
                if (!hasValue(name)) {
                    throw new IllegalArgumentException("Unknown dynamic table variable: " + name);
                }
                return super.getValue(name);
            }
        };
        try {
            bindings.putValue("catalog", mapping.getCatalog());
            bindings.putValue("schema", mapping.getSchema());
            bindings.putValue("table", mapping.getTable());
            bindings.putValue("entityType", mapping.entityType());
            bindings.putValue("command", command.name().toUpperCase(Locale.ROOT));
            args.putValue("context", bindings);
            args.putValue("this", entity);
            this.catalog = resolve("catalog", mapping.getCatalog(), dynamic.getCatalog(), args, context);
            this.schema = resolve("schema", mapping.getSchema(), dynamic.getSchema(), args, context);
            this.table = resolve("table", mapping.getTable(), dynamic.getTable(), args, context);
        } finally {
            bindings.cleanupParameters();
        }
    }

    private String resolve(String part, String original, DynamicSql expression, SqlArgSource args, QueryContext context) throws SQLException {
        if (expression == null) {
            return original;
        }
        SqlBuilder builder = new SqlBuilder() {
            @Override
            public void appendInjection(Object value) {
                if (value == null) {
                    throw new IllegalArgumentException("Null dynamic " + part + " expression.");
                }
                super.appendInjection(value);
            }
        };
        try {
            expression.buildQuery(args, context, builder);
        } catch (RuntimeException e) {
            throw new SQLException("Cannot resolve dynamic " + part + " for " + original, e);
        }
        String name = builder.getSqlString();
        if (builder.getArgs().length != 0 || !builder.getResultArgs().isEmpty() || !IDENTIFIER.matcher(name).matches()) {
            throw new SQLException("Expected a single identifier without SQL parameters for dynamic " + part + ".");
        }
        return name;
    }

    void apply(SqlCommandBuilder builder) {
        builder.setTable(this.catalog, this.schema, this.table);
    }
}
