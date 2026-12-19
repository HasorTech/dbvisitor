---
id: sinter
sidebar_position: 5
title: SINTER
description: "dbVisitor Redis SINTER. Read members common to all input sets. Syntax — SINTER key [key ...]. ResultSet — ELEMENT field, STRING type."
keywords: ["dbVisitor", "SINTER", "Redis", "set", "ResultSet", "JDBC"]
---

:::info[Note]
Official reference: [SINTER](https://redis.io/docs/latest/commands/sinter/).
:::

Read members common to all input sets.

## Syntax {#syntax}

```text
SINTER key [key ...]
```

## Results {#results}

| Return | Rows | Content |
| --- | --- | --- |
| ResultSet | multiple | ELEMENT field, STRING type |

## Example {#example}

```text
SADD demo:tags java jdbc
SADD demo:other java
SINTER demo:tags demo:other
```
