---
id: zcard
sidebar_position: 8
title: ZCARD
description: "dbVisitor Redis ZCARD. Read the sorted-set cardinality. Syntax — ZCARD key. ResultSet — RESULT field, LONG type."
keywords: ["dbVisitor", "ZCARD", "Redis", "sorted set", "ResultSet", "JDBC"]
---

:::info[Note]
Official reference: [ZCARD](https://redis.io/docs/latest/commands/zcard/).
:::

Read the sorted-set cardinality.

## Syntax {#syntax}

```text
ZCARD key
```

## Results {#results}

| Return | Rows | Content |
| --- | --- | --- |
| ResultSet | 1 | RESULT field, LONG type |

## Example {#example}

```text
ZADD demo:ranking 10 alice 20 bob
ZCARD demo:ranking
```
