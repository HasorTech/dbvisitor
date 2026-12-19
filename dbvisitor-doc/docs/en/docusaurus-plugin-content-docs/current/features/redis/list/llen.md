---
id: llen
sidebar_position: 13
title: LLEN
description: "dbVisitor Redis LLEN. Read the list length. Syntax — LLEN key. ResultSet — RESULT field, LONG type."
keywords: ["dbVisitor", "LLEN", "Redis", "list", "ResultSet", "JDBC"]
---

:::info[Note]
Official reference: [LLEN](https://redis.io/docs/latest/commands/llen/).
:::

Read the list length.

## Syntax {#syntax}

```text
LLEN key
```

## Results {#results}

| Return | Rows | Content |
| --- | --- | --- |
| ResultSet | 1 | RESULT field, LONG type |

## Example {#example}

```text
RPUSH demo:queue first second
LLEN demo:queue
```
