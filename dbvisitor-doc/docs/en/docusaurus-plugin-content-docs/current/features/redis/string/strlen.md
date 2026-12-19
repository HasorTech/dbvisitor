---
id: strlen
sidebar_position: 19
title: STRLEN
description: "dbVisitor Redis STRLEN. Read the byte length of a string. Syntax — STRLEN key. ResultSet — RESULT field, LONG type."
keywords: ["dbVisitor", "STRLEN", "Redis", "string", "ResultSet", "JDBC"]
---

:::info[Note]
Official reference: [STRLEN](https://redis.io/docs/latest/commands/strlen/).
:::

Read the byte length of a string.

## Syntax {#syntax}

```text
STRLEN key
```

## Results {#results}

| Return | Rows | Content |
| --- | --- | --- |
| ResultSet | 1 | RESULT field, LONG type |

## Example {#example}

```text
SET demo:message hello
STRLEN demo:message
```
