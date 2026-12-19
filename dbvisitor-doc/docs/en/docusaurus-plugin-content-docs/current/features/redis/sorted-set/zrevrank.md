---
id: zrevrank
sidebar_position: 25
title: ZREVRANK
description: "dbVisitor Redis ZREVRANK. Read a member's descending rank. Syntax — ZREVRANK key member [WITHSCORE]. Ranks start at zero."
keywords: ["dbVisitor", "ZREVRANK", "Redis", "sorted set", "ResultSet", "JDBC", "WITHSCORE"]
---

:::info[Note]
Official reference: [ZREVRANK](https://redis.io/docs/latest/commands/zrevrank/).
:::

Read a member's descending rank.

## Syntax {#syntax}

```text
ZREVRANK key member [WITHSCORE]
```

Ranks start at zero. `WITHSCORE` also returns the score (requires Redis 7.2+).

## Results {#results}

| Return | Rows | Content |
| --- | --- | --- |
| ResultSet | 1 | SCORE field, DOUBLE type (when using WITHSCORE)<br/>RANK field, LONG type |

:::caution[Caution]
With `WITHSCORE`, a missing member can currently cause an error. Omit the option when only the rank is needed; a missing member then has a null `RANK`.
:::

## Example {#example}

```text
ZADD demo:ranking 10 alice 20 bob
ZREVRANK demo:ranking bob WITHSCORE
```
