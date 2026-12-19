---
id: dump
sidebar_position: 4
title: DUMP
description: "dbVisitor Redis DUMP. Read the Redis-serialized value of a key. Syntax — DUMP key. ResultSet — VALUE field, BYTES type."
keywords: ["dbVisitor", "DUMP", "Redis", "keys", "ResultSet", "JDBC", "getBytes"]
---

:::info[Note]
Official reference: [DUMP](https://redis.io/docs/latest/commands/dump/).
:::

Read the Redis-serialized value of a key.

## Syntax {#syntax}

```text
DUMP key
```

`VALUE` is binary `byte[]`, not the text returned by GET. Read it with `ResultSet.getBytes("VALUE")`.

## Results {#results}

| Return | Rows | Content |
| --- | --- | --- |
| ResultSet | 1 | VALUE field, BYTES type |

## Example {#example}

```text
SET demo:message hello
DUMP demo:message
```
