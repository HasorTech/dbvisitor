/*
 * Copyright 2015-2022 the original author or authors.
 *
 * Licensed under the Apache License, Version 2.0.
 * See the LICENSE.txt file for the full license.
 * https://www.apache.org/licenses/LICENSE-2.0
 */
package net.hasor.dbvisitor.mapping;
import java.util.function.Supplier;
import net.hasor.dbvisitor.dialect.SqlDialect;
import net.hasor.dbvisitor.dynamic.SqlArgSource;

/**
 * <resultMap> or <mapper>
 * @author 赵永春 (zyc@hasor.net)
 * @version 2021-06-21
 */
public class Options {
    private String                 catalog;
    private String                 schema;
    private Boolean                autoMapping;
    private Boolean                mapUnderscoreToCamelCase;
    private Boolean                caseInsensitive;
    private Boolean                useDelimited;
    private SqlDialect             dialect;
    private Boolean                ignoreNonExistStatement;
    private Supplier<SqlArgSource> dynamicTableArgSource;

    public Options() {
    }

    public Options(Options options) {
        if (options != null) {
            this.dynamicTableArgSource = options.dynamicTableArgSource;
            this.catalog = options.catalog;
            this.schema = options.schema;
            this.autoMapping = options.autoMapping;
            this.mapUnderscoreToCamelCase = options.mapUnderscoreToCamelCase;
            this.caseInsensitive = options.caseInsensitive;
            this.useDelimited = options.useDelimited;
            this.dialect = options.dialect;
            this.ignoreNonExistStatement = options.ignoreNonExistStatement;
        }
    }

    public static Options of() {
        return new Options();
    }

    public static Options of(Options options) {
        return new Options(options);
    }

    @Override
    public String toString() {
        String dialect = this.dialect == null ? null : this.dialect.getClass().getName();
        String key = autoMapping + "," + //
                this.mapUnderscoreToCamelCase + "," +//
                this.caseInsensitive + "," +//
                this.useDelimited + "," +//
                this.ignoreNonExistStatement + "," +//
                dialect;
        return "Options[" + key + "]";
    }

    /** 每次构建动态表命令时取得一份业务参数，批量写入共用同一份。 */
    public Supplier<SqlArgSource> getDynamicTableArgSource() {
        return this.dynamicTableArgSource;
    }

    public void setDynamicTableArgSource(Supplier<SqlArgSource> source) {
        this.dynamicTableArgSource = source;
    }

    public Options dynamicTableArgSource(Supplier<SqlArgSource> source) {
        this.setDynamicTableArgSource(source);
        return this;
    }

    public String getCatalog() {
        return this.catalog;
    }

    public void setCatalog(String catalog) {
        this.catalog = catalog;
    }

    public Options catalog(String catalog) {
        setCatalog(catalog);
        return this;
    }

    public String getSchema() {
        return this.schema;
    }

    public void setSchema(String schema) {
        this.schema = schema;
    }

    public Options schema(String schema) {
        setSchema(schema);
        return this;
    }

    public Boolean getAutoMapping() {
        return this.autoMapping;
    }

    public void setAutoMapping(Boolean autoMapping) {
        this.autoMapping = autoMapping;
    }

    public Options autoMapping(Boolean autoMapping) {
        setAutoMapping(autoMapping);
        return this;
    }

    public Boolean getMapUnderscoreToCamelCase() {
        return this.mapUnderscoreToCamelCase;
    }

    public void setMapUnderscoreToCamelCase(Boolean mapUnderscoreToCamelCase) {
        this.mapUnderscoreToCamelCase = mapUnderscoreToCamelCase;
    }

    public Options mapUnderscoreToCamelCase(Boolean mapUnderscoreToCamelCase) {
        setMapUnderscoreToCamelCase(mapUnderscoreToCamelCase);
        return this;
    }

    public Boolean getCaseInsensitive() {
        return this.caseInsensitive;
    }

    public void setCaseInsensitive(Boolean caseInsensitive) {
        this.caseInsensitive = caseInsensitive;
    }

    public Options caseInsensitive(Boolean caseInsensitive) {
        setCaseInsensitive(caseInsensitive);
        return this;
    }

    public SqlDialect getDialect() {
        return this.dialect;
    }

    public void setDialect(SqlDialect dialect) {
        this.dialect = dialect;
    }

    public Options dialect(SqlDialect dialect) {
        setDialect(dialect);
        return this;
    }

    public Boolean getUseDelimited() {
        return this.useDelimited;
    }

    public void setUseDelimited(Boolean useDelimited) {
        this.useDelimited = useDelimited;
    }

    public Options useDelimited(Boolean useDelimited) {
        setUseDelimited(useDelimited);
        return this;
    }

    public Boolean getIgnoreNonExistStatement() {
        return this.ignoreNonExistStatement;
    }

    public void setIgnoreNonExistStatement(Boolean ignoreNonExistStatement) {
        this.ignoreNonExistStatement = ignoreNonExistStatement;
    }

    public Options ignoreNonExistStatement(Boolean ignoreNonExistStatement) {
        setIgnoreNonExistStatement(ignoreNonExistStatement);
        return this;
    }
}
