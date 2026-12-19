---
id: sismember
sidebar_position: 8
title: SISMEMBER
description: "dbVisitor Redis SISMEMBER. Check whether a member belongs to a set. Syntax — SISMEMBER key member. ResultSet — RESULT field, LONG type."
keywords: ["dbVisitor", "SISMEMBER", "Redis", "set", "ResultSet", "JDBC"]
---

:::info[Note]
Official reference: [SISMEMBER](https://redis.io/docs/latest/commands/sismember/).
:::

Check whether a member belongs to a set.

## Syntax {#syntax}

```text
SISMEMBER key member
```

## Results {#results}

| Return | Rows | Content |
| --- | --- | --- |
| ResultSet | 1 | RESULT field, LONG type |

## Example {#example}

```text
SADD demo:tags java jdbc
SISMEMBER demo:tags java
```
