---
id: decrby
sidebar_position: 6
title: DECRBY
description: "dbVisitor Redis DECRBY. Decrease a counter by an integer. Syntax — DECRBY key decrement. ResultSet — VALUE field, LONG type."
keywords: ["dbVisitor", "DECRBY", "Redis", "string", "ResultSet", "JDBC"]
---

:::info[Note]
Official reference: [DECRBY](https://redis.io/docs/latest/commands/decrby/).
:::

Decrease a counter by an integer.

## Syntax {#syntax}

```text
DECRBY key decrement
```

Values and increments must be signed 64-bit integers. Non-integer content or overflow causes an error.

## Results {#results}

| Return | Rows | Content |
| --- | --- | --- |
| ResultSet | 1 | VALUE field, LONG type |

## Example {#example}

```text
SET demo:counter 10
DECRBY demo:counter 3
```
