---
id: hmget
sidebar_position: 14
title: HMGET
description: "dbVisitor Redis HMGET. Read multiple fields in the requested order. Syntax — HMGET key field [field ...]. ResultSet — VALUE field, STRING type."
keywords: ["dbVisitor", "HMGET", "Redis", "hash", "ResultSet", "JDBC"]
---

:::info[Note]
Official reference: [HMGET](https://redis.io/docs/latest/commands/hmget/).
:::

Read multiple fields in the requested order.

## Syntax {#syntax}

```text
HMGET key field [field ...]
```

One row per requested field, in argument order. Missing fields return null; there is no field-name column.

## Results {#results}

| Return | Rows | Content |
| --- | --- | --- |
| ResultSet | multiple | VALUE field, STRING type |

## Example {#example}

```text
HSET demo:user name mali age 18
HMGET demo:user age name
```
