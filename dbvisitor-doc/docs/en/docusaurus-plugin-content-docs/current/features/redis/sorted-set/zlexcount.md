---
id: zlexcount
sidebar_position: 16
title: ZLEXCOUNT
description: "dbVisitor Redis ZLEXCOUNT. Count members within a lexicographical range. Syntax — ZLEXCOUNT key min max. ResultSet — RESULT field, LONG type."
keywords: ["dbVisitor", "ZLEXCOUNT", "Redis", "sorted set", "ResultSet", "JDBC"]
---

:::info[Note]
Official reference: [ZLEXCOUNT](https://redis.io/docs/latest/commands/zlexcount/).
:::

Count members within a lexicographical range.

## Syntax {#syntax}

```text
ZLEXCOUNT key min max
```

Members must have equal scores. `[value` is inclusive and `(value` exclusive; `-` and `+` mean unbounded lower and upper limits.

## Results {#results}

| Return | Rows | Content |
| --- | --- | --- |
| ResultSet | 1 | RESULT field, LONG type |

## Example {#example}

```text
ZADD demo:letters 0 alice 0 bob
ZLEXCOUNT demo:letters [a [z
```
