---
id: decr
sidebar_position: 5
title: DECR
description: "dbVisitor Redis DECR. Decrement an integer by one, starting from zero for a missing key. Syntax — DECR key. ResultSet — VALUE field, LONG type."
keywords: ["dbVisitor", "DECR", "Redis", "string", "ResultSet", "JDBC"]
---

:::info[Note]
Official reference: [DECR](https://redis.io/docs/latest/commands/decr/).
:::

Decrement an integer by one, starting from zero for a missing key.

## Syntax {#syntax}

```text
DECR key
```

Values and increments must be signed 64-bit integers. Non-integer content or overflow causes an error.

## Results {#results}

| Return | Rows | Content |
| --- | --- | --- |
| ResultSet | 1 | VALUE field, LONG type |

## Example {#example}

```text
SET demo:counter 10
DECR demo:counter
```
