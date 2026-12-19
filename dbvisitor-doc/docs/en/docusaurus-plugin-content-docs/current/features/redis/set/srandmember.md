---
id: srandmember
sidebar_position: 13
title: SRANDMEMBER
description: "dbVisitor Redis SRANDMEMBER. Read random set members without removing them. Syntax — SRANDMEMBER key [count]. ResultSet — ELEMENT field, STRING type."
keywords: ["dbVisitor", "SRANDMEMBER", "Redis", "set", "ResultSet", "JDBC"]
---

:::info[Note]
Official reference: [SRANDMEMBER](https://redis.io/docs/latest/commands/srandmember/).
:::

Read random set members without removing them.

## Syntax {#syntax}

```text
SRANDMEMBER key [count]
```

Positive `count` returns distinct members; negative counts allow repeats. Omit it for one member.

## Results {#results}

| Return | Rows | Content |
| --- | --- | --- |
| ResultSet | multiple | ELEMENT field, STRING type |

## Example {#example}

```text
SADD demo:tags java jdbc
SRANDMEMBER demo:tags 2
```
