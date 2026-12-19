---
id: rpoplpush
sidebar_position: 9
title: RPOPLPUSH
description: "dbVisitor Redis RPOPLPUSH. Move the source tail element to the destination head. Syntax — RPOPLPUSH source destination. ResultSet — ELEMENT field, STRING type."
keywords: ["dbVisitor", "RPOPLPUSH", "Redis", "list", "ResultSet", "JDBC", "LMOVE"]
---

:::info[Note]
Official reference: [RPOPLPUSH](https://redis.io/docs/latest/commands/rpoplpush/).
:::

Move the source tail element to the destination head.

## Syntax {#syntax}

```text
RPOPLPUSH source destination
```

New code can use [LMOVE](lmove.md) with `RIGHT LEFT`.

## Results {#results}

| Return | Rows | Content |
| --- | --- | --- |
| ResultSet | 1 | ELEMENT field, STRING type |

## Example {#example}

```text
RPUSH demo:queue first second
RPOPLPUSH demo:queue demo:processing
```
