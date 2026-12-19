---
id: pexpiretime
sidebar_position: 11
title: PEXPIRETIME
description: "dbVisitor Redis PEXPIRETIME. Read the key expiration timestamp in milliseconds. Syntax — PEXPIRETIME key. ResultSet — RESULT field, LONG type."
keywords: ["dbVisitor", "PEXPIRETIME", "Redis", "keys", "ResultSet", "JDBC"]
---

:::info[Note]
Official reference: [PEXPIRETIME](https://redis.io/docs/latest/commands/pexpiretime/).
:::

Read the key expiration timestamp in milliseconds.

## Syntax {#syntax}

```text
PEXPIRETIME key
```

`-1` means no expiration; `-2` means the key is missing.

## Results {#results}

| Return | Rows | Content |
| --- | --- | --- |
| ResultSet | 1 | RESULT field, LONG type |

## Example {#example}

```text
SET demo:message hello EX 60
PEXPIRETIME demo:message
```
