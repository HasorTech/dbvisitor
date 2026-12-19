---
id: hlen
sidebar_position: 13
title: HLEN
description: "dbVisitor Redis HLEN. Read the number of hash fields. Syntax — HLEN key. ResultSet — RESULT field, LONG type."
keywords: ["dbVisitor", "HLEN", "Redis", "hash", "ResultSet", "JDBC"]
---

:::info[Note]
Official reference: [HLEN](https://redis.io/docs/latest/commands/hlen/).
:::

Read the number of hash fields.

## Syntax {#syntax}

```text
HLEN key
```

## Results {#results}

| Return | Rows | Content |
| --- | --- | --- |
| ResultSet | 1 | RESULT field, LONG type |

## Example {#example}

```text
HSET demo:user name mali age 18
HLEN demo:user
```
