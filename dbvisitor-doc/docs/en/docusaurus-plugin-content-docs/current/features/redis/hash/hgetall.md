---
id: hgetall
sidebar_position: 10
title: HGETALL
description: "dbVisitor Redis HGETALL. Read every field and value of a hash. Syntax — HGETALL key. ResultSet — FIELD field, STRING type, VALUE field, STRING type."
keywords: ["dbVisitor", "HGETALL", "Redis", "hash", "ResultSet", "JDBC", "HKEYS"]
---

:::info[Note]
Official reference: [HGETALL](https://redis.io/docs/latest/commands/hgetall/).
:::

Read every field and value of a hash.

## Syntax {#syntax}

```text
HGETALL key
```

Field order is not guaranteed. Use HGETALL for field-value pairs rather than pairing separate HKEYS and HVALS results by position.

## Results {#results}

| Return | Rows | Content |
| --- | --- | --- |
| ResultSet | multiple | FIELD field, STRING type<br/>VALUE field, STRING type |

## Example {#example}

```text
HSET demo:user name mali age 18
HGETALL demo:user
```
