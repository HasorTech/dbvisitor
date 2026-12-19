---
id: zmscore
sidebar_position: 18
title: ZMSCORE
description: "dbVisitor Redis ZMSCORE. Read several member scores in order. Syntax — ZMSCORE key member [member ...]. ResultSet — SCORE field, DOUBLE type."
keywords: ["dbVisitor", "ZMSCORE", "Redis", "sorted set", "ResultSet", "JDBC"]
---

:::info[Note]
Official reference: [ZMSCORE](https://redis.io/docs/latest/commands/zmscore/).
:::

Read several member scores in order.

## Syntax {#syntax}

```text
ZMSCORE key member [member ...]
```

One row per requested member in argument order; missing members have null scores.

## Results {#results}

| Return | Rows | Content |
| --- | --- | --- |
| ResultSet | multiple | SCORE field, DOUBLE type |

## Example {#example}

```text
ZADD demo:ranking 10 alice 20 bob
ZMSCORE demo:ranking alice bob
```
