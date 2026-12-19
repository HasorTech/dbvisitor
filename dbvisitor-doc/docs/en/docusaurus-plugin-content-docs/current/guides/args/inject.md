---
id: inject
sidebar_position: 4
title: 6.3 SQL Text Substitution
description: "Bind query values with PreparedStatement in dbVisitor and map sort options to an allowlist of SQL fragments to prevent SQL injection."
keywords: ["dbVisitor", "PreparedStatement", "OGNL", "ORDER BY", "SQL text substitution", "parameter binding", "allowlist", "SQL injection"]
---

<span id="sql-text-substitution" />

# 6.3 SQL Text Substitution

:::warning[Please note]
`${...}` substitutes text directly; it is not PreparedStatement binding. For table names, columns and ordering, map application allowlist choices to fixed SQL fragments rather than accepting raw user input.
:::

The query below binds the user ID as a [named argument](./named.md). The sort option selects one of two orderings defined by the application.

```text title='Example: Choose a sort fragment from an allowlist'
select * from users where id > #{id} order by ${order}
```

## Basic Usage {#basic-usage}

```java
String sortKey = "name";
String order = "name".equals(sortKey) ? "name desc" : "id asc";
Map<String, Object> args = CollectionUtils.asMap(
        "id", 2,
        "order", order
);
jdbcTemplate.queryForList("select * from users where id > #{id} order by ${order}", args);
```

The key `name` selects descending name order. Every other key selects ascending ID order. With the Builder API, [sort by entity properties](../core/lambda/order_by.md#multiple-columns) directly.

## Common Scenarios {#common-scenarios}

`${...}` is suitable for scenarios where the SQL structure itself needs to change dynamically, for example:

```text title='Dynamic table name'
select * from ${tableName} where id = #{id}
```

```text title='Dynamic column names'
select ${columns} from users where id = #{id}
```

```text title='Dynamic ordering'
select * from users order by ${orderBy}
```

## Difference from `#{...}` {#binding-vs-substitution}

| Syntax | Behavior | Safety |
|--------|----------|--------|
| `#{...}` | Generates a `?` placeholder and binds the argument value via PreparedStatement | Separates values from SQL structure; the application must still control SQL templates and OGNL expressions |
| `${...}` | Evaluates via OGNL and splices the result directly into the SQL string | **Unsafe**, SQL injection risk |

:::tip[Principle]
Prefer `#{...}`. Only use `${...}` when the SQL structure (table name, column name, ordering, etc.) needs to change dynamically.
:::
