---
id: ttl
sidebar_position: 18
title: TTL
description: "dbVisitor Redis TTL. Read the remaining key lifetime in seconds. Syntax — TTL key. ResultSet — RESULT field, LONG type."
keywords: ["dbVisitor", "TTL", "Redis", "keys", "ResultSet", "JDBC"]
---

:::info[Note]
Official reference: [TTL](https://redis.io/docs/latest/commands/ttl/).
:::

Read the remaining key lifetime in seconds.

## Syntax {#syntax}

```text
TTL key
```

`-1` means no expiration; `-2` means the key is missing.

## Results {#results}

| Return | Rows | Content |
| --- | --- | --- |
| ResultSet | 1 | RESULT field, LONG type |

## Example {#example}

```text
SET demo:message hello EX 60
TTL demo:message
```
