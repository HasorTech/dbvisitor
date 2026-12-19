---
id: incrby
sidebar_position: 4
title: INCRBY
description: "dbVisitor Redis INCRBY. Increase a counter by an integer. Syntax — INCRBY key increment. ResultSet — VALUE field, LONG type."
keywords: ["dbVisitor", "INCRBY", "Redis", "string", "ResultSet", "JDBC"]
---

:::info[Note]
Official reference: [INCRBY](https://redis.io/docs/latest/commands/incrby/).
:::

Increase a counter by an integer.

## Syntax {#syntax}

```text
INCRBY key increment
```

Values and increments must be signed 64-bit integers. Non-integer content or overflow causes an error.

## Results {#results}

| Return | Rows | Content |
| --- | --- | --- |
| ResultSet | 1 | VALUE field, LONG type |

## Example {#example}

```text
SET demo:counter 10
INCRBY demo:counter 5
```
