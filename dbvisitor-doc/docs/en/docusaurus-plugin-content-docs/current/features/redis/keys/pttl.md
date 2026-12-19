---
id: pttl
sidebar_position: 19
title: PTTL
description: "dbVisitor Redis PTTL. Read the remaining key lifetime in milliseconds. Syntax — PTTL key. ResultSet — RESULT field, LONG type."
keywords: ["dbVisitor", "PTTL", "Redis", "keys", "ResultSet", "JDBC"]
---

:::info[Note]
Official reference: [PTTL](https://redis.io/docs/latest/commands/pttl/).
:::

Read the remaining key lifetime in milliseconds.

## Syntax {#syntax}

```text
PTTL key
```

`-1` means no expiration; `-2` means the key is missing.

## Results {#results}

| Return | Rows | Content |
| --- | --- | --- |
| ResultSet | 1 | RESULT field, LONG type |

## Example {#example}

```text
SET demo:message hello PX 60000
PTTL demo:message
```
