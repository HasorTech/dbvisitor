---
id: spop
sidebar_position: 12
title: SPOP
description: "dbVisitor Redis SPOP. Remove and return random set members. Syntax — SPOP key [count]. ResultSet — ELEMENT field, STRING type."
keywords: ["dbVisitor", "SPOP", "Redis", "set", "ResultSet", "JDBC"]
---

:::info[Note]
Official reference: [SPOP](https://redis.io/docs/latest/commands/spop/).
:::

Remove and return random set members.

## Syntax {#syntax}

```text
SPOP key [count]
```

Omit `count` for one member; otherwise pop at most `count` distinct members.

## Results {#results}

| Return | Rows | Content |
| --- | --- | --- |
| ResultSet | multiple | ELEMENT field, STRING type |

## Example {#example}

```text
SADD demo:tags java jdbc
SPOP demo:tags 1
```
