---
id: expiretime
sidebar_position: 8
title: EXPIRETIME
description: "dbVisitor Redis EXPIRETIME. Read the key expiration timestamp in seconds. Syntax — EXPIRETIME key. ResultSet — RESULT field, LONG type."
keywords: ["dbVisitor", "EXPIRETIME", "Redis", "keys", "ResultSet", "JDBC"]
---

:::info[Note]
Official reference: [EXPIRETIME](https://redis.io/docs/latest/commands/expiretime/).
:::

Read the key expiration timestamp in seconds.

## Syntax {#syntax}

```text
EXPIRETIME key
```

`-1` means no expiration; `-2` means the key is missing.

## Results {#results}

| Return | Rows | Content |
| --- | --- | --- |
| ResultSet | 1 | RESULT field, LONG type |

## Example {#example}

```text
SET demo:message hello EX 60
EXPIRETIME demo:message
```
