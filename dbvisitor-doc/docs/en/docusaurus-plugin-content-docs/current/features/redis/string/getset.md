---
id: getset
sidebar_position: 11
title: GETSET
description: "dbVisitor Redis GETSET. Replace a string and return its previous value. Syntax — GETSET key value. ResultSet — VALUE field, STRING type."
keywords: ["dbVisitor", "GETSET", "Redis", "string", "ResultSet", "JDBC"]
---

:::info[Note]
Official reference: [GETSET](https://redis.io/docs/latest/commands/getset/).
:::

Replace a string and return its previous value.

## Syntax {#syntax}

```text
GETSET key value
```

A missing key returns one row with a null `VALUE`.

New code can use [SET ... GET](set.md), with expiration options when needed.

## Results {#results}

| Return | Rows | Content |
| --- | --- | --- |
| ResultSet | 1 | VALUE field, STRING type |

## Example {#example}

```text
SET demo:message hello
GETSET demo:message world
```
