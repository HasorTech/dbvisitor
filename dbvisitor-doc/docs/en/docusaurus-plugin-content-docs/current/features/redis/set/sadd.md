---
id: sadd
sidebar_position: 1
title: SADD
description: "dbVisitor Redis SADD. Add unique members to a set. Syntax — SADD key member [member ...]."
keywords: ["dbVisitor", "SADD", "Redis", "set", "Update count", "JDBC"]
---

:::info[Note]
Official reference: [SADD](https://redis.io/docs/latest/commands/sadd/).
:::

Add unique members to a set.

## Syntax {#syntax}

```text
SADD key member [member ...]
```

## Results {#results}

| Return | Rows | Content |
| --- | --- | --- |
| Update count | -- | Number of elements added to the set, not including elements already present. |

## Example {#example}

```text
SADD demo:tags java jdbc
```
