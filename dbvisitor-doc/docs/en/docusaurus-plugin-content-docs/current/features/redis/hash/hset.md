---
id: hset
sidebar_position: 15
title: HSET
description: "dbVisitor Redis HSET. Add or overwrite hash fields. Syntax — HSET key field value [field value ...]. Update count — Number of fields added."
keywords: ["dbVisitor", "HSET", "Redis", "hash", "Update count", "JDBC"]
---

:::info[Note]
Official reference: [HSET](https://redis.io/docs/latest/commands/hset/).
:::

Add or overwrite hash fields.

## Syntax {#syntax}

```text
HSET key field value [field value ...]
```

## Results {#results}

| Return | Rows | Content |
| --- | --- | --- |
| Update count | -- | Number of fields added. |

## Example {#example}

```text
HSET demo:user name mali age 18
```
