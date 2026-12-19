---
id: lpush
sidebar_position: 15
title: LPUSH
description: "dbVisitor Redis LPUSH. Push elements onto the left end in argument order. Syntax — LPUSH key element [element ...]."
keywords: ["dbVisitor", "LPUSH", "Redis", "list", "Update count", "JDBC"]
---

:::info[Note]
Official reference: [LPUSH](https://redis.io/docs/latest/commands/lpush/).
:::

Push elements onto the left end in argument order.

## Syntax {#syntax}

```text
LPUSH key element [element ...]
```

Arguments are pushed onto the head in sequence: `first second` produces `second, first` at the head.

## Results {#results}

| Return | Rows | Content |
| --- | --- | --- |
| Update count | -- | Length of the list after the PUSH operation. |

## Example {#example}

```text
LPUSH demo:queue first second
```
