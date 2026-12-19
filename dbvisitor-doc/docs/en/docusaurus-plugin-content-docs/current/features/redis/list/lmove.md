---
id: lmove
sidebar_position: 1
title: LMOVE
description: "dbVisitor Redis LMOVE. Move one element between specified ends of two lists. Syntax — LMOVE source destination LEFT|RIGHT LEFT|RIGHT. ResultSet — ELEMENT field, STRING type."
keywords: ["dbVisitor", "LMOVE", "Redis", "list", "ResultSet", "JDBC", "LEFT"]
---

:::info[Note]
Official reference: [LMOVE](https://redis.io/docs/latest/commands/lmove/).
:::

Move one element between specified ends of two lists.

## Syntax {#syntax}

```text
LMOVE source destination LEFT|RIGHT LEFT|RIGHT
```

The first `LEFT/RIGHT` selects the source end; the second selects the destination end.

## Results {#results}

| Return | Rows | Content |
| --- | --- | --- |
| ResultSet | 1 | ELEMENT field, STRING type |

## Example {#example}

```text
RPUSH demo:queue first second
LMOVE demo:queue demo:processing LEFT RIGHT
```
