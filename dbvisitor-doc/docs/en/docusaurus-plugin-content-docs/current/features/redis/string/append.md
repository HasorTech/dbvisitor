---
id: append
sidebar_position: 7
title: APPEND
description: "dbVisitor Redis APPEND. Append text to a string. Syntax — APPEND key value. ResultSet — RESULT field, LONG type."
keywords: ["dbVisitor", "APPEND", "Redis", "string", "ResultSet", "JDBC"]
---

:::info[Note]
Official reference: [APPEND](https://redis.io/docs/latest/commands/append/).
:::

Append text to a string.

## Syntax {#syntax}

```text
APPEND key value
```

## Results {#results}

| Return | Rows | Content |
| --- | --- | --- |
| ResultSet | 1 | RESULT field, LONG type |

## Example {#example}

```text
SET demo:message hello
APPEND demo:message world
```
