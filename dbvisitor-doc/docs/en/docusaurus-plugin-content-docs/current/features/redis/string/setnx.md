---
id: setnx
sidebar_position: 17
title: SETNX
description: "dbVisitor Redis SETNX. Write a string only if the key does not exist. Syntax — SETNX key value. Update count — 1 if key was set; 0 otherwise."
keywords: ["dbVisitor", "SETNX", "Redis", "string", "Update count", "JDBC", "EX"]
---

:::info[Note]
Official reference: [SETNX](https://redis.io/docs/latest/commands/setnx/).
:::

Write a string only if the key does not exist.

## Syntax {#syntax}

```text
SETNX key value
```

The corresponding `EX`, `PX` or `NX` option of [SET](set.md) is also available.

## Results {#results}

| Return | Rows | Content |
| --- | --- | --- |
| Update count | -- | 1 if key was set; 0 otherwise |

## Example {#example}

```text
SETNX demo:new-message hello
```
