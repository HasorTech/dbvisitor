---
id: hstrlen
sidebar_position: 23
title: HSTRLEN
description: "dbVisitor Redis HSTRLEN. Read the byte length of a field value. Syntax — HSTRLEN key field. ResultSet — RESULT field, LONG type."
keywords: ["dbVisitor", "HSTRLEN", "Redis", "hash", "ResultSet", "JDBC"]
---

:::info[Note]
Official reference: [HSTRLEN](https://redis.io/docs/latest/commands/hstrlen/).
:::

Read the byte length of a field value.

## Syntax {#syntax}

```text
HSTRLEN key field
```

## Results {#results}

| Return | Rows | Content |
| --- | --- | --- |
| ResultSet | 1 | RESULT field, LONG type |

## Example {#example}

```text
HSET demo:user name mali
HSTRLEN demo:user name
```
