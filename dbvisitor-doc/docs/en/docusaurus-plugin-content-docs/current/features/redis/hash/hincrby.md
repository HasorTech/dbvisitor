---
id: hincrby
sidebar_position: 11
title: HINCRBY
description: "dbVisitor Redis HINCRBY. Increase a hash field by an integer. Syntax — HINCRBY key field increment. ResultSet — VALUE field, LONG type."
keywords: ["dbVisitor", "HINCRBY", "Redis", "hash", "ResultSet", "JDBC"]
---

:::info[Note]
Official reference: [HINCRBY](https://redis.io/docs/latest/commands/hincrby/).
:::

Increase a hash field by an integer.

## Syntax {#syntax}

```text
HINCRBY key field increment
```

`increment` is a signed 64-bit integer; a missing field starts at zero.

## Results {#results}

| Return | Rows | Content |
| --- | --- | --- |
| ResultSet | 1 | VALUE field, LONG type |

## Example {#example}

```text
HSET demo:user age 18
HINCRBY demo:user age 1
```
