---
id: object-encoding
sidebar_position: 13
title: OBJECT ENCODING
description: "dbVisitor Redis OBJECT ENCODING. Read the internal encoding name of a value. Syntax — OBJECT ENCODING key. ResultSet — RESULT field, STRING type."
keywords: ["dbVisitor", "OBJECT ENCODING", "Redis", "keys", "ResultSet", "JDBC", "OBJECT"]
---

:::info[Note]
Official reference: [OBJECT ENCODING](https://redis.io/docs/latest/commands/object-encoding/).
:::

Read the internal encoding name of a value.

## Syntax {#syntax}

```text
OBJECT ENCODING key
```

## Results {#results}

| Return | Rows | Content |
| --- | --- | --- |
| ResultSet | 1 | RESULT field, STRING type |

## Example {#example}

```text
SET demo:message hello
OBJECT ENCODING demo:message
```
