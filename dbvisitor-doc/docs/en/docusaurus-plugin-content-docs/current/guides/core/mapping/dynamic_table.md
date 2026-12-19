---
id: dynamic_table
sidebar_position: 2.5
title: Dynamic Table Names
description: "Configure dynamic table names in @Table or XML to select a table by tenant or shard with BaseMapper and Lambda."
keywords: ["dbVisitor", "Dynamic Table Names", "Object Mapping", "Order", "orders_7", "Select a table by tenant", "Switch schemas with a fixed table name"]
---

# Dynamic Table Names

If each tenant has an orders table, one `Order` entity can map to `orders_7`, `orders_8`, and other tenant tables. BaseMapper and Lambda resolve the table name when they build SQL.

## Select a table by tenant {#select-a-table-by-tenant}

Set `dynamicTable` on `@Table` to define the naming expression.

```java
@Table(dynamicTable = "orders_${context.tenantId}")
public class Order {
    // Fields and accessors omitted
}
```

Supply the current tenant ID through `Options`. This query reads from `orders_7`.

```java
Configuration config = new Configuration();
config.getOptions().dynamicTableArgSource(() ->
        new MapSqlArgSource(Map.of("tenantId", 7)));

List<Order> orders = config.newLambda(dataSource).query(Order.class).queryForList();
```

In your application, replace `7` with a call that returns the current tenant ID. The supplier runs each time dbVisitor builds a command.

## Switch schemas with a fixed table name {#switch-schemas-with-a-fixed-table-name}

If every tenant uses a table named `orders`, change only the schema. Tenant 7 reads from `tenant_7.orders`.

```java
@Table(table = "orders", dynamicSchema = "tenant_${context.tenantId}")
```

The same mapping works in XML.

```xml
<entity type="com.example.Order" table="orders" dynamicSchema="tenant_${context.tenantId}"/>
```

Set `dynamicCatalog`, `dynamicSchema`, and `dynamicTable` independently. Choose one form per part. For example, setting both `table` and `dynamicTable` is invalid.

## Expression variables {#expression-variables}

| Expression | Meaning |
| --- | --- |
| `context.tenantId` | Tenant ID from the argument source |
| `context.command == 'SELECT'` | Tests for a query. Commands are `SELECT`, `INSERT`, `UPDATE`, and `DELETE` |
| `this.name` | The current entity’s `name` property or the corresponding Map entry |

`this` is `null` when no entity is available or when inserting multiple rows. Group batch inserts by target table and use `context` to select the table for each batch.

Each expression must produce one identifier. Use `${...}` to compute names. A `#{...}` bind parameter cannot stand in for a table name.
