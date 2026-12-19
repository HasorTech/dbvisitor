---
id: zremrangebylex
sidebar_position: 27
title: ZREMRANGEBYLEX
description: "dbVisitor Redis ZREMRANGEBYLEX. Remove members in a lexicographical range. Syntax — ZREMRANGEBYLEX key min max."
keywords: ["dbVisitor", "ZREMRANGEBYLEX", "Redis", "sorted set", "Update count", "JDBC"]
---

:::info[Note]
Official reference: [ZREMRANGEBYLEX](https://redis.io/docs/latest/commands/zremrangebylex/).
:::

Remove members in a lexicographical range.

## Syntax {#syntax}

```text
ZREMRANGEBYLEX key min max
```

Members must have equal scores. `[value` is inclusive and `(value` exclusive; `-` and `+` mean unbounded lower and upper limits.

## Results {#results}

| Return | Rows | Content |
| --- | --- | --- |
| Update count | -- | Number of members removed from the sorted set, not including non-existing members. |

## Example {#example}

```text
ZADD demo:letters 0 alice 0 bob
ZREMRANGEBYLEX demo:letters [a [b
```
