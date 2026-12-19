---
id: rpush
sidebar_position: 17
title: RPUSH
description: "dbVisitor Redis RPUSH. Push elements onto the right end in argument order. Syntax — RPUSH key element [element ...]."
keywords: ["dbVisitor", "RPUSH", "Redis", "list", "Update count", "JDBC"]
---

:::info[Note]
Official reference: [RPUSH](https://redis.io/docs/latest/commands/rpush/).
:::

Push elements onto the right end in argument order.

## Syntax {#syntax}

```text
RPUSH key element [element ...]
```

## Results {#results}

| Return | Rows | Content |
| --- | --- | --- |
| Update count | -- | Length of the list after the PUSH operation. |

## Example {#example}

```text
RPUSH demo:queue first second
```
