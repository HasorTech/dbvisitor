---
id: msetnx
sidebar_position: 14
title: MSETNX
description: "dbVisitor Redis MSETNX. Write all pairs only when none of the target keys exists. Syntax — MSETNX key value [key value ...]."
keywords: ["dbVisitor", "MSETNX", "Redis", "string", "Update count", "JDBC"]
---

:::info[Note]
Official reference: [MSETNX](https://redis.io/docs/latest/commands/msetnx/).
:::

Write all pairs only when none of the target keys exists.

## Syntax {#syntax}

```text
MSETNX key value [key value ...]
```

## Results {#results}

| Return | Rows | Content |
| --- | --- | --- |
| Update count | -- | Returns 0 if no keys were set (at least one key already exists); returns the number of keys if all keys were set. |

## Example {#example}

```text
MSETNX demo:new-name mali demo:new-city Shanghai
```
