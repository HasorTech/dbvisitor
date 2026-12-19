---
id: object-refcount
sidebar_position: 16
title: OBJECT REFCOUNT
description: "dbVisitor Redis OBJECT REFCOUNT. Read the value object's reference count. Syntax — OBJECT REFCOUNT key. ResultSet — RESULT field, LONG type."
keywords: ["dbVisitor", "OBJECT REFCOUNT", "Redis", "keys", "ResultSet", "JDBC", "OBJECT"]
---

:::info[Note]
Official reference: [OBJECT REFCOUNT](https://redis.io/docs/latest/commands/object-refcount/).
:::

Read the value object's reference count.

## Syntax {#syntax}

```text
OBJECT REFCOUNT key
```

## Results {#results}

| Return | Rows | Content |
| --- | --- | --- |
| ResultSet | 1 | RESULT field, LONG type |

## Example {#example}

```text
SET demo:message hello
OBJECT REFCOUNT demo:message
```
