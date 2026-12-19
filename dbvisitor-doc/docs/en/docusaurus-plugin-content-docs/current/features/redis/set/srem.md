---
id: srem
sidebar_position: 14
title: SREM
description: "dbVisitor Redis SREM. Remove specified set members. Syntax — SREM key member [member ...]."
keywords: ["dbVisitor", "SREM", "Redis", "set", "Update count", "JDBC"]
---

:::info[Note]
Official reference: [SREM](https://redis.io/docs/latest/commands/srem/).
:::

Remove specified set members.

## Syntax {#syntax}

```text
SREM key member [member ...]
```

## Results {#results}

| Return | Rows | Content |
| --- | --- | --- |
| Update count | -- | Number of members removed from the set, not including non-existing members. |

## Example {#example}

```text
SADD demo:tags java jdbc
SREM demo:tags java
```
