---
id: hexists
sidebar_position: 2
title: HEXISTS
description: "dbVisitor Redis HEXISTS. Check whether a hash field exists. Syntax — HEXISTS key field. ResultSet — RESULT field, BOOLEAN type."
keywords: ["dbVisitor", "HEXISTS", "Redis", "hash", "ResultSet", "JDBC"]
---

:::info[Note]
Official reference: [HEXISTS](https://redis.io/docs/latest/commands/hexists/).
:::

Check whether a hash field exists.

## Syntax {#syntax}

```text
HEXISTS key field
```

## Results {#results}

| Return | Rows | Content |
| --- | --- | --- |
| ResultSet | 1 | RESULT field, BOOLEAN type |

## Example {#example}

```text
HSET demo:user name mali
HEXISTS demo:user name
```
