---
id: hkeys
sidebar_position: 12
title: HKEYS
description: "dbVisitor Redis HKEYS. List hash field names. Syntax — HKEYS key. ResultSet — FIELD field, STRING type. Field order is not guaranteed."
keywords: ["dbVisitor", "HKEYS", "Redis", "hash", "ResultSet", "JDBC", "HGETALL"]
---

:::info[Note]
Official reference: [HKEYS](https://redis.io/docs/latest/commands/hkeys/).
:::

List hash field names.

## Syntax {#syntax}

```text
HKEYS key
```

Field order is not guaranteed. Use HGETALL for field-value pairs rather than pairing separate HKEYS and HVALS results by position.

## Results {#results}

| Return | Rows | Content |
| --- | --- | --- |
| ResultSet | multiple | FIELD field, STRING type |

## Example {#example}

```text
HSET demo:user name mali age 18
HKEYS demo:user
```
