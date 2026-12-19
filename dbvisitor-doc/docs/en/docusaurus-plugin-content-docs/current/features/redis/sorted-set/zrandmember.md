---
id: zrandmember
sidebar_position: 19
title: ZRANDMEMBER
description: "dbVisitor Redis ZRANDMEMBER. Read random members, optionally with scores. Syntax — ZRANDMEMBER key [count [WITHSCORES]]."
keywords: ["dbVisitor", "ZRANDMEMBER", "Redis", "sorted set", "ResultSet", "JDBC", "WITHSCORES"]
---

:::info[Note]
Official reference: [ZRANDMEMBER](https://redis.io/docs/latest/commands/zrandmember/).
:::

Read random members, optionally with scores.

## Syntax {#syntax}

```text
ZRANDMEMBER key [count [WITHSCORES]]
```

Omit `count` for one member; positive counts return distinct members and negative counts allow repeats. `WITHSCORES` must follow `count`.

## Results {#results}

| Return | Rows | Content |
| --- | --- | --- |
| ResultSet | multiple | ELEMENT field, STRING type<br/>SCORE field, DOUBLE type (when using WITHSCORES) |

## Example {#example}

```text
ZADD demo:ranking 10 alice 20 bob
ZRANDMEMBER demo:ranking 2 WITHSCORES
```
