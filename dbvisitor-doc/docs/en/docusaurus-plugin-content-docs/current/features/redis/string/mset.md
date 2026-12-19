---
id: mset
sidebar_position: 13
title: MSET
description: "dbVisitor Redis MSET. Write multiple key-value pairs in one command. Syntax — MSET key value [key value ...]. Update count — Number of keys added."
keywords: ["dbVisitor", "MSET", "Redis", "string", "Update count", "JDBC"]
---

:::info[Note]
Official reference: [MSET](https://redis.io/docs/latest/commands/mset/).
:::

Write multiple key-value pairs in one command.

## Syntax {#syntax}

```text
MSET key value [key value ...]
```

## Results {#results}

| Return | Rows | Content |
| --- | --- | --- |
| Update count | -- | Number of keys added. |

## Example {#example}

```text
MSET demo:name mali demo:city Shanghai
```
