---
id: sdiff
sidebar_position: 3
title: SDIFF
description: "dbVisitor Redis SDIFF. Read members of the first set absent from the other sets. Syntax — SDIFF key [key ...]. ResultSet — ELEMENT field, STRING type."
keywords: ["dbVisitor", "SDIFF", "Redis", "set", "ResultSet", "JDBC"]
---

:::info[Note]
Official reference: [SDIFF](https://redis.io/docs/latest/commands/sdiff/).
:::

Read members of the first set absent from the other sets.

## Syntax {#syntax}

```text
SDIFF key [key ...]
```

## Results {#results}

| Return | Rows | Content |
| --- | --- | --- |
| ResultSet | multiple | ELEMENT field, STRING type |

## Example {#example}

```text
SADD demo:tags java jdbc
SADD demo:other java
SDIFF demo:tags demo:other
```
