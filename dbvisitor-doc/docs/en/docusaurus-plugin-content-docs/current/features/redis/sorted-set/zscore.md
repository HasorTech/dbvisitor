---
id: zscore
sidebar_position: 17
title: ZSCORE
description: "dbVisitor Redis ZSCORE. Read one member's score. Syntax — ZSCORE key member. ResultSet — SCORE field, DOUBLE type."
keywords: ["dbVisitor", "ZSCORE", "Redis", "sorted set", "ResultSet", "JDBC"]
---

:::info[Note]
Official reference: [ZSCORE](https://redis.io/docs/latest/commands/zscore/).
:::

Read one member's score.

## Syntax {#syntax}

```text
ZSCORE key member
```

## Results {#results}

| Return | Rows | Content |
| --- | --- | --- |
| ResultSet | 1 | SCORE field, DOUBLE type |

## Example {#example}

```text
ZADD demo:ranking 10 alice
ZSCORE demo:ranking alice
```
