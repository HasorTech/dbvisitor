---
id: object-freq
sidebar_position: 14
title: OBJECT FREQ
description: "dbVisitor Redis OBJECT FREQ. Read the access-frequency counter maintained by an LFU policy. Syntax — OBJECT FREQ key. ResultSet — RESULT field, LONG type."
keywords: ["dbVisitor", "OBJECT FREQ", "Redis", "keys", "ResultSet", "JDBC", "LFU"]
---

:::info[Note]
Official reference: [OBJECT FREQ](https://redis.io/docs/latest/commands/object-freq/).
:::

Read the access-frequency counter maintained by an LFU policy.

## Syntax {#syntax}

```text
OBJECT FREQ key
```

The example requires an existing key and an LFU eviction policy; otherwise the command is unavailable. Do not change production eviction settings to run it.

## Results {#results}

| Return | Rows | Content |
| --- | --- | --- |
| ResultSet | 1 | RESULT field, LONG type |

## Example {#example}

```text
OBJECT FREQ demo:message
```
