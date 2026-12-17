/*
 * Copyright 2015-2022 the original author or authors.
 *
 * Licensed under the Apache License, Version 2.0.
 * See the LICENSE.txt file for the full license.
 * https://www.apache.org/licenses/LICENSE-2.0
 */
package net.hasor.dbvisitor.lambda;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Map;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.atomic.AtomicInteger;
import javax.sql.DataSource;
import net.hasor.dbvisitor.dialect.provider.H2Dialect;
import net.hasor.dbvisitor.dynamic.QueryContext;
import net.hasor.dbvisitor.dynamic.SqlArgSource;
import net.hasor.dbvisitor.dynamic.SqlBuilder;
import net.hasor.dbvisitor.dynamic.args.MapSqlArgSource;
import net.hasor.dbvisitor.dynamic.rule.SqlRule;
import net.hasor.dbvisitor.mapping.Column;
import net.hasor.dbvisitor.mapping.Options;
import net.hasor.dbvisitor.mapping.Table;
import net.hasor.dbvisitor.session.Configuration;
import net.hasor.dbvisitor.session.Session;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class DynamicTableTest {
    @Table(dynamicTable = "ORDERS_${context.tenantId % 4}")
    public static class Row {
        @Column(value = "ID", primary = true)
        private int id;

        public int getId() {
            return this.id;
        }

        public void setId(int id) {
            this.id = id;
        }
    }

    @Table(dynamicCatalog = "DB_${context.region}", dynamicSchema = "APP_${context.tenantId}", dynamicTable = "@{macro,orders}", useDelimited = true)
    public static class Qualified extends Row {
    }

    @Table("STATIC_TABLE")
    public static class StaticRow {
        @Column("ID")
        public int id;
    }

    @Table(value = "ORDERS", dynamicSchema = "APP_${context.tenantId}", catalog = "DB", useDelimited = true)
    public static class TenantRow extends Row {
    }

    @Table(catalog = "DB", dynamicCatalog = "DB_${context.tenantId}")
    public static class CatalogConflict {
    }

    @Table(schema = "APP", dynamicSchema = "APP_${context.tenantId}")
    public static class SchemaConflict {
    }

    @Table(table = "ORDERS", dynamicTable = "ORDERS_${context.tenantId}")
    public static class TableConflict {
    }

    @Table(value = "ORDERS", dynamicTable = "ORDERS_${context.tenantId}")
    public static class AliasConflict {
    }

    @Table(dynamicTable = "USERS_${this.name}")
    public static class User {
        @Column(primary = true)
        private int    id;
        private String name;
        private String label;

        public int getId() {
            return this.id;
        }

        public void setId(int id) {
            this.id = id;
        }

        public String getName() {
            return this.name;
        }

        public void setName(String name) {
            this.name = name;
        }

        public String getLabel() {
            return this.label;
        }

        public void setLabel(String label) {
            this.label = label;
        }
    }

    @Test
    public void singleEntityAndMapReachDynamicTable() throws Exception {
        try (Connection conn = DriverManager.getConnection("jdbc:h2:mem:entity_route")) {
            conn.createStatement().execute("create table USERS_EU(id int primary key, name varchar, label varchar)");
            var base = new Configuration().newSession(conn).createBaseMapper(User.class);
            User user = new User();
            user.id = 1;
            user.name = "EU";
            user.label = "first";
            assertEquals(1, base.insert(user));
            assertEquals(1, base.countBySample(user));
            user.label = "second";
            assertEquals(1, base.update(user));
            assertEquals("second", base.loadBy(user).label);
            assertEquals(1, base.delete(user));
            assertEquals(1, base.upsert(user));
            assertEquals(1, base.upsert(user));
            assertEquals(1, base.delete(user));

            Map<String, Object> row = Map.of("id", 2, "name", "EU", "label", "third");
            assertEquals(1, base.insert().asMap().applyMap(row).executeSumResult());
            assertEquals(1, base.query().eqBySampleMap(row).queryForCount());
            assertEquals(1, base.updateByMap(Map.of("id", 2, "name", "EU", "label", "fourth")));
            assertEquals("fourth", base.loadBy(row).label);
            assertEquals(1, base.deleteByMap(row));
            assertEquals(1, base.upsertByMap(row));
            assertEquals(1, base.upsertByMap(row));
            assertEquals(1, base.deleteByMap(row));
        }
    }

    @Test
    public void missingOrAmbiguousEntityCannotRouteByName() throws Exception {
        var lambda = new LambdaTemplate((DataSource) null, Options.of().dialect(H2Dialect.DEFAULT));
        User eu = new User();
        eu.name = "EU";
        User us = new User();
        us.name = "US";
        var query = lambda.query(User.class).eqBySample(eu);
        assertTrue(query.getBoundSql().getSqlString().contains("USERS_EU"));
        assertThrows(SQLException.class, () -> query.eqBySample(us).getBoundSql());
        assertThrows(SQLException.class, () -> query.reset().getBoundSql());
        assertTrue(query.reset().eqBySample(us).getBoundSql().getSqlString().contains("USERS_US"));
        assertThrows(SQLException.class, () -> lambda.insert(User.class).applyEntity(eu, us).getBoundSql());
    }

    @Test
    public void useContextWhenThereIsNoEntity() throws Exception {
        Configuration config = new Configuration(Options.of().dialect(H2Dialect.DEFAULT).dynamicTableArgSource(() -> new MapSqlArgSource(Map.of("region", "EU", "tenantId", 7, "command", "SHADOW"))));
        config.addMacro("orders", "ORDERS_${this == null ? context.tenantId : this.id}_${context.command}");
        var lambda = config.newLambda((DataSource) null);
        assertTrue(lambda.query(Qualified.class).getBoundSql().getSqlString().contains("ORDERS_7_SELECT"));
        assertTrue(lambda.insert(Qualified.class).applyMap(Map.of("id", 8)).getBoundSql().getSqlString().contains("ORDERS_8_INSERT"));
        config.addMacro("orders", "ORDERS_${tenantId}");
        assertThrows(SQLException.class, () -> lambda.query(Qualified.class).getBoundSql());
    }

    @Test
    public void staticTableAndDynamicSchema() throws Exception {
        Options options = Options.of().dialect(H2Dialect.DEFAULT).dynamicTableArgSource(() -> new MapSqlArgSource(Map.of("tenantId", 7)));
        LambdaTemplate lambda = new LambdaTemplate((DataSource) null, options);
        var sql = lambda.query(TenantRow.class).getBoundSql();
        assertTrue(sql.getSqlString().contains("\"DB\".\"APP_7\".\"ORDERS\""));
        assertTrue(lambda.getRegistry().findByEntity(TenantRow.class).getPropertyByName("id").isPrimaryKey());
    }

    @Test
    public void conflictingAnnotationNamesFailOnRegistration() {
        var registry = new Configuration().getMappingRegistry();
        assertTrue(assertThrows(IllegalArgumentException.class, () -> registry.loadEntityToSpace(CatalogConflict.class)).getMessage().contains("dynamicCatalog"));
        assertTrue(assertThrows(IllegalArgumentException.class, () -> registry.loadEntityToSpace(SchemaConflict.class)).getMessage().contains("dynamicSchema"));
        assertTrue(assertThrows(IllegalArgumentException.class, () -> registry.loadEntityToSpace(TableConflict.class)).getMessage().contains("dynamicTable"));
        assertTrue(assertThrows(IllegalArgumentException.class, () -> registry.loadEntityToSpace(AliasConflict.class)).getMessage().contains("dynamicTable"));
        assertThrows(IllegalArgumentException.class, () -> registry.loadEntityAsTable(Row.class, "ORDERS"));
        assertThrows(IllegalArgumentException.class, () -> registry.loadEntityAsTable(TenantRow.class, "DB", "APP", "ORDERS"));
    }

    @Test
    public void conflictingXmlNamesFailOnRegistration() {
        for (String name : new String[] { "catalog", "schema", "table" }) {
            String dynamic = "dynamic" + Character.toUpperCase(name.charAt(0)) + name.substring(1);
            String xml = """
                    <!DOCTYPE mapper PUBLIC "-//dbvisitor.net//DTD Mapper 1.0//EN" "https://www.dbvisitor.net/schema/dbvisitor-mapper.dtd">
                    <mapper namespace="conflict">
                        <entity type="%s" catalog="DB" schema="APP" table="ORDERS" %s="name_${context.tenantId}"/>
                    </mapper>
                    """.formatted(Row.class.getName(), dynamic);
            var registry = new Configuration().getMappingRegistry();
            var error = assertThrows(IOException.class, () -> registry.loadMapping("conflict", new ByteArrayInputStream(xml.getBytes(StandardCharsets.UTF_8))));
            assertTrue(error.getMessage().contains(dynamic), error.getMessage());
        }
    }

    @Test
    public void crudAndReusedBuilders() throws Exception {
        try (Connection conn = DriverManager.getConnection("jdbc:h2:mem:dynamic_crud")) {
            conn.createStatement().execute("create table ORDERS_1(ID int); create table ORDERS_2(ID int)");
            AtomicInteger tenant = new AtomicInteger(5);
            AtomicInteger calls = new AtomicInteger();
            Options options = Options.of().dynamicTableArgSource(() -> {
                calls.incrementAndGet();
                return new MapSqlArgSource(Map.of("tenantId", tenant.get()));
            });
            Session session = new Configuration(Options.of(options)).newSession(conn);
            var base = session.createBaseMapper(Row.class);
            var query = base.query();
            Row row = new Row();
            row.setId(41);
            assertEquals(1, base.insert(row));
            assertEquals(41, query.queryForObject().getId());
            tenant.set(6);
            assertEquals(0, query.queryForCount());
            assertEquals(2, base.insert().asMap().applyMap(Map.of("id", 42), Map.of("id", 43)).executeSumResult());
            assertEquals(4, calls.get());
            assertEquals(2, session.lambda().query("Row").asMap().queryForCount());
            assertEquals(1, base.update().allowUpdateKey().eq(Row::getId, 42).updateTo(Row::getId, 44).doUpdate());
            assertEquals(1, base.delete().eq(Row::getId, 43).doDelete());
            assertEquals(44, query.queryForObject().getId());
            tenant.set(5);
            assertEquals(41, query.queryForObject().getId());
            assertEquals(9, calls.get());
            assertEquals("Row", session.getConfiguration().findByEntity(Row.class).getTable());
            assertNull(session.lambda().getRegistry().findByTable("ORDERS_1"));
            assertEquals(1, session.lambda().queryFreedom(null, null, "ORDERS_2").queryForCount());
            assertEquals(44, session.jdbc().queryForInt("select ID from ORDERS_2"));
            assertEquals(9, calls.get());
            assertEquals(1, base.query().asMap().initPage(1, 0).queryForList().size());
            assertEquals(10, calls.get());
            assertEquals(1, query.reset().queryForLargeCount());
            assertEquals(11, calls.get());
            assertEquals(41, base.query().asMap().queryForObject().get("id"));
            assertEquals(12, calls.get());
        }
    }

    @Test
    public void qualifiedNamesUseOneSourceAndOriginalMapping() throws Exception {
        AtomicInteger calls = new AtomicInteger();
        Configuration config = new Configuration();
        config.addMacro("orders", "${context.table}_${context.command}_${context.entityType.simpleName}");
        MapSqlArgSource source = new MapSqlArgSource(Map.of("tenantId", 5, "region", "EU", "table", "SHADOW"));
        config.setOptions(Options.of().dialect(H2Dialect.DEFAULT).dynamicTableArgSource(() -> {
            calls.incrementAndGet();
            return source;
        }));
        LambdaTemplate lambda = config.newLambda((DataSource) null);
        assertSame(config.getOptions(), lambda.getRegistry().getGlobalOptions());
        var query = lambda.query(Qualified.class);
        assertEquals(0, calls.get());
        assertTrue(query.getBoundSql().getSqlString().contains("\"DB_EU\".\"APP_5\".\"Qualified_SELECT_Qualified\""));
        assertEquals(1, calls.get());
        assertEquals("SHADOW", source.getValue("table"));
        assertTrue(lambda.delete(Qualified.class).allowEmptyWhere().getBoundSql().getSqlString().contains("Qualified_DELETE_Qualified"));
        assertEquals(2, calls.get());
    }

    @Test
    public void commandRoutesReadsAndWrites() throws Exception {
        Configuration config = new Configuration(Options.of().dialect(H2Dialect.DEFAULT));
        config.addMacro("orders", "${context.command == 'SELECT' ? 'READ_ORDERS' : 'WRITE_ORDERS'}");
        config.getOptions().dynamicTableArgSource(() -> new MapSqlArgSource(Map.of("tenantId", 5, "region", "EU")));
        LambdaTemplate lambda = config.newLambda((DataSource) null);
        assertTrue(lambda.query(Qualified.class).getBoundSql().getSqlString().contains("READ_ORDERS"));
        assertTrue(lambda.delete(Qualified.class).allowEmptyWhere().getBoundSql().getSqlString().contains("WRITE_ORDERS"));
        config.addMacro("orders", "${context.command.equalsIgnoreCase('Select') ? 'READ_ORDERS' : 'WRITE_ORDERS'}");
        assertTrue(lambda.query(Qualified.class).getBoundSql().getSqlString().contains("READ_ORDERS"));
    }

    @Test
    public void xmlStaticSchemaAndDynamicTable() throws Exception {
        Configuration config = new Configuration(Options.of().dialect(H2Dialect.DEFAULT));
        String xml = """
                <!DOCTYPE mapper PUBLIC "-//dbvisitor.net//DTD Mapper 1.0//EN" "https://www.dbvisitor.net/schema/dbvisitor-mapper.dtd">
                <mapper namespace="archive">
                    <entity type="%s" schema="BASE" dynamicTable="LOG_${context.command}" useDelimited="true">
                        <mapping column="ID" property="id"/>
                    </entity>
                </mapper>
                """.formatted(Row.class.getName());
        config.getMappingRegistry().loadMapping("archive", new ByteArrayInputStream(xml.getBytes(StandardCharsets.UTF_8)));
        try (Connection conn = DriverManager.getConnection("jdbc:h2:mem:archive")) {
            conn.createStatement().execute("create schema BASE; create table BASE.\"LOG_SELECT\"(ID int); insert into BASE.\"LOG_SELECT\" values (77)");
            var base = config.newSession(conn).createBaseMapper(Row.class, "archive");
            assertEquals(77, base.query().queryForObject().getId());
            assertTrue(base.update().eq("id", 1).updateTo(Row::getId, 2).getBoundSql().getSqlString().contains("LOG_UPDATE"));
            assertTrue(base.insert().applyMap(Map.of("id", 1)).getBoundSql().getSqlString().contains("LOG_INSERT"));
            assertTrue(base.delete().eq("id", 1).getBoundSql().getSqlString().contains("LOG_DELETE"));
        }
    }

    @Test
    public void standaloneOptionsAndRules() throws Exception {
        Options options = Options.of().dialect(H2Dialect.DEFAULT).dynamicTableArgSource(() -> new MapSqlArgSource(Map.of("tenantId", 5)));
        LambdaTemplate offline = new LambdaTemplate((DataSource) null, options);
        assertTrue(offline.query(Row.class).apply("@{text,1=1}").getBoundSql().getSqlString().contains("ORDERS_1"));
        try (Connection conn = DriverManager.getConnection("jdbc:h2:mem:standalone")) {
            LambdaTemplate direct = new LambdaTemplate(conn, options);
            assertSame(options, direct.jdbc().getQueryContext().options());
            assertTrue(direct.query(Row.class).apply("@{text,1=1}").getBoundSql().getSqlString().contains("1=1"));
            assertTrue(new LambdaTemplate(direct.jdbc()).query(Row.class).getBoundSql().getSqlString().contains("ORDERS_1"));
        }
    }

    @Test
    public void staticMappingAndDefaultsDoNotConsultBusinessSource() throws Exception {
        Options options = Options.of().dialect(H2Dialect.DEFAULT).dynamicTableArgSource(() -> {
            throw new AssertionError("Static mappings must skip dynamic resolution");
        });
        LambdaTemplate lambda = new LambdaTemplate((DataSource) null, options);
        assertTrue(lambda.query(StaticRow.class).getBoundSql().getSqlString().contains("STATIC_TABLE"));
        assertTrue(lambda.queryFreedom(null, null, "RAW").getBoundSql().getSqlString().contains("RAW"));
    }

    @Test
    public void sharedMappingDoesNotLeakBetweenThreads() throws Exception {
        ThreadLocal<Integer> tenant = new ThreadLocal<>();
        Options options = Options.of().dialect(H2Dialect.DEFAULT).dynamicTableArgSource(() -> new MapSqlArgSource(Map.of("tenantId", tenant.get())));
        LambdaTemplate lambda = new LambdaTemplate((DataSource) null, options);
        lambda.getRegistry().loadEntityToSpace(Row.class);
        var pool = Executors.newFixedThreadPool(2);
        try {
            Future<?>[] tasks = new Future<?>[2];
            for (int i = 0; i < tasks.length; i++) {
                int id = i + 1;
                tasks[i] = pool.submit(() -> {
                    tenant.set(id);
                    try {
                        var query = lambda.query(Row.class);
                        for (int n = 0; n < 25; n++) {
                            assertTrue(query.getBoundSql().getSqlString().contains("ORDERS_" + id));
                        }
                    } finally {
                        tenant.remove();
                    }
                    return null;
                });
            }
            for (Future<?> task : tasks) {
                task.get();
            }
        } finally {
            pool.shutdownNow();
        }
    }

    @Test
    public void customRuleAndMacroShareTheBusinessContext() throws Exception {
        Configuration config = new Configuration(Options.of().dialect(H2Dialect.DEFAULT));
        config.getOptions().setDynamicTableArgSource(() -> new MapSqlArgSource(Map.of("region", "US", "tenantId", 9)));
        config.addMacro("orders", "@{shard,table}");
        config.addSqlRule("shard", new SqlRule() {
            @Override
            public boolean test(SqlArgSource data, QueryContext context, String activeExpr) {
                return ((SqlArgSource) data.getValue("context")).hasValue(activeExpr);
            }

            @Override
            public void executeRule(SqlArgSource data, QueryContext context, SqlBuilder builder, String activeExpr, String ruleValue) {
                SqlArgSource bindings = (SqlArgSource) data.getValue("context");
                assertFalse(data.hasValue("tenantId"));
                assertFalse(data.hasValue("operation"));
                assertEquals("SELECT", bindings.getValue("command"));
                builder.appendSql(bindings.getValue(activeExpr) + "_" + bindings.getValue("tenantId"));
            }
        });
        var lambda = config.newLambda((DataSource) null);
        var sql = lambda.query(Qualified.class).asMap().getBoundSql();
        assertTrue(sql.getSqlString().contains("\"DB_US\".\"APP_9\".\"Qualified_9\""));
        assertEquals(0, sql.getArgs().length);
    }

    @Test
    public void invalidTableFailsBeforeExecution() throws Exception {
        Options options = Options.of().dialect(H2Dialect.DEFAULT);
        LambdaTemplate lambda = new LambdaTemplate((DataSource) null, options);
        assertThrows(SQLException.class, () -> lambda.query(Row.class).getBoundSql());
        options.setDynamicTableArgSource(() -> null);
        assertThrows(SQLException.class, () -> lambda.query(Row.class).getBoundSql());
        Configuration config = new Configuration(Options.of().dialect(H2Dialect.DEFAULT).dynamicTableArgSource(() -> new MapSqlArgSource(Map.of("region", "EU", "tenantId", 3))));
        var query = config.newLambda((DataSource) null).query(Qualified.class);
        for (String bad : new String[] { "ORDERS_#{context.tenantId}", "a.b", "a --", "a;drop table b", "${null}", "@{iftext,false,ORDERS}" }) {
            config.addMacro("orders", bad);
            assertThrows(SQLException.class, query::getBoundSql, bad);
        }
    }
}
