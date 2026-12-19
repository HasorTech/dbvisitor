---
id: smembers
sidebar_position: 10
title: SMEMBERS
description: "dbVisitor Redis SMEMBERS. Read all set members. Syntax — SMEMBERS key. ResultSet — ELEMENT field, STRING type."
keywords: ["dbVisitor", "SMEMBERS", "Redis", "set", "ResultSet", "JDBC"]
---

:::info[Note]
Official reference: [SMEMBERS](https://redis.io/docs/latest/commands/smembers/).
:::

Read all set members.

## Syntax {#syntax}

```text
SMEMBERS key
```

## Results {#results}

| Return | Rows | Content |
| --- | --- | --- |
| ResultSet | multiple | ELEMENT field, STRING type |

## Example {#example}

```text
SADD demo:tags java jdbc
SMEMBERS demo:tags
```
