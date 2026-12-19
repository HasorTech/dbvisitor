---
id: scard
sidebar_position: 2
title: SCARD
description: "dbVisitor Redis SCARD. Read the set cardinality. Syntax — SCARD key. ResultSet — RESULT field, LONG type."
keywords: ["dbVisitor", "SCARD", "Redis", "set", "ResultSet", "JDBC"]
---

:::info[Note]
Official reference: [SCARD](https://redis.io/docs/latest/commands/scard/).
:::

Read the set cardinality.

## Syntax {#syntax}

```text
SCARD key
```

## Results {#results}

| Return | Rows | Content |
| --- | --- | --- |
| ResultSet | 1 | RESULT field, LONG type |

## Example {#example}

```text
SADD demo:tags java jdbc
SCARD demo:tags
```
