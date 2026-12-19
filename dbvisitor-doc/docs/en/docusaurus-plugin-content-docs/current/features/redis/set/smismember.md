---
id: smismember
sidebar_position: 9
title: SMISMEMBER
description: "dbVisitor Redis SMISMEMBER. Check membership for several members in order. Syntax — SMISMEMBER key member [member ...]. ResultSet — RESULT field, BOOLEAN type."
keywords: ["dbVisitor", "SMISMEMBER", "Redis", "set", "ResultSet", "JDBC"]
---

:::info[Note]
Official reference: [SMISMEMBER](https://redis.io/docs/latest/commands/smismember/).
:::

Check membership for several members in order.

## Syntax {#syntax}

```text
SMISMEMBER key member [member ...]
```

## Results {#results}

| Return | Rows | Content |
| --- | --- | --- |
| ResultSet | multiple | RESULT field, BOOLEAN type |

## Example {#example}

```text
SADD demo:tags java jdbc
SMISMEMBER demo:tags java rust
```
