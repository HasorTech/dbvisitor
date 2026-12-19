---
id: lrem
sidebar_position: 20
title: LREM
description: "dbVisitor Redis LREM. Remove occurrences of an element. Syntax — LREM key count element. Update count — Number of removed elements."
keywords: ["dbVisitor", "LREM", "Redis", "list", "Update count", "JDBC"]
---

:::info[Note]
Official reference: [LREM](https://redis.io/docs/latest/commands/lrem/).
:::

Remove occurrences of an element.

## Syntax {#syntax}

```text
LREM key count element
```

Positive `count` removes from the head, negative from the tail, up to its absolute value. Zero removes every matching element.

## Results {#results}

| Return | Rows | Content |
| --- | --- | --- |
| Update count | -- | Number of removed elements. |

## Example {#example}

```text
RPUSH demo:queue first second first
LREM demo:queue 1 first
```
