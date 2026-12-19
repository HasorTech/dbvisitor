---
id: zrem
sidebar_position: 26
title: ZREM
description: "dbVisitor Redis ZREM. Remove specified members. Syntax — ZREM key member [member ...]."
keywords: ["dbVisitor", "ZREM", "Redis", "sorted set", "Update count", "JDBC"]
---

:::info[Note]
Official reference: [ZREM](https://redis.io/docs/latest/commands/zrem/).
:::

Remove specified members.

## Syntax {#syntax}

```text
ZREM key member [member ...]
```

## Results {#results}

| Return | Rows | Content |
| --- | --- | --- |
| Update count | -- | Number of members removed from the sorted set, not including non-existing members. |

## Example {#example}

```text
ZADD demo:ranking 10 alice 20 bob
ZREM demo:ranking alice
```
