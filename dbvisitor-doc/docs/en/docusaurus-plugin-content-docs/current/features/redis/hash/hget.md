---
id: hget
sidebar_position: 9
title: HGET
description: "dbVisitor Redis HGET. Read one hash field. Syntax — HGET key field. ResultSet — VALUE field, STRING type."
keywords: ["dbVisitor", "HGET", "Redis", "hash", "ResultSet", "JDBC"]
---

:::info[Note]
Official reference: [HGET](https://redis.io/docs/latest/commands/hget/).
:::

Read one hash field.

## Syntax {#syntax}

```text
HGET key field
```

A missing field returns one row with a null `VALUE`.

## Results {#results}

| Return | Rows | Content |
| --- | --- | --- |
| ResultSet | 1 | VALUE field, STRING type |

## Example {#example}

```text
HSET demo:user name mali
HGET demo:user name
```
