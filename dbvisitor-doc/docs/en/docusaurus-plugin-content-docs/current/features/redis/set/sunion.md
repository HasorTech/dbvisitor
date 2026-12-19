---
id: sunion
sidebar_position: 16
title: SUNION
description: "dbVisitor Redis SUNION. Read the union of input sets. Syntax — SUNION key [key ...]. ResultSet — ELEMENT field, STRING type."
keywords: ["dbVisitor", "SUNION", "Redis", "set", "ResultSet", "JDBC"]
---

:::info[Note]
Official reference: [SUNION](https://redis.io/docs/latest/commands/sunion/).
:::

Read the union of input sets.

## Syntax {#syntax}

```text
SUNION key [key ...]
```

## Results {#results}

| Return | Rows | Content |
| --- | --- | --- |
| ResultSet | multiple | ELEMENT field, STRING type |

## Example {#example}

```text
SADD demo:tags java jdbc
SADD demo:other rust
SUNION demo:tags demo:other
```
