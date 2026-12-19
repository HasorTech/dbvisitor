---
id: lindex
sidebar_position: 11
title: LINDEX
description: "dbVisitor Redis LINDEX. Read one element by index. Syntax — LINDEX key index. ResultSet — ELEMENT field, STRING type."
keywords: ["dbVisitor", "LINDEX", "Redis", "list", "ResultSet", "JDBC"]
---

:::info[Note]
Official reference: [LINDEX](https://redis.io/docs/latest/commands/lindex/).
:::

Read one element by index.

## Syntax {#syntax}

```text
LINDEX key index
```

Indices start at zero; negative indices count from the end, with `-1` denoting the last element.

## Results {#results}

| Return | Rows | Content |
| --- | --- | --- |
| ResultSet | 1 | ELEMENT field, STRING type |

## Example {#example}

```text
RPUSH demo:queue first second
LINDEX demo:queue 0
```
