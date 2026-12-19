---
id: type
sidebar_position: 25
title: TYPE
description: "dbVisitor Redis TYPE. Read the data-structure name of a key. Syntax — TYPE key. ResultSet — RESULT field, STRING type."
keywords: ["dbVisitor", "TYPE", "Redis", "keys", "ResultSet", "JDBC"]
---

:::info[Note]
Official reference: [TYPE](https://redis.io/docs/latest/commands/type/).
:::

Read the data-structure name of a key.

## Syntax {#syntax}

```text
TYPE key
```

Returns `none` for a missing key.

## Results {#results}

| Return | Rows | Content |
| --- | --- | --- |
| ResultSet | 1 | RESULT field, STRING type |

## Example {#example}

```text
SET demo:message hello
TYPE demo:message
```
