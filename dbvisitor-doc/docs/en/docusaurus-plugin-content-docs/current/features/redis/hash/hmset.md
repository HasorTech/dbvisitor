---
id: hmset
sidebar_position: 16
title: HMSET
description: "dbVisitor Redis HMSET. Write multiple hash fields. Syntax — HMSET key field value [field value ...]."
keywords: ["dbVisitor", "HMSET", "Redis", "hash", "Update count", "JDBC", "HSET"]
---

:::info[Note]
Official reference: [HMSET](https://redis.io/docs/latest/commands/hmset/).
:::

Write multiple hash fields.

## Syntax {#syntax}

```text
HMSET key field value [field value ...]
```

New code can use [HSET](hset.md) for multiple fields; its update count includes only newly added fields.

## Results {#results}

| Return | Rows | Content |
| --- | --- | --- |
| Update count | -- | Number of distinct fields written, including overwritten fields. |

## Example {#example}

```text
HMSET demo:user name mali age 18
```
