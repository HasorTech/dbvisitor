---
id: getdel
sidebar_position: 8
title: GETDEL
description: "dbVisitor Redis GETDEL. Read a string and delete its key. Syntax — GETDEL key. ResultSet — VALUE field, STRING type."
keywords: ["dbVisitor", "GETDEL", "Redis", "string", "ResultSet", "JDBC"]
---

:::info[Note]
Official reference: [GETDEL](https://redis.io/docs/latest/commands/getdel/).
:::

Read a string and delete its key.

## Syntax {#syntax}

```text
GETDEL key
```

A missing key returns one row with a null `VALUE`.

## Results {#results}

| Return | Rows | Content |
| --- | --- | --- |
| ResultSet | 1 | VALUE field, STRING type |

## Example {#example}

```text
SET demo:message hello
GETDEL demo:message
```
