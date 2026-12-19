---
id: object-idletime
sidebar_position: 15
title: OBJECT IDLETIME
description: "dbVisitor Redis OBJECT IDLETIME. Read the time in seconds since a key was last accessed. Syntax — OBJECT IDLETIME key. ResultSet — RESULT field, LONG type."
keywords: ["dbVisitor", "OBJECT IDLETIME", "Redis", "keys", "ResultSet", "JDBC", "LFU"]
---

:::info[Note]
Official reference: [OBJECT IDLETIME](https://redis.io/docs/latest/commands/object-idletime/).
:::

Read the time in seconds since a key was last accessed.

## Syntax {#syntax}

```text
OBJECT IDLETIME key
```

This command is unavailable with LFU eviction policies.

## Results {#results}

| Return | Rows | Content |
| --- | --- | --- |
| ResultSet | 1 | RESULT field, LONG type |

## Example {#example}

```text
SET demo:message hello
OBJECT IDLETIME demo:message
```
