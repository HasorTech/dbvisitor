---
id: lrange
sidebar_position: 19
title: LRANGE
description: "dbVisitor Redis LRANGE. Read elements in an index range. Syntax — LRANGE key start stop. ResultSet — ELEMENT field, STRING type."
keywords: ["dbVisitor", "LRANGE", "Redis", "list", "ResultSet", "JDBC"]
---

:::info[Note]
Official reference: [LRANGE](https://redis.io/docs/latest/commands/lrange/).
:::

Read elements in an index range.

## Syntax {#syntax}

```text
LRANGE key start stop
```

`start/stop` are zero-based and inclusive; `-1` denotes the last element.

## Results {#results}

| Return | Rows | Content |
| --- | --- | --- |
| ResultSet | multiple | ELEMENT field, STRING type |

## Example {#example}

```text
RPUSH demo:queue first second
LRANGE demo:queue 0 1
```
