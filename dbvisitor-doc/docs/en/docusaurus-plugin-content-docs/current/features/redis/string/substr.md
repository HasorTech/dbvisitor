---
id: substr
sidebar_position: 20
title: SUBSTR
description: "dbVisitor Redis SUBSTR. Read a substring by byte offsets; this is the old name of GETRANGE. Syntax — SUBSTR key start end. ResultSet — VALUE field, STRING type."
keywords: ["dbVisitor", "SUBSTR", "Redis", "string", "ResultSet", "JDBC", "GETRANGE"]
---

:::info[Note]
Official reference: [SUBSTR](https://redis.io/docs/latest/commands/substr/).
:::

Read a substring by byte offsets; this is the old name of GETRANGE.

## Syntax {#syntax}

```text
SUBSTR key start end
```

Offsets start at zero and include the end position. Negative offsets count from the end; `-1` is the last byte.

Use [GETRANGE](getrange.md) in new code.

## Results {#results}

| Return | Rows | Content |
| --- | --- | --- |
| ResultSet | 1 | VALUE field, STRING type |

## Example {#example}

```text
SET demo:message hello
SUBSTR demo:message 0 3
```
