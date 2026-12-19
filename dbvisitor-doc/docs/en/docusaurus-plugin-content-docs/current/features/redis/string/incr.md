---
id: incr
sidebar_position: 3
title: INCR
description: "dbVisitor Redis INCR. Increment an integer by one, starting from zero for a missing key. Syntax — INCR key. ResultSet — VALUE field, LONG type."
keywords: ["dbVisitor", "INCR", "Redis", "string", "ResultSet", "JDBC"]
---

:::info[Note]
Official reference: [INCR](https://redis.io/docs/latest/commands/incr/).
:::

Increment an integer by one, starting from zero for a missing key.

## Syntax {#syntax}

```text
INCR key
```

Values and increments must be signed 64-bit integers. Non-integer content or overflow causes an error.

## Results {#results}

| Return | Rows | Content |
| --- | --- | --- |
| ResultSet | 1 | VALUE field, LONG type |

## Example {#example}

```text
SET demo:counter 10
INCR demo:counter
```
