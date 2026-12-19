---
id: zrevrange
sidebar_position: 30
title: ZREVRANGE
description: "dbVisitor Redis ZREVRANGE. Read a range by descending rank. Syntax — ZREVRANGE key start stop [WITHSCORES]."
keywords: ["dbVisitor", "ZREVRANGE", "Redis", "sorted set", "ResultSet", "JDBC", "ZRANGE"]
---

:::info[Note]
Official reference: [ZREVRANGE](https://redis.io/docs/latest/commands/zrevrange/).
:::

Read a range by descending rank.

## Syntax {#syntax}

```text
ZREVRANGE key start stop [WITHSCORES]
```

Ranks are zero-based and the end position is inclusive; negative indices count from the end.

[ZRANGE ... REV](zrange.md) is also available.

## Results {#results}

| Return | Rows | Content |
| --- | --- | --- |
| ResultSet | multiple | ELEMENT field, STRING type<br/>SCORE field, DOUBLE type (when using WITHSCORES) |

## Example {#example}

```text
ZADD demo:ranking 10 alice 20 bob
ZREVRANGE demo:ranking 0 9 WITHSCORES
```
