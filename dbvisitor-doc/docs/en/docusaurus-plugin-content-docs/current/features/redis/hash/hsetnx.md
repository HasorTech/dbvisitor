---
id: hsetnx
sidebar_position: 17
title: HSETNX
description: "dbVisitor Redis HSETNX. Write a field only if it does not exist. Syntax — HSETNX key field value."
keywords: ["dbVisitor", "HSETNX", "Redis", "hash", "Update count", "JDBC"]
---

:::info[Note]
Official reference: [HSETNX](https://redis.io/docs/latest/commands/hsetnx/).
:::

Write a field only if it does not exist.

## Syntax {#syntax}

```text
HSETNX key field value
```

## Results {#results}

| Return | Rows | Content |
| --- | --- | --- |
| Update count | -- | Returns 0 if the field already exists; returns 1 if a new field was created. |

## Example {#example}

```text
HSETNX demo:user name mali
```
