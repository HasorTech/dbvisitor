---
id: setrange
sidebar_position: 18
title: SETRANGE
description: "dbVisitor Redis SETRANGE. Overwrite a string starting at a byte offset. Syntax — SETRANGE key offset value. Update count — Length of the string after modification."
keywords: ["dbVisitor", "SETRANGE", "Redis", "string", "Update count", "JDBC"]
---

:::info[Note]
Official reference: [SETRANGE](https://redis.io/docs/latest/commands/setrange/).
:::

Overwrite a string starting at a byte offset.

## Syntax {#syntax}

```text
SETRANGE key offset value
```

`offset` is zero-based and nonnegative. Gaps beyond the previous length are padded with zero bytes.

## Results {#results}

| Return | Rows | Content |
| --- | --- | --- |
| Update count | -- | Length of the string after modification. |

## Example {#example}

```text
SET demo:message hello
SETRANGE demo:message 1 a
```
