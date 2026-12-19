---
id: hvals
sidebar_position: 24
title: HVALS
description: "dbVisitor Redis HVALS. Read all hash values. Syntax — HVALS key. ResultSet — VALUE field, STRING type. Field order is not guaranteed."
keywords: ["dbVisitor", "HVALS", "Redis", "hash", "ResultSet", "JDBC", "HGETALL"]
---

:::info[Note]
Official reference: [HVALS](https://redis.io/docs/latest/commands/hvals/).
:::

Read all hash values.

## Syntax {#syntax}

```text
HVALS key
```

Field order is not guaranteed. Use HGETALL for field-value pairs rather than pairing separate HKEYS and HVALS results by position.

## Results {#results}

| Return | Rows | Content |
| --- | --- | --- |
| ResultSet | multiple | VALUE field, STRING type |

## Example {#example}

```text
HSET demo:user name mali age 18
HVALS demo:user
```
